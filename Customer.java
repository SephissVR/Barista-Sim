// --------------------------------------------------
// Customer class
// --------------------------------------------------

import java.util.Random;

public class Customer extends Person {

    private Random rand = new Random();
    private String mood;

    // drink and pastry menus
    private String[] drinks = {
            "Vanilla Cloud Latte",
            "Strawberry Matcha",
            "Honey Oat Cappuccino",
            "Cozy Cocoa",
            "Lavender Tea"
    };

    private String[] pastries = {
            "Blueberry Scone",
            "Chocolate Croissant",
            "Cinnamon Roll",
            "Sugar Cookie"
    };

    private String[] moods = {
            "happy", "sleepy", "excited", "stressed", "chill"
    };

    public Customer(String f, String l) {
        super(f, l, "Customer");
        this.mood = moods[rand.nextInt(moods.length)];
    }

    public String getMood() {
        return mood;
    }

    // NPC random drink order
    public String orderRandomDrink() {
        String order = drinks[rand.nextInt(drinks.length)];
        talk("Hi, I'm feeling " + mood + ". Can I get a " + order + "?");
        return order;
    }

    // NPC random pastry order
    public String orderRandomPastry() {
        String order = pastries[rand.nextInt(pastries.length)];
        talk("Also, could I get a " + order + " please?");
        return order;
    }

    // NPC reaction to service
    public void reactToService(boolean correct) {
        if (correct) {
            String[] good = {
                    "This is perfect, thank you!",
                    "Wow, this tastes amazing.",
                    "You made this so well.",
                    "This really made my day."
            };
            talk(good[rand.nextInt(good.length)]);
        } else {
            String[] meh = {
                    "Oh… this isn't what I ordered.",
                    "It's okay, I’ll drink it.",
                    "Not quite what I expected.",
                    "Hmm… it’s fine, I guess."
            };
            talk(meh[rand.nextInt(meh.length)]);
        }
    }

    // playerdrink menu
    public String[] getMenuDrinks() {
        return drinks;
    }

    // player pastry menu
    public String[] getMenuPastries() {
        return pastries;
    }
}
