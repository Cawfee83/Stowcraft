package com.cawfee83.stowcraft.aquatic.aquarium;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.DyeColor;

/** Immutable, validated cosmetic state. Never represents a live entity or inventory item. */
public record AquariumFish(int type, int body, int pattern) {
    public static final String KEY = "AquariumFish";
    public static final int TYPES = 12, COLORS = 16;
    private static final int[] LEGACY = {1,4,3,6,10,0};
    private static final String[] NAMES = {"Kob","Sunstreak","Snooper","Dasher","Brinely","Spotty",
            "Flopper","Stripey","Glitter","Blockfish","Betty","Clayfish"};

    public AquariumFish {
        type = Math.floorMod(type, TYPES);
        body = Math.floorMod(body, COLORS);
        pattern = Math.floorMod(pattern, COLORS);
    }
    public static AquariumFish initial(BlockPos pos) {
        long seed = pos.asLong();
        seed=(seed^(seed>>>33))*0xff51afd7ed558ccdL;
        seed=(seed^(seed>>>33))*0xc4ceb9fe1a85ec53L;
        seed^=seed>>>33;
        return new AquariumFish((int)Math.floorMod(seed/43L,6L),
                LEGACY[(int)Math.floorMod(seed,6L)], LEGACY[(int)Math.floorMod(seed/7L+3L,6L)]);
    }
    public static AquariumFish read(CompoundTag parent, BlockPos pos) {
        if (parent == null || !parent.contains(KEY, Tag.TAG_COMPOUND)) return initial(pos);
        CompoundTag tag = parent.getCompound(KEY);
        if (!tag.contains("Type", Tag.TAG_INT) || !tag.contains("Body", Tag.TAG_INT)
                || !tag.contains("Pattern", Tag.TAG_INT)) return initial(pos);
        return new AquariumFish(tag.getInt("Type"),tag.getInt("Body"),tag.getInt("Pattern"));
    }
    public void write(CompoundTag parent) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Type",type); tag.putInt("Body",body); tag.putInt("Pattern",pattern);
        parent.put(KEY,tag);
    }
    public AquariumFish cycle(int selector,int direction) {
        return switch(selector) {
            case 0 -> new AquariumFish(type+direction,body,pattern);
            case 1 -> new AquariumFish(type,body+direction,pattern);
            case 2 -> new AquariumFish(type,body,pattern+direction);
            default -> this;
        };
    }
    public String typeName() { return NAMES[type]; }
    public boolean large() { return type >= 6; }
    public int texturePattern() { return type % 6; }
    public float[] bodyRGB() { return DyeColor.byId(body).getTextureDiffuseColors(); }
    public float[] patternRGB() { return DyeColor.byId(pattern).getTextureDiffuseColors(); }
}
