package com.cawfee83.stowcraft.husbandry.frog;
public enum FrogCoat {
    TEMPERATE("temperate","Temperate (Orange)"), COLD("cold","Cold (Green)"), WARM("warm","Warm (White)");
    public final String id,label;
    FrogCoat(String id,String label){this.id=id;this.label=label;}
    public static FrogCoat byId(int id){return id>=0&&id<values().length?values()[id]:TEMPERATE;}
    public FrogCoat cycle(int direction){return values()[Math.floorMod(ordinal()+direction,values().length)];}
}
