package kandango.reagenica.recipe.io;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class IngredientWithCount{
  private final Ingredient ingredient;
  private final int count;
  public IngredientWithCount(Ingredient ing, int count){
    this.ingredient=ing;
    this.count=count;
  }

  public Ingredient getIngredient(){
    return ingredient;
  }
  public int getCount(){
    return count;
  }
  public boolean test(ItemStack stack){
    return ingredient.test(stack) && stack.getCount()>=this.count;
  }
  public static List<IngredientWithCount> compress(Iterable<? extends Ingredient> singleIngredients){
    Map<Ingredient, Integer> icMap = new HashMap<>();
    for(Ingredient ingredient : singleIngredients){
      icMap.compute(ingredient, (i, c) -> c==null?1:(c+1));
    }
    return icMap.entrySet().stream().map(e -> new IngredientWithCount(e.getKey(), e.getValue())).toList();
  }
  public static List<Ingredient> flatten(Collection<? extends IngredientWithCount> ingredientWithCounts){
    return ingredientWithCounts.stream().flatMap(IngredientWithCount::flatten).toList();
  }
  public Stream<Ingredient> flatten(){
    return Collections.nCopies(count, ingredient).stream();
  }

  public static final Codec<IngredientWithCount> CODEC =
    RecordCodecBuilder.create(instance ->
        instance.group(
            Ingredient.CODEC
                .fieldOf("ingredient")
                .forGetter(IngredientWithCount::getIngredient),
            Codec.intRange(1, Integer.MAX_VALUE)
                .fieldOf("count")
                .forGetter(IngredientWithCount::getCount)
        ).apply(instance, IngredientWithCount::new)
    );
  public static final StreamCodec<RegistryFriendlyByteBuf, IngredientWithCount> STREAM_CODEC =
    StreamCodec.composite(
        Ingredient.CONTENTS_STREAM_CODEC,
        IngredientWithCount::getIngredient,

        ByteBufCodecs.VAR_INT,
        IngredientWithCount::getCount,

        IngredientWithCount::new
    );
}
