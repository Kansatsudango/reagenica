package kandango.reagenica.recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.registries.ReagenicaRecipeDisplays;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public record DraftChamberRecipeDisplay(
  List<SlotDisplay> ingredients,
  Optional<SlotDisplay> catalyst,
  SlotDisplay heat,
  SlotDisplay result1,
  Optional<SlotDisplay> result2,
  SlotDisplay craftingStation
) implements RecipeDisplay {
  public static final MapCodec<DraftChamberRecipeDisplay> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
      instance.group(
        SlotDisplay.CODEC.listOf()
          .fieldOf("ingredients")
          .forGetter(DraftChamberRecipeDisplay::ingredients),
        SlotDisplay.CODEC
          .optionalFieldOf("catalyst")
          .forGetter(DraftChamberRecipeDisplay::catalyst),
        SlotDisplay.CODEC
          .fieldOf("heat")
          .forGetter(DraftChamberRecipeDisplay::heat),
        SlotDisplay.CODEC
          .fieldOf("result1")
          .forGetter(DraftChamberRecipeDisplay::result1),
        SlotDisplay.CODEC
          .optionalFieldOf("result2")
          .forGetter(DraftChamberRecipeDisplay::result2),
        SlotDisplay.CODEC
          .fieldOf("crafting_station")
          .forGetter(DraftChamberRecipeDisplay::craftingStation)
      ).apply(instance, DraftChamberRecipeDisplay::new)
    );

  public static final StreamCodec<RegistryFriendlyByteBuf,DraftChamberRecipeDisplay> STREAM_CODEC = 
    StreamCodec.composite(
    SlotDisplay.STREAM_CODEC.apply(
      ByteBufCodecs.collection(ArrayList::new)
    ),
    DraftChamberRecipeDisplay::ingredients,
    SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs::optional),
    DraftChamberRecipeDisplay::catalyst,
    SlotDisplay.STREAM_CODEC,
    DraftChamberRecipeDisplay::heat,
    SlotDisplay.STREAM_CODEC,
    DraftChamberRecipeDisplay::result1,
    SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs::optional),
    DraftChamberRecipeDisplay::result2,
    SlotDisplay.STREAM_CODEC,
    DraftChamberRecipeDisplay::craftingStation,

    DraftChamberRecipeDisplay::new
  );

  @Override
  public SlotDisplay result() {
    return result1;
  }

  @Override
  public Type<? extends RecipeDisplay> type() {
    return ReagenicaRecipeDisplays.DRAFT_CHAMBER.get();
  }
  
}
