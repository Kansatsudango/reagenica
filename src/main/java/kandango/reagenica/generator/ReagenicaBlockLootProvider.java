package kandango.reagenica.generator;

import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

import kandango.reagenica.Reagenica;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.LootType;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;


public class ReagenicaBlockLootProvider extends BlockLootSubProvider{
  public ReagenicaBlockLootProvider(LootTableSubProvider.Context context) {
    super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    Reagenica.LOGGER.info("Reagenica LootTable Provider Started");
  }

  @Override
  protected void generate() {
    for (ReagenicaBlockData<? extends Block> data : ReagenicaBlocks.blockDatas) {
      Block block = data.block().get();
      LootType loot = data.loot();
      switch (loot) {
        case LootType.Self _ -> dropSelf(block);
        case LootType.SilkTouchOnly _ -> dropWhenSilkTouch(block);
        case LootType.Other other -> dropOther(block, other.item().get());
        case LootType.None _ -> this.add(block, noDrop());
        case LootType.Ore ore -> {
          if(ore.max()==1)this.add(block, createOreDrop(block, ore.item().get()));
          else this.add(block, createOreDrops(block, ore.item().get(), ore.min(), ore.max()));
        }
        case LootType.Leaf leaf -> this.add(block, createLeafDrops(block, leaf.sapling().get(), leaf.other()));
        case LootType.Crop crop -> this.add(block, createCropWithBonusItemDrops(block, crop.item().get(), crop.rare().map(Supplier::get), crop.chance()));
        case LootType.External _ -> {}
      }
    }
  }

  @Override
  protected Iterable<Block> getKnownBlocks() {
    return ReagenicaBlocks.blockDatas.stream()
        .filter(data -> !(data.loot() instanceof LootType.External))
        .map(data -> (Block) data.block().get())
        .toList();
  }

  private LootTable.Builder createOreDrops(Block block, ItemLike item, int min, int max) {
    return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block, (LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(ContextIntProviders.between(min, max)))).apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))));
  }
  private LootTable.Builder createLeafDrops(Block block, Block sapling, Optional<? extends Supplier<? extends ItemLike>> other) {
    if(other.isPresent())return createLeafWithBonusItemDrops(block, sapling, other.get().get());
    else return createLeavesDrops(block, sapling, NORMAL_LEAVES_SAPLING_CHANCES);
  }

  private LootTable.Builder createLeafWithBonusItemDrops(Block block, Block sapling, ItemLike other) {
    return this.createLeavesDrops(block, sapling, NORMAL_LEAVES_SAPLING_CHANCES).withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).when(this.doesNotHaveShearsOrSilkTouch()).add(this.applyExplosionCondition(block, LootItem.lootTableItem(other)).when(BonusLevelTableCondition.bonusLevelFlatChance(this.enchantments.getOrThrow(Enchantments.FORTUNE), new float[]{0.005F, 0.0055555557F, 0.00625F, 0.008333334F, 0.025F}))));
  }
  private LootTable.Builder createCropWithBonusItemDrops(Block block, Item crop, Optional<ItemLike> other, float chance) {
    LootItemCondition.Builder isMaxAge = MatchBlock.blockMatches(output.lookup(Registries.BLOCK), block, StatePropertiesPredicate.Builder.properties().hasProperty(BlockStateProperties.AGE_7, 7));
    return other.isPresent() ?
             this.createCropDrops(block, crop, crop, isMaxAge).withPool(LootPool.lootPool().when(isMaxAge).when(LootItemRandomChanceCondition.randomChance(chance)).add(LootItem.lootTableItem(other.get())))
              : this.createCropDrops(block, crop, crop, isMaxAge);
  }
  //begin: code from net.minecraft.data.loot.BlockLootSubProvider
  private LootItemCondition.Builder hasShearsOrSilkTouch() {
    return (new AnyOfCondition.Builder(new LootItemCondition.Builder[0])).or(this.hasShears()).or(this.hasSilkTouch());
  }
  private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch() {
    return this.hasShearsOrSilkTouch().invert();
  }
  //end
}
