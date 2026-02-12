package Sorcerer;

import SpellBehavior.Expelliarmus;

public class RonWeasley extends Sorcerer {

    public RonWeasley() {
        this.name="Ron Weasley";
        this.spellBehavior = new Expelliarmus();
    }
}
