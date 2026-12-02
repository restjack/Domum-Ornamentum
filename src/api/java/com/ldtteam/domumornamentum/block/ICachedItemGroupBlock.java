package com.ldtteam.domumornamentum.block;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface ICachedItemGroupBlock
{
    /**
     * Guards every block's fillItemCategory cache. Those caches are plain lists filled on first use, and
     * tab contents get built from several threads at once (JEI on the render thread, MineColonies'
     * compat discovery on the server thread): unguarded, one side throws ConcurrentModificationException
     * and loses the Domum Ornamentum items. Hold it around every fillItemCategory call.
     */
    Object CACHE_LOCK = new Object();

    void fillItemCategory(final @NotNull NonNullList<ItemStack> items);

    void resetCache();
}
