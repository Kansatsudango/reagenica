package kandango.reagenica.fluid;

import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public class ReagenicaFluid{
  public static class Source extends BaseFlowingFluid.Source{
    private final Set<MobEffectInstance> effects;
    public Source(Properties properties, Set<MobEffectInstance> effects) {
      super(properties);
      this.effects = effects;
    }

    @Override 
    protected void entityInside(Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier) {
      super.entityInside(level, pos, entity, effectApplier);
      applyEffect(level, entity, effects);
    }
  }
  public static class Flowing extends BaseFlowingFluid.Flowing{
    private final Set<MobEffectInstance> effects;
    public Flowing(Properties properties, Set<MobEffectInstance> effects) {
      super(properties);
      this.effects = effects;
    }

    @Override 
    protected void entityInside(Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier) {
      super.entityInside(level, pos, entity, effectApplier);
      applyEffect(level, entity, effects);
    }
  }
  
  private static void applyEffect(Level level, Entity entity, Set<MobEffectInstance> effects){
    if(effects.isEmpty())return;
    if(level==null)return;
    if(!level.isClientSide() && (level.getGameTime()&0xf)==0){
      if(entity instanceof LivingEntity living){
        for(MobEffectInstance effect : effects){
          living.addEffect(new MobEffectInstance(effect));
        }
      }
    }
  }
}
