package Sorcerer;

import SpellBehavior.ExpectroPatronum;

public class HarryPotter extends Sorcerer{
    
    public HarryPotter(){
        this.name="Harry Potter";
        this.spellBehavior=new ExpectroPatronum();
    }
}
