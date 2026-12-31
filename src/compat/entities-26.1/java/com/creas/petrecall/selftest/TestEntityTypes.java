package com.creas.petrecall.selftest;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.nautilus.Nautilus;
import net.minecraft.world.entity.animal.nautilus.ZombieNautilus;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.wolf.Wolf;

public final class TestEntityTypes {
    public static final EntityType<Wolf> WOLF = EntityType.WOLF;
    public static final EntityType<Pig> PIG = EntityType.PIG;
    public static final EntityType<Nautilus> NAUTILUS = EntityType.NAUTILUS;
    public static final EntityType<ZombieNautilus> ZOMBIE_NAUTILUS = EntityType.ZOMBIE_NAUTILUS;

    private TestEntityTypes() {}
}
