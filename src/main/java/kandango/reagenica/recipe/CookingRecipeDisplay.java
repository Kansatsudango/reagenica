package kandango.reagenica.recipe;

import java.util.ArrayList;
import java.util.List;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.registries.ReagenicaRecipeDisplays;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public record CookingRecipeDisplay(
    List<SlotDisplay> ingredients,
    SlotDisplay result,
    SlotDisplay craftingStation
) implements RecipeDisplay {

    public static final MapCodec<CookingRecipeDisplay> CODEC =
        RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                SlotDisplay.CODEC.listOf()
                    .fieldOf("ingredients")
                    .forGetter(CookingRecipeDisplay::ingredients),

                SlotDisplay.CODEC
                    .fieldOf("result")
                    .forGetter(CookingRecipeDisplay::result),

                SlotDisplay.CODEC
                    .fieldOf("crafting_station")
                    .forGetter(CookingRecipeDisplay::craftingStation)
            ).apply(instance, CookingRecipeDisplay::new)
        );

    public static final StreamCodec<RegistryFriendlyByteBuf,CookingRecipeDisplay> STREAM_CODEC = 
      StreamCodec.composite(
        SlotDisplay.STREAM_CODEC.apply(
            ByteBufCodecs.collection(ArrayList::new)
        ),
        CookingRecipeDisplay::ingredients,

        SlotDisplay.STREAM_CODEC,
        CookingRecipeDisplay::result,

        SlotDisplay.STREAM_CODEC,
        CookingRecipeDisplay::craftingStation,

        CookingRecipeDisplay::new
    );

    @Override
    public RecipeDisplay.Type<CookingRecipeDisplay> type() {
      return ReagenicaRecipeDisplays.COOKING.get();
    }
}