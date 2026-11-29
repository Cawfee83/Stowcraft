package com.cawfee83.stowcraft.husbandry.fox;
public enum FoxCoat {
    RED("red","Red Fox"), SNOW("snow","Snow Fox");
    public final String id,label;
    FoxCoat(String id,String label){this.id=id;this.label=label;}
    public static FoxCoat byId(int id){return id==1?SNOW:RED;}
    public FoxCoat cycle(int direction){return values()[Math.floorMod(ordinal()+direction,values().length)];}
}
