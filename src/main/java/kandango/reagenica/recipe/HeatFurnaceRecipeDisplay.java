package kandango.reagenica.recipe;

import java.util.Optional;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.registries.ReagenicaRecipeDisplays;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public record HeatFurnaceRecipeDisplay(
  SlotDisplay ingredient,
  Optional<SlotDisplay> mayResult,
  Optional<SlotDisplay> byproduct,
  Optional<SlotDisplay> inputFluid,
  Optional<SlotDisplay> resultFluid,
  SlotDisplay craftingStation
    ) implements RecipeDisplay {

  public static final MapCodec<HeatFurnaceRecipeDisplay> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
      instance.group(
        SlotDisplay.CODEC
          .fieldOf("ingredient")
          .forGetter(HeatFurnaceRecipeDisplay::ingredient),
        SlotDisplay.CODEC
          .optionalFieldOf("result_item")
          .forGetter(HeatFurnaceRecipeDisplay::mayResult),
        SlotDisplay.CODEC
          .optionalFieldOf("byproduct")
          .forGetter(HeatFurnaceRecipeDisplay::byproduct),
        SlotDisplay.CODEC
          .optionalFieldOf("input_fluid")
          .forGetter(HeatFurnaceRecipeDisplay::inputFluid),
        SlotDisplay.CODEC
          .optionalFieldOf("result_fluid")
          .forGetter(HeatFurnaceRecipeDisplay::resultFluid),
        SlotDisplay.CODEC
          .fieldOf("crafting_station")
          .forGetter(HeatFurnaceRecipeDisplay::craftingStation)
      ).apply(instance, HeatFurnaceRecipeDisplay::new)
    );

  public static final StreamCodec<RegistryFriendlyByteBuf,HeatFurnaceRecipeDisplay> STREAM_CODEC = 
    StreamCodec.composite(
    SlotDisplay.STREAM_CODEC,
    HeatFurnaceRecipeDisplay::ingredient,
    SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs::optional),
    HeatFurnaceRecipeDisplay::mayResult,
    SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs::optional),
    HeatFurnaceRecipeDisplay::byproduct,
    SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs::optional),
    HeatFurnaceRecipeDisplay::inputFluid,
    SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs::optional),
    HeatFurnaceRecipeDisplay::resultFluid,
    SlotDisplay.STREAM_CODEC,
    HeatFurnaceRecipeDisplay::craftingStation,
    HeatFurnaceRecipeDisplay::new
  );

  @Override
  public RecipeDisplay.Type<HeatFurnaceRecipeDisplay> type() {
    return ReagenicaRecipeDisplays.HEAT_FURNACE.get();
  }
  @Override
  public SlotDisplay result() {
    return mayResult.orElseGet(resultFluid::orElseThrow);
  }
}