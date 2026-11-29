package com.cawfee83.stowcraft.husbandry.cat;
public enum CatCoat {
    TABBY("tabby","Tabby"), BLACK("black","Tuxedo"), RED("red","Ginger"), SIAMESE("siamese","Siamese"),
    BRITISH_SHORTHAIR("british_shorthair","British Shorthair"), CALICO("calico","Calico"),
    PERSIAN("persian","Persian"), RAGDOLL("ragdoll","Ragdoll"), WHITE("white","White"),
    JELLIE("jellie","Jellie"), ALL_BLACK("all_black","Black");
    public final String id, label;
    CatCoat(String id,String label){this.id=id;this.label=label;}
    public static CatCoat byId(int id){return id>=0&&id<values().length?values()[id]:TABBY;}
    public CatCoat cycle(int direction){return values()[Math.floorMod(ordinal()+direction,values().length)];}
}
