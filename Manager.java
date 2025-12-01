// --------------------------------------------------
// Manager class
// --------------------------------------------------

public class Manager extends Person {

    public Manager(String f, String l) {
        super(f, l, "Manager");
    }

    // Encourage staff
    public void encourage(int style) {
        if (style == 1) {
            talk("You're doing great. Take your time.");
        } else {
            talk("Let’s crush this rush! We got this!");
        }
    }

    // Restock items
    public void restock(String item) {
        talk("I restocked the " + item + ".");
    }

    // Machine check
    public void checkMachines() {
        talk("Checking machines… they sound okay for now.");
    }

    // Walk around
    public void walkFloor() {
        setLocation("Cafe Floor");
        talk("Walking the cafe to make sure everyone’s good.");
    }
}
