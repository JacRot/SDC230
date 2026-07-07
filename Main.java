import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main.java  (Week 3 — inheritance & polymorphism, single file)
 *
 * Only ONE class can be public per file and it must match the file
 * name, so this file is Main.java with a public Main class. Everything
 * else is package-private in the same file.
 *
 * Week 3 features demonstrated here:
 *   - A parent class for characters .......... Character
 *   - Two+ subclasses that extend it ......... Warrior, Hacker, Explorer
 *   - A method overridden in the subclasses .. useAbility() and getType()
 *   - Subclass objects stored together ....... ArrayList<Character>
 *   - Behavior shown via polymorphism ........ a parent reference (Character)
 *                                              runs the subclass's version
 *
 * (Still includes the Week 1/2 foundation: Mission, Item, Player, GameWorld.)
 */
public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }
}


/**
 * Game — the controller. Owns the menu loop, the Scanner, and the
 * ArrayLists that store everything the player creates.
 */
class Game {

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


/**
 * Character — the PARENT class.
 *
 * Holds the shared data (name, health, strength) and defines the methods
 * that subclasses will inherit and override.
 */
class Character {
    private String name;
    private int health;
    private int strength;

    public Character(String name, int health, int strength) {
        this.name = name;
        this.health = health;
        this.strength = strength;
    }

    // Getters
    public String getName()  { return name; }
    public int getHealth()   { return health; }
    public int getStrength() { return strength; }

    // Setters
    public void setName(String name)      { this.name = name; }
    public void setHealth(int health)     { this.health = health; }
    public void setStrength(int strength) { this.strength = strength; }

    /**
     * Returns the character's type. Subclasses OVERRIDE this to return
     * their own name (Warrior, Hacker, Explorer).
     */
    public String getType() {
        return "Character";
    }

    /**
     * The special action. The parent gives a plain default; each subclass
     * OVERRIDES this with its own behavior.
     */
    public void useAbility() {
        System.out.println("  " + name + " performs a basic action.");
    }

    /**
     * Uses getType(), so subclasses automatically show the right label.
     */
    public void printInfo() {
        System.out.println("  [" + getType() + "] " + name
                + " | HP: " + health
                + " | STR: " + strength);
    }
}


/**
 * Warrior — a subclass of Character. Strong melee fighter.
 */
class Warrior extends Character {
    public Warrior(String name, int health, int strength) {
        super(name, health, strength);   // hand the shared fields to the parent
    }

    @Override
    public String getType() {
        return "Warrior";
    }

    @Override
    public void useAbility() {
        System.out.println("  " + getName() + " the Warrior swings a mighty sword! "
                + "(power strike using STR " + getStrength() + ")");
    }
}


/**
 * Hacker — a subclass of Character. Breaks into systems.
 */
class Hacker extends Character {
    public Hacker(String name, int health, int strength) {
        super(name, health, strength);
    }

    @Override
    public String getType() {
        return "Hacker";
    }

    @Override
    public void useAbility() {
        System.out.println("  " + getName() + " the Hacker breaches the enemy system "
                + "and disables their defenses!");
    }
}


/**
 * Explorer — a subclass of Character. Scouts unknown areas.
 */
class Explorer extends Character {
    public Explorer(String name, int health, int strength) {
        super(name, health, strength);
    }

    @Override
    public String getType() {
        return "Explorer";
    }

    @Override
    public void useAbility() {
        System.out.println("  " + getName() + " the Explorer scouts ahead "
                + "and uncovers a hidden path!");
    }
}


/**
 * Mission — what characters do and how. (From Week 2.)
 */
class Mission {
    private String title;
    private String description;
    private boolean completed;

    public Mission(String title, String description) {
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public boolean isCompleted()   { return completed; }

    public void setTitle(String title)             { this.title = title; }
    public void setDescription(String description)  { this.description = description; }
    public void setCompleted(boolean completed)     { this.completed = completed; }

    public void printInfo() {
        String status = completed ? "[DONE]" : "[OPEN]";
        System.out.println("  Mission " + status + " " + title + " - " + description);
    }
}


/**
 * Item — inventory helper. (From Week 2.)
 */
class Item {
    private String name;
    private String type;
    private int quantity;

    public Item(String name, String type, int quantity) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
    }

    public String getName()  { return name; }
    public String getType()  { return type; }
    public int getQuantity() { return quantity; }

    public void setName(String name)        { this.name = name; }
    public void setType(String type)        { this.type = type; }
    public void setQuantity(int quantity)   { this.quantity = quantity; }

    public void printInfo() {
        System.out.println("  Item: " + name + " (" + type + ") x" + quantity);
    }
}


/**
 * Player — the person playing. (From Week 1.)
 */
class Player {
    private String name;
    private int health;
    private int level;

    public Player(String name) {
        this.name = name;
        this.health = 100;
        this.level = 1;
    }

    public void reset() {
        this.health = 100;
        this.level = 1;
    }

    public void printStats() {
        System.out.println("--- PLAYER STATS ---");
        System.out.println("Name:   " + name);
        System.out.println("Health: " + health);
        System.out.println("Level:  " + level);
    }

    public String getName() { return name; }
    public int getHealth()  { return health; }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public void levelUp() {
        level++;
    }
}


/**
 * GameWorld — the world to explore. (From Week 1.)
 */
class GameWorld {
    private boolean generated = false;

    public void generate() {
        generated = true;
        System.out.println("The world has been generated.");
    }

    public void explore(Player player) {
        if (!generated) {
            generate();
        }
        System.out.println(player.getName() + " explores the world...");
        System.out.println("(Nothing dangerous here yet — gameplay coming soon!)");
    }
}