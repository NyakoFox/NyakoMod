package gay.nyako.nyakomod;

import net.minecraft.block.SaplingGenerator;

import java.util.Optional;

public class NyakoSaplingGenerators {
    public static final SaplingGenerator ECHO = new SaplingGenerator("echo", Optional.empty(), Optional.of(NyakoTreeConfiguredFeatures.ECHO), Optional.empty());
    public static final SaplingGenerator BENTHIC = new SaplingGenerator("benthic", Optional.empty(), Optional.of(NyakoTreeConfiguredFeatures.BENTHIC), Optional.empty());
}
