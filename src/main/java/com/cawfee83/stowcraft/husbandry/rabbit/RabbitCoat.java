package com.cawfee83.stowcraft.husbandry.rabbit;
public enum RabbitCoat {
    BROWN("brown","Brown"), WHITE("white","White"), BLACK("black","Black"),
    BLACK_AND_WHITE("black_and_white","Black and White"), GOLD("gold","Gold"), SALT_AND_PEPPER("salt_and_pepper","Salt and Pepper");
    public final String id,label;
    RabbitCoat(String id,String label){this.id=id;this.label=label;}
    public static RabbitCoat byId(int id){return id>=0&&id<values().length?values()[id]:BROWN;}
    public RabbitCoat cycle(int direction){return values()[Math.floorMod(ordinal()+direction,values().length)];}
}
