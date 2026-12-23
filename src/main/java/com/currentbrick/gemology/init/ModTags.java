package com.currentbrick.gemology.init;

import com.currentbrick.gemology.Gemology;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {

        public static final TagKey<Block> NEEDS_PRISMATIC_TOOL = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Gemology.MODID, "needs_prismatic_tool"));
    }

    public static class Items {
        public static final TagKey<Item> REPAIRS_PRISMATIC = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Gemology.MODID, "repairs_prismatic"));
    }
}
