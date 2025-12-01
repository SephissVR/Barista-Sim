// --------------------------------------------------
// Person class
// --------------------------------------------------

public class Person {
    public String firstName;
    public String lastName;
    public String title;
    private String location;

    public Person(String firstName, String lastName, String title) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.location = "Cafe Floor";
    }

    // talk
    public void talk(String line) {
        System.out.println(title + " " + firstName + ": " + line);
    }

    // eat
    public void eat() {
        System.out.println(title + " " + firstName + " eats a small pastry.");
    }

    // sleep
    public void sleep() {
        System.out.println(title + " " + firstName + " takes a short break.");
    }

    // get location
    public String getLocation() {
        return location;
    }

    // set location
    public void setLocation(String newLocation) {
        this.location = newLocation;
    }
}
