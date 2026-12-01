package gay.nyako.nyakomod.mixin;

import net.minecraft.scoreboard.ScoreboardCriterion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ScoreboardCriterion.class)
public interface ScoreboardCriterionMixin {
  @Invoker("create")
  static ScoreboardCriterion create(String name) {
    throw new AssertionError();
  }
}
