package gay.nyako.nyakomod.datagen;

import com.google.common.collect.Lists;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Util;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class NyakoAdvancementProvider extends FabricAdvancementProvider {

    private final List<Consumer<Consumer<AdvancementEntry>>> generators = Util.make(Lists.newArrayList(), list -> {
        list.add(new NyakoAdvancementsGenerator());
    });

    public NyakoAdvancementProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(RegistryWrapper.WrapperLookup registryLookup, Consumer<AdvancementEntry> consumer) {
        generators.forEach(i -> i.accept(consumer));
    }
}