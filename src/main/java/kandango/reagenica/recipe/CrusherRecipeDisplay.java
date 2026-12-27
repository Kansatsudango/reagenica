package kandango.reagenica.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.registries.ReagenicaRecipeDisplays;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public record CrusherRecipeDisplay(
  SlotDisplay ingredient,
  SlotDisplay result,
  SlotDisplay craftingStation
    ) implements RecipeDisplay {

  public static final MapCodec<CrusherRecipeDisplay> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
      instance.group(
        SlotDisplay.CODEC
          .fieldOf("ingredient")
          .forGetter(CrusherRecipeDisplay::ingredient),

        SlotDisplay.CODEC
          .fieldOf("result")
          .forGetter(CrusherRecipeDisplay::result),

        SlotDisplay.CODEC
          .fieldOf("crafting_station")
          .forGetter(CrusherRecipeDisplay::craftingStation)
      ).apply(instance, CrusherRecipeDisplay::new)
    );

  public static final StreamCodec<RegistryFriendlyByteBuf,CrusherRecipeDisplay> STREAM_CODEC = 
    StreamCodec.composite(
    SlotDisplay.STREAM_CODEC,
    CrusherRecipeDisplay::ingredient,

    SlotDisplay.STREAM_CODEC,
    CrusherRecipeDisplay::result,

    SlotDisplay.STREAM_CODEC,
    CrusherRecipeDisplay::craftingStation,

    CrusherRecipeDisplay::new
  );

  @Override
  public RecipeDisplay.Type<CrusherRecipeDisplay> type() {
    return ReagenicaRecipeDisplays.CRUSHER.get();
  }
}