package com.ldtteam.domumornamentum.block;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface ICachedItemGroupBlock
{
    /**
     * Adds this block's item variants to {@code items}, from a cache filled on first use.
     * Can be called from several threads at once (JEI on the render thread, other mods on the server
     * thread), so implementations guard the cache themselves (all of ours are {@code synchronized});
     * unguarded, the cache fills twice or throws ConcurrentModificationException.
     */
    void fillItemCategory(final @NotNull NonNullList<ItemStack> items);

    /**
     * Clears the cache; guarded like {@link #fillItemCategory}.
     */
    void resetCache();
}
