package kandango.reagenica.generator;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class ReagenicaRawModelJsonWriter {
  
  static void createMultifaceModel(BlockModelGenerators blockModels, Block block) {
    Identifier modelId = ModelLocationUtils.getModelLocation(block);
    Identifier texture = TextureMapping.getBlockTexture(block).sprite();

    JsonObject json = new JsonObject();
    json.addProperty("ambientocclusion", false);

    JsonObject textures = new JsonObject();
    textures.addProperty("particle", texture.toString());
    textures.addProperty("glow_lichen", texture.toString());
    json.add("textures", textures);

    JsonArray elements = new JsonArray();
    JsonObject element = new JsonObject();

    element.add("from", vector(0, 0, 0.1));
    element.add("to", vector(16, 16, 0.1));

    JsonObject faces = new JsonObject();

    faces.add("north", createFace(
      new int[]{16, 0, 0, 16}, "#glow_lichen"
    ));

    faces.add("south", createFace(
      new int[]{0, 0, 16, 16}, "#glow_lichen"
    ));

    element.add("faces", faces);
    elements.add(element);
    json.add("elements", elements);

    blockModels.modelOutput.accept(modelId, () -> json);
  }
  private static JsonArray vector(double x, double y, double z) {
    JsonArray array = new JsonArray();
    array.add(x);
    array.add(y);
    array.add(z);
    return array;
  }

  private static JsonObject createFace(int[] uv, String texture) {
    JsonObject face = new JsonObject();
    JsonArray uvArray = new JsonArray();
    for (int value : uv) {
      uvArray.add(value);
    }
    face.add("uv", uvArray);
    face.addProperty("texture", texture);
    return face;
  }
}
