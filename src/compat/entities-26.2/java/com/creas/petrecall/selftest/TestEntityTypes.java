package com.creas.petrecall.selftest;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.nautilus.Nautilus;
import net.minecraft.world.entity.animal.nautilus.ZombieNautilus;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.wolf.Wolf;

public final class TestEntityTypes {
    public static final EntityType<Wolf> WOLF = EntityTypes.WOLF;
    public static final EntityType<Pig> PIG = EntityTypes.PIG;
    public static final EntityType<Nautilus> NAUTILUS = EntityTypes.NAUTILUS;
    public static final EntityType<ZombieNautilus> ZOMBIE_NAUTILUS = EntityTypes.ZOMBIE_NAUTILUS;

    private TestEntityTypes() {}
}
