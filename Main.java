// --------------------------------------------------
// Cozy Bean Cafe Simulator
// --------------------------------------------------

import java.util.*;

public class Main {

    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        printHeader();

        // player name
        System.out.print("First Name: ");
        String f = scan.nextLine();

        System.out.print("Last Name: ");
        String l = scan.nextLine();

        // role select
        printSection("Choose Your Role");
        System.out.println(" 1) Barista");
        System.out.println(" 2) Manager");
        System.out.println(" 3) Customer");

        int role = readChoice(scan, 1, 3);

        Person player;
        Barista baristaPlayer = null;
        Manager managerPlayer = null;
        Customer customerPlayer = null;

        if (role == 1) {
            baristaPlayer = new Barista(f, l);
            player = baristaPlayer;
            printSection("You start your shift as a Barista!");
        } else if (role == 2) {
            managerPlayer = new Manager(f, l);
            player = managerPlayer;
            printSection("You begin the day as the Manager.");
        } else {
            customerPlayer = new Customer(f, l);
            player = customerPlayer;
            player.setLocation("Counter Seat");
            printSection("You walk into the cafe as a Customer at the counter.");
        }

        boolean running = true;

        // main loop
        while (running) {

            printDivider();
            System.out.println(" Location: " + player.getLocation());
            printDivider();

            if (player instanceof Barista) {
                showBaristaMenu();
            } else if (player instanceof Manager) {
                showManagerMenu();
            } else if (player instanceof Customer) {
                showCustomerMenu();
            }

            System.out.println(" 0) End Day");
            int choice = readChoice(scan, 0, 6);

            if (choice == 0) {
                running = false;
                break;
            }

            // barista actions
            if (player instanceof Barista) {
                Barista b = (Barista) player;

                switch (choice) {
                    case 1:
                        serveNPCDrink(scan, rand, b);
                        break;
                    case 2:
                        b.cleanCafe();
                        break;
                    case 3:
                        b.eat();
                        break;
                    case 4:
                        b.sleep();
                        break;
                    case 5:
                        printSection("Barista Stats");
                        System.out.println(" Drinks Made: " + b.drinksMade);
                        break;
                    default:
                        System.out.println("That is not a valid option.");
                }
            }

            // manager actions
            else if (player instanceof Manager) {
                Manager m = (Manager) player;

                switch (choice) {
                    case 1:
                        printSection("How do you encourage?");
                        System.out.println(" 1) Calm");
                        System.out.println(" 2) Hype");
                        m.encourage(readChoice(scan, 1, 2));
                        break;
                    case 2:
                        printSection("What do you restock?");
                        System.out.println(" 1) Milk");
                        System.out.println(" 2) Coffee beans");
                        System.out.println(" 3) Pastries");
                        int rChoice = readChoice(scan, 1, 3);
                        if (rChoice == 1)
                            m.restock("milk");
                        else if (rChoice == 2)
                            m.restock("coffee beans");
                        else
                            m.restock("pastry case");
                        break;
                    case 3:
                        m.checkMachines();
                        break;
                    case 4:
                        m.eat();
                        break;
                    case 5:
                        m.walkFloor();
                        break;
                    case 6:
                        m.sleep();
                        break;
                    default:
                        System.out.println("That is not a valid option.");
                }
            }

            // customer actions
            else if (player instanceof Customer) {
                Customer c = (Customer) player;

                switch (choice) {

                    // order drink (counter only)
                    case 1:
                        if (!"Counter Seat".equals(c.getLocation())) {
                            System.out.println("You must be at the counter to order a drink.");
                        } else {
                            customerPickDrink(scan, c);
                        }
                        break;

                    // order pastry (counter only)
                    case 2:
                        if (!"Counter Seat".equals(c.getLocation())) {
                            System.out.println("You must be at the counter to order a pastry.");
                        } else {
                            customerPickPastry(scan, c);
                        }
                        break;

                    // talk to barista (counter only)
                    case 3:
                        if (!"Counter Seat".equals(c.getLocation())) {
                            System.out.println("You can only talk to the barista at the counter.");
                        } else {
                            printSection("What do you say?");
                            System.out.println(" 1) Friendly hello");
                            System.out.println(" 2) Compliment the cafe");
                            System.out.println(" 3) Ask for a recommendation");
                            int say = readChoice(scan, 1, 3);
                            if (say == 1) {
                                c.talk("Hi! How are you?");
                            } else if (say == 2) {
                                c.talk("This cafe is really cozy.");
                            } else {
                                c.talk("Any recommendations? I'm feeling " + c.getMood() + " today.");
                            }
                        }
                        break;

                    // eat snack (anywhere)
                    case 4:
                        c.eat();
                        break;

                    // sit somewhere (change location)
                    case 5:
                        printSection("Where do you want to sit?");
                        System.out.println(" 1) Window Seat");
                        System.out.println(" 2) Quiet Corner");
                        System.out.println(" 3) Counter Seat");
                        int seat = readChoice(scan, 1, 3);
                        if (seat == 1) {
                            c.setLocation("Window Seat");
                            System.out.println("You sit by the window and watch the street.");
                        } else if (seat == 2) {
                            c.setLocation("Quiet Corner");
                            System.out.println("You sit in a quiet corner with your drink.");
                        } else {
                            c.setLocation("Counter Seat");
                            System.out.println("You sit at the counter, ready to order.");
                        }
                        break;

                    default:
                        System.out.println("That is not a valid option.");
                }
            }
        }

