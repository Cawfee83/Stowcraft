package com.cawfee83.stowcraft.husbandry.axolotl;
public enum AxolotlCoat {
    LUCY("lucy","Lucy (Pink)"), WILD("wild","Wild (Brown)"), GOLD("gold","Gold"), CYAN("cyan","Cyan"), BLUE("blue","Blue");
    public final String id,label;
    AxolotlCoat(String id,String label){this.id=id;this.label=label;}
    public static AxolotlCoat byId(int id){return id>=0&&id<values().length?values()[id]:LUCY;}
    public AxolotlCoat cycle(int direction){return values()[Math.floorMod(ordinal()+direction,values().length)];}
}
