package kandango.reagenica.recipe;

import java.util.List;
import java.util.Optional;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaRecipeBookCategories;
import kandango.reagenica.registries.ReagenicaRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import net.neoforged.neoforge.fluids.crafting.display.FluidStackSlotDisplay;

public class HeatFurnaceRecipe implements Recipe<HeatFurnaceRecipe.Input>{
  private final CommonInfo commonInfo;
  private final Ingredient ingredient;
  private final Optional<ItemStackTemplate> resultItem;
  private final Optional<ItemStackTemplate> byproduct;
  private final Optional<SizedFluidIngredient> fluid;
  private final Optional<FluidStackTemplate> resultFluid;
  public HeatFurnaceRecipe(CommonInfo info, Ingredient ingredient, Optional<ItemStackTemplate> resultItem, Optional<ItemStackTemplate> byproduct, Optional<SizedFluidIngredient> fluid, Optional<FluidStackTemplate> resultFluid){
    if(resultItem.isEmpty() && resultFluid.isEmpty())throw new IllegalArgumentException("Result cannot be both empty");
    this.commonInfo = info;
    this.ingredient = ingredient;
    this.resultItem = resultItem;
    this.byproduct = byproduct;
    this.fluid = fluid;
    this.resultFluid = resultFluid;
  }
  public static final MapCodec<HeatFurnaceRecipe> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Recipe.CommonInfo.MAP_CODEC
                .forGetter(recipe -> recipe.commonInfo),
            Ingredient.CODEC
                .fieldOf("input")
                .forGetter(recipe -> recipe.ingredient),
            ItemStackTemplate.CODEC
                .optionalFieldOf("result_item")
                .forGetter(recipe -> recipe.resultItem),
            ItemStackTemplate.CODEC
                .optionalFieldOf("byproduct")
                .forGetter(recipe -> recipe.byproduct),
            SizedFluidIngredient.CODEC
                .optionalFieldOf("input_fluid")
                .forGetter(recipe -> recipe.fluid),
            FluidStackTemplate.CODEC
                .optionalFieldOf("result_fluid")
                .forGetter(recipe -> recipe.resultFluid)
        ).apply(instance, HeatFurnaceRecipe::new)
    );
  public static final StreamCodec<RegistryFriendlyByteBuf,HeatFurnaceRecipe> STREAM_CODEC = StreamCodec.composite(
    Recipe.CommonInfo.STREAM_CODEC,
    recipe -> recipe.commonInfo,
    Ingredient.CONTENTS_STREAM_CODEC,
    recipe -> recipe.ingredient,
    ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC),
    recipe -> recipe.resultItem,
    ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC),
    recipe -> recipe.byproduct,
    ByteBufCodecs.optional(SizedFluidIngredient.STREAM_CODEC),
    recipe -> recipe.fluid,
    ByteBufCodecs.optional(FluidStackTemplate.STREAM_CODEC),
    recipe -> recipe.resultFluid,
    HeatFurnaceRecipe::new
  );
  public static final RecipeSerializer<HeatFurnaceRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
  @Override
  public ItemStack assemble(Input in) {
    return resultItem.map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
  }
  public Products peekResult(){
    return new Products(resultItem, byproduct, resultFluid);
  }
  public Ingredient getIngredient(){
    return ingredient;
  }
  public Optional<SizedFluidIngredient> getFluidIngredient(){
    return fluid;
  }

  @Override
  public RecipeSerializer<HeatFurnaceRecipe> getSerializer() {
    return SERIALIZER;
  }

  @Override
  public RecipeType<HeatFurnaceRecipe> getType() {
    return ReagenicaRecipes.HEAT_FURNACE.get();
  }

  @Override
  public String group() {
    return resultItem.map(i -> i.item().value().toString()).orElseGet(() -> resultFluid.orElseThrow().fluid().value().toString());
  }

  @Override
  public List<RecipeDisplay> display() {
    return List.of(
      new HeatFurnaceRecipeDisplay(
        ingredient.display(),
        resultItem.map(SlotDisplay.ItemStackSlotDisplay::new),
        byproduct.map(SlotDisplay.ItemStackSlotDisplay::new),
        fluid.map(f -> f.ingredient().display()),
        resultFluid.map(FluidStackSlotDisplay::new),
        new SlotDisplay.ItemSlotDisplay(ReagenicaBlocks.HEAT_FURNACE.block().get().asItem())
      )
    );
  }

  @Override
  public boolean matches(Input input, Level lv) {
    return ingredient.test(input.inputItem) && fluid.map(f -> f.test(input.inputFluid)).orElse(true);
  }

  @Override
  public PlacementInfo placementInfo() {
    return PlacementInfo.create(List.of(ingredient));
  }

  @Override
  public RecipeBookCategory recipeBookCategory() {
    return ReagenicaRecipeBookCategories.HEAT_FURNACE.get();
  }

  @Override
  public boolean showNotification() {
    return commonInfo.showNotification();
  }

  public static Optional<HeatFurnaceRecipe> getRecipe(RecipeManager manager, Input input){
    return manager.recipeMap().byType(ReagenicaRecipes.HEAT_FURNACE.get()).stream()
              .map(holder -> holder.value())
              .filter(recipe -> recipe.matches(input, null))
              .findAny();
  }
  
  public static record Input(
    ItemStack inputItem,
    FluidStack inputFluid
  ) implements RecipeInput {
    @Override
    public ItemStack getItem(int slot) {
      if(slot>0)throw new IndexOutOfBoundsException();
      return inputItem;
    }

    @Override
    public int size() {
      return 1;
    }

    @Override
    public boolean isEmpty(){
      return inputItem.isEmpty() && inputFluid.isEmpty();
    }
  }
  public static record Products(
    Optional<ItemStackTemplate> product, 
    Optional<ItemStackTemplate> byproduct, 
    Optional<FluidStackTemplate> resultFluid) {
  }
}
