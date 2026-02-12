package Sorcerer;

import SpellBehavior.SpellBehavior;

public class Sorcerer {
    protected  String name;
    protected SpellBehavior spellBehavior;

    public String spellPerform(){
        return spellBehavior.spell();
    }

    public void setSpellBehavior(SpellBehavior spellBehavior){
        this.spellBehavior=spellBehavior;
    }

    public String getName() {
        return name;
    }

    public void setNombre(String name) {
        this.name = name;
    }


}
