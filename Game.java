import java.util.ArrayList;
import java.util.Scanner;

/**
 * Game — the controller. Owns the menu loop, the Scanner, and the
 * ArrayLists that store everything the player creates.
 */
public class Game {

    private final Scanner scanner = new Scanner(System.in);

    private final Player player = new Player("Hero");
    private final GameWorld world = new GameWorld();

    // NOTE: this list is typed as the PARENT class, Character, but it can
    // hold any subclass (Warrior, Hacker, Explorer). That is the heart of
    // polymorphism: one list, many types.
    private final ArrayList<Character> characters = new ArrayList<>();
    private final ArrayList<Mission> missions = new ArrayList<>();
    private final ArrayList<Item> items = new ArrayList<>();

    private boolean running = true;

    public void run() {
        System.out.println("=================================");
        System.out.println("   Welcome to MY JAVA GAME!");
        System.out.println("=================================");

        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();
            handleChoice(choice);
        }

        System.out.println("Thanks for playing. Goodbye!");
        scanner.close();
    }

    private void showMenu() {
        System.out.println();
        System.out.println("------------- MAIN MENU -------------");
        System.out.println("   1) Create Character (Warrior/Hacker/Explorer)");
        System.out.println("   2) Create Mission");
        System.out.println("   3) Create Item");
        System.out.println("   4) View All Characters");
        System.out.println("   5) View All Missions");
        System.out.println("   6) View All Items");
        System.out.println("   7) Perform Character Abilities  (polymorphism)");
        System.out.println("   8) View Player Stats");
        System.out.println("   9) Explore the World");
        System.out.println("   0) Quit");
        System.out.print("Choose an option: ");
    }

    private void handleChoice(String choice) {
        switch (choice) {
            case "1": createCharacter();     break;
            case "2": createMission();       break;
            case "3": createItem();          break;
            case "4": displayCharacters();   break;
            case "5": displayMissions();     break;
            case "6": displayItems();        break;
            case "7": performAbilities();    break;
            case "8": player.printStats();   break;
            case "9": world.explore(player); break;
            case "0": running = false;       break;
            default:
                System.out.println("'" + choice + "' isn't a valid option. Try again.");
        }
    }

    // -------------------- CREATE OBJECTS --------------------

    private void createCharacter() {
        System.out.println("--- New Character ---");
        String name = ask("Name: ");
        int health = askInt("Health (e.g. 100): ");
        int strength = askInt("Strength (e.g. 10): ");

        System.out.println("Choose a type:");
        System.out.println("  1) Warrior");
        System.out.println("  2) Hacker");
        System.out.println("  3) Explorer");
        String type = ask("Type (1-3): ");

        // The variable is the PARENT type (Character), but we build a
        // SUBCLASS object. This is legal because every Warrior/Hacker/
        // Explorer "is a" Character.
        Character c;
        switch (type) {
            case "1": c = new Warrior(name, health, strength);  break;
            case "2": c = new Hacker(name, health, strength);   break;
            case "3": c = new Explorer(name, health, strength); break;
            default:
                System.out.println("Unknown type — defaulting to Warrior.");
                c = new Warrior(name, health, strength);
        }

        characters.add(c);
        System.out.println("Created " + c.getType() + ": " + c.getName());
    }

    private void createMission() {
        System.out.println("--- New Mission ---");
        String title = ask("Title: ");
        String description = ask("Description: ");
        missions.add(new Mission(title, description));
        System.out.println("Created mission: " + title);
    }

    private void createItem() {
        System.out.println("--- New Item ---");
        String name = ask("Item name: ");
        String type = ask("Type (e.g. weapon, potion): ");
        int quantity = askInt("Quantity: ");
        items.add(new Item(name, type, quantity));
        System.out.println("Created item: " + name);
    }

    // -------------------- DISPLAY OBJECTS --------------------

    private void displayCharacters() {
        System.out.println("--- CHARACTERS (" + characters.size() + ") ---");
        if (characters.isEmpty()) {
            System.out.println("No characters yet. Use option 1 to create one.");
            return;
        }
        // Each printInfo() calls getType(), which is overridden per subclass,
        // so the correct type label prints automatically.
        for (Character c : characters) {
            c.printInfo();
        }
    }

    private void displayMissions() {
        System.out.println("--- MISSIONS (" + missions.size() + ") ---");
        if (missions.isEmpty()) {
            System.out.println("No missions yet. Use option 2 to create one.");
            return;
        }
        for (Mission m : missions) {
            m.printInfo();
        }
    }

    private void displayItems() {
        System.out.println("--- ITEMS (" + items.size() + ") ---");
        if (items.isEmpty()) {
            System.out.println("No items yet. Use option 3 to create one.");
            return;
        }
        for (Item i : items) {
            i.printInfo();
        }
    }

    /**
     * THE POLYMORPHISM DEMO.
     * We loop over a list of parent-type references (Character) and call
     * useAbility() on each. Java looks at the REAL object type at runtime
     * and runs that subclass's overridden version — a Warrior swings,
     * a Hacker hacks, an Explorer explores — all from one line of code.
     */
    private void performAbilities() {
        System.out.println("--- CHARACTER ABILITIES (polymorphism) ---");
        if (characters.isEmpty()) {
            System.out.println("No characters yet. Use option 1 to create one.");
            return;
        }
        for (Character c : characters) {
            c.useAbility();
        }
    }

    // -------------------- INPUT HELPERS --------------------

    private String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int askInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}