        printSection("Your day at Cozy Bean Cafe is over.");
        if (baristaPlayer != null) {
            System.out.println(" Drinks made: " + baristaPlayer.drinksMade);
        }
        System.out.println("Thank you for playing!");
    }

    // UI

    private static void printHeader() {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║             Cozy Bean Café            ║");
        System.out.println("╚═══════════════════════════════════════╝");
    }

    private static void printDivider() {
        System.out.println("──────────────────────────────────────────────");
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("── ✧ " + title + " ✧ ─────────────────────────────");
    }

    // Menus

    private static void showBaristaMenu() {
        printSection("Barista Actions");
        System.out.println(" 1) Help a customer");
        System.out.println(" 2) Clean the cafe");
        System.out.println(" 3) Eat a snack");
        System.out.println(" 4) Take a nap");
        System.out.println(" 5) View stats");
    }

    private static void showManagerMenu() {
        printSection("Manager Actions");
        System.out.println(" 1) Encourage staff");
        System.out.println(" 2) Restock supplies");
        System.out.println(" 3) Check machines");
        System.out.println(" 4) Eat a snack");
        System.out.println(" 5) Walk the cafe floor");
        System.out.println(" 6) Take a break");
    }

    private static void showCustomerMenu() {
        printSection("Customer Actions");
        System.out.println(" 1) Order drink (counter only)");
        System.out.println(" 2) Order pastry (counter only)");
        System.out.println(" 3) Talk to barista (counter only)");
        System.out.println(" 4) Eat your snack");
        System.out.println(" 5) Sit somewhere");
    }

    //

    private static int readChoice(Scanner scan, int min, int max) {
        while (true) {
            System.out.print("> ");
            String input = scan.nextLine();
            try {
                int n = Integer.parseInt(input);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please pick a number between " + min + " and " + max + ".");
        }
    }

    // Barista: NPC drink mini-game
    private static void serveNPCDrink(Scanner scan, Random rand, Barista b) {

        Customer npc = new Customer("Guest", "#" + (rand.nextInt(900) + 100));

        printSection("A customer approaches...");
        npc.talk("Hi there. I'm feeling " + npc.getMood() + ".");

        String correct = npc.orderRandomDrink();
        if (rand.nextBoolean()) {
            String pastryOrder = npc.orderRandomPastry();
            System.out.println("They would also like: " + pastryOrder);

        }

        List<String> choices = new ArrayList<>();
        choices.add(correct);

        String[] extra = {
                "Caramel Macchiato",
                "Iced Americano",
                "Mocha",
                "Chai Latte",
                "Cold Brew"
        };

        while (choices.size() < 3) {
            String d = extra[rand.nextInt(extra.length)];
            if (!choices.contains(d)) {
                choices.add(d);
            }
        }

        Collections.shuffle(choices);

        printSection("Which drink will you make?");
        for (int i = 0; i < choices.size(); i++) {
            System.out.println(" " + (i + 1) + ") " + choices.get(i));
        }

        int pick = readChoice(scan, 1, 3);
        String chosen = choices.get(pick - 1);

        boolean correctDrink = chosen.equals(correct);
        b.makeDrink(chosen, correctDrink);
        npc.reactToService(correctDrink);
    }

    // Customer: choose drink
    private static void customerPickDrink(Scanner scan, Customer c) {
        String[] menu = c.getMenuDrinks();
        printSection("Drink Menu");
        for (int i = 0; i < menu.length; i++) {
            System.out.println(" " + (i + 1) + ") " + menu[i]);
        }
        int pick = readChoice(scan, 1, menu.length);
        String drink = menu[pick - 1];
        c.talk("Can I get a " + drink + " please?");
        System.out.println("The barista makes your " + drink + ".");
    }

    // Customer: choose pastry
    private static void customerPickPastry(Scanner scan, Customer c) {
        String[] menu = c.getMenuPastries();
        printSection("Pastry Menu");
        for (int i = 0; i < menu.length; i++) {
            System.out.println(" " + (i + 1) + ") " + menu[i]);
        }
        int pick = readChoice(scan, 1, menu.length);
        String pastry = menu[pick - 1];
        c.talk("I'd like a " + pastry + " with that, please.");
        System.out.println("The barista places a " + pastry + " on a small plate for you.");
    }
}
