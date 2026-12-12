package net.sandwich.mobtowers.mobregion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ColorRGBA;

import java.util.List;

public record MobRegionColorFile(List<ColorRGBA> values) {

    public static final Codec<MobRegionColorFile> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        ColorRGBA.CODEC.listOf().fieldOf("values").forGetter(MobRegionColorFile::values)
    ).apply(instance, MobRegionColorFile::new));

}
