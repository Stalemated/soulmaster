package com.stalemated.soulmaster.entity.attribute;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

import static com.stalemated.soulmaster.Soulmaster.MOD_ID;

public class SoulFuseAttribute {

    public static final double BASE = 100.0;
    public static Attribute SOUL_FUSE_MODIFIER = createAttribute("soul_fuse_modifier", BASE, BASE, 1024.0);

    public static void registerAttributes() {
        register("soul_fuse_modifier", SOUL_FUSE_MODIFIER);
    }

    public static Attribute register(String id, Attribute attribute) {
        return Registry.register(BuiltInRegistries.ATTRIBUTE, new ResourceLocation(MOD_ID, id), attribute);
    }

    private static Attribute createAttribute(final String name, double base, double min, double max) {
        return new RangedAttribute("attribute.name.generic." + MOD_ID + '.' + name, base, min, max).setSyncable(true);
    }
}
