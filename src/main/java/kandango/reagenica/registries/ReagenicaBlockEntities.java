package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.blockentity.CookingPotBlockEntity;
import kandango.reagenica.blockentity.CrusherBlockEntity;
import kandango.reagenica.blockentity.FuelGeneratorBlockEntity;
import kandango.reagenica.blockentity.HeatFurnaceBlockEntity;
import kandango.reagenica.blockentity.OnsenFillerBlockEntity;
import kandango.reagenica.blockentity.OnsenGeneratorBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaBlockEntities {
  public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Reagenica.MODID);

  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CookingPotBlockEntity>> COOKING_POT = 
              BLOCK_ENTITIES.register("cooking_pot", 
              () -> new BlockEntityType<>(CookingPotBlockEntity::new , ReagenicaBlocks.COOKING_POT.block().get())
            );
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OnsenGeneratorBlockEntity>> ONSEN_GENERATOR = 
              BLOCK_ENTITIES.register("onsen_generator", 
              () -> new BlockEntityType<>(OnsenGeneratorBlockEntity::new , ReagenicaBlocks.ONSEN_GENERATOR.block().get())
            );
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OnsenFillerBlockEntity>> ONSEN_FILLER = 
              BLOCK_ENTITIES.register("hotspring_outlet", 
              () -> new BlockEntityType<>(OnsenFillerBlockEntity::new , ReagenicaBlocks.ONSEN_FILLER_STONE.block().get(), ReagenicaBlocks.ONSEN_FILLER_WOOD.block().get())
            );
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FuelGeneratorBlockEntity>> FUEL_GENERATOR = 
              BLOCK_ENTITIES.register("fuel_generator", 
              () -> new BlockEntityType<>(FuelGeneratorBlockEntity::new , ReagenicaBlocks.FUEL_GENERATOR.block().get())
            );
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrusherBlockEntity>> CRUSHER = 
              BLOCK_ENTITIES.register("crusher", 
              () -> new BlockEntityType<>(CrusherBlockEntity::new , ReagenicaBlocks.CRUSHER.block().get())
            );
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HeatFurnaceBlockEntity>> HEAT_FURNACE = 
              BLOCK_ENTITIES.register("heat_furnace", 
              () -> new BlockEntityType<>(HeatFurnaceBlockEntity::new , ReagenicaBlocks.HEAT_FURNACE.block().get())
            );
}
