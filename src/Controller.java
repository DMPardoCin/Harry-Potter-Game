
import Sorcerer.HarryPotter;
import Sorcerer.HermioneGranger;
import Sorcerer.RonWeasley;
import Sorcerer.Sorcerer;
import SpellBehavior.ExpectroPatronum;
import SpellBehavior.Expelliarmus;
import SpellBehavior.OculusReparo;
import SpellBehavior.WingardiumLeviosa;
import java.util.Scanner;

public class Controller {

    Sorcerer harryPotter;
    Sorcerer hermione;
    Sorcerer ron;

    public Controller() {
        harryPotter = new HarryPotter();
        hermione = new HermioneGranger();
        ron = new RonWeasley();
        showSorcerer();
        menuSetSpell();
        showSorcerer();
    }

    public void menuSetSpell() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Enter the option of which sorcerer you want to change spell \n1. Harry Potter \n2. Hermione Granger \n3 Ron Weasley");
        String sorcererOption = lector.next();
        System.out.println("What spell do you want to the Sorcerer? \n1. Expectro Patronum \n2. Expelliarnus \n3.OculusReparo \n4.WingardiumLeviosa");
        String spellOption = lector.next();

        if (sorcererOption.equals("1")) {
            if (spellOption.equals("1")) {
                harryPotter.setSpellBehavior(new ExpectroPatronum());
            }
            if(spellOption.equals("2")){
                harryPotter.setSpellBehavior(new Expelliarmus());
            }
            if(spellOption.equals("3")){
                harryPotter.setSpellBehavior(new OculusReparo());
            }
            if(spellOption.equals("4")){
                harryPotter.setSpellBehavior(new WingardiumLeviosa());
            }
        }
        if(sorcererOption.equals("2")){
          if (spellOption.equals("1")) {
                hermione.setSpellBehavior(new ExpectroPatronum());
            }
            if(spellOption.equals("2")){
                hermione.setSpellBehavior(new Expelliarmus());
            }
            if(spellOption.equals("3")){
                hermione.setSpellBehavior(new OculusReparo());
            }
            if(spellOption.equals("4")){
                hermione.setSpellBehavior(new WingardiumLeviosa());
            }  
        }
        if(sorcererOption.equals("3")){
            if (spellOption.equals("1")) {
                ron.setSpellBehavior(new ExpectroPatronum());
            }
            if(spellOption.equals("2")){
                ron.setSpellBehavior(new Expelliarmus());
            }
            if(spellOption.equals("3")){
                ron.setSpellBehavior(new OculusReparo());
            }
            if(spellOption.equals("4")){
                ron.setSpellBehavior(new WingardiumLeviosa());
            }  
        }

    }

    public void showSorcerer() {
        
        System.out.println(harryPotter.getName()+" uses "+harryPotter.spellPerform());
        System.out.println(hermione.getName()+" uses "+hermione.spellPerform());
        System.out.println(ron.getName()+" uses "+ron.spellPerform());

    }
}
