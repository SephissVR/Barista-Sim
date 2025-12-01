// --------------------------------------------------
// Barista class
// --------------------------------------------------

public class Barista extends Person {

    // drink counter stats
    public int drinksMade = 0;

    public Barista(String f, String l) {
        super(f, l, "Barista");
    }

    // make a drink
    public void makeDrink(String drink, boolean correct) {
        drinksMade++;
        if (correct) {
            System.out.println("You make a perfect " + drink + ". The customer looks happy.");
        } else {
            System.out.println("You make a " + drink + " but it's not what they ordered.");
        }
    }

    // clean the cafe
    public void cleanCafe() {
        System.out.println("You clean the counter and tidy the cafe. It looks extra cozy now.");
    }

    // snack
    @Override
    public void eat() {
        super.eat();
    }

    // nap
    @Override
    public void sleep() {
        super.sleep();
    }
}
