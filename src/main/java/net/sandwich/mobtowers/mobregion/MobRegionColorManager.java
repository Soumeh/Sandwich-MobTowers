package net.sandwich.mobtowers.mobregion;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.profiling.ProfilerFiller;
import net.sandwich.mobtowers.MobTowersMod;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;

public class MobRegionColorManager extends SimplePreparableReloadListener<List<Integer>> {

    public static final MobRegionColorManager INSTANCE = new MobRegionColorManager();

    protected final List<Integer> colors = new ArrayList<>();

    public List<Integer> getColors() {
        return this.colors;
    }

    @Override
    protected List<Integer> prepare(ResourceManager manager, ProfilerFiller profiler) {
        List<Integer> colors = new ArrayList<>();
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(MobTowersMod.MOD_ID, "region_colors.json");
        try {
            Resource resource = manager.getResource(location).orElseThrow();
            BufferedReader reader = resource.openAsReader();
            MobRegionColorFile file = MobRegionColorFile.CODEC.decode(JsonOps.INSTANCE, JsonParser.parseReader(reader)).getOrThrow().getFirst();
            file.values().stream().map(ColorRGBA::rgba).forEach(colors::add);
        } catch (Exception exception) {
            MobTowersMod.LOGGER.error("Failed to read mob region colors file from path '{}': {}", location, exception);
        }
        return colors;
    }

    @Override
    protected void apply(List<Integer> values, ResourceManager resourceManager, ProfilerFiller profiler) {
        this.colors.clear();
        this.colors.addAll(values);
    }

}