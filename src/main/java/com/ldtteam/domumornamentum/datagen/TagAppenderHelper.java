package com.ldtteam.domumornamentum.datagen;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

/**
 * Helpers for the Minecraft 26 TagsProvider API where add() takes ResourceKey.
 */
public final class TagAppenderHelper
{
    private TagAppenderHelper()
    {
    }

    public static ResourceKey<Block> keyFor(final Block block)
    {
        return ResourceKey.create(Registries.BLOCK, BuiltInRegistries.BLOCK.getKey(block));
    }

    public static TagAppender<ResourceKey<Block>, Block> addBlocks(final TagAppender<ResourceKey<Block>, Block> appender, final Block... blocks)
    {
        for (final Block block : blocks)
        {
            appender.add(keyFor(block));
        }
        return appender;
    }

    public static TagAppender<ResourceKey<Block>, Block> addBlocks(final TagAppender<ResourceKey<Block>, Block> appender, final Iterable<? extends Block> blocks)
    {
        for (final Block block : blocks)
        {
            appender.add(keyFor(block));
        }
        return appender;
    }
}
