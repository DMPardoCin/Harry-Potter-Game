package Sorcerer;

import SpellBehavior.WingardiumLeviosa;

public class HermioneGranger extends Sorcerer{
    public HermioneGranger(){
        this.name="Hermione Granger";
        this.spellBehavior=new WingardiumLeviosa();
    }
}
