import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Main.java  (Week 4 — mission/quest game system, single file)
 *
 * Only ONE class can be public per file and it must match the file
 * name, so this file is Main.java with a public Main class. Everything
 * else is package-private in the same file.
 *
 * Week 4 features demonstrated here:
 *   - A meaningful game system ................ the Mission/Quest system:
 *                                                assign a character to a
 *                                                mission, then complete it
 *                                                for a randomized outcome
 *   - Characters performing actions ........... c.useAbility() runs as part
 *                                                of attempting a mission
 *   - Updating stats ........................... Player XP/level/inventory,
 *                                                Character health changes
 *   - Displaying results in the console ....... success/failure/critical
 *                                                messages printed live
 *   - Correct menu flow ........................ new options 8 & 9 slot into
 *                                                the existing loop cleanly
 *   - Random event outcomes ................... Random rolls decide success,
 *                                                failure, or critical success
 *
 * (Still includes the Week 1/2/3 foundation: Player, GameWorld, Mission,
 * Item, and the Character/Warrior/Hacker/Explorer polymorphism.)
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
    private final Random rng = new Random();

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
        System.out.println("   8) Assign Character to Mission");
        System.out.println("   9) Complete a Mission  (random outcome)");
        System.out.println("  10) View Player Stats  (XP, level, inventory)");
        System.out.println("  11) Explore the World");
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
            case "8": assignMission();       break;
            case "9": completeMission();     break;
            case "10": player.printStats();  break;
            case "11": world.explore(player); break;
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
        System.out.println("Set a difficulty — this affects both the reward and the risk:");
        System.out.println("  1) Easy    2) Medium    3) Hard");
        int difficulty = askIntInRange("Difficulty (1-3): ", 1, 3);
        Mission mission = new Mission(title, description, difficulty);
        missions.add(mission);
        System.out.println("Created mission: " + title + " (difficulty " + difficulty + ")");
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

    // -------------------- MISSION SYSTEM (Week 4) --------------------

    /**
     * Step 1 of the mission system: link a Character to a Mission.
     * Only missions that aren't already completed are offered.
     */
    private void assignMission() {
        System.out.println("--- Assign Character to Mission ---");
        if (characters.isEmpty()) {
            System.out.println("No characters yet. Use option 1 to create one.");
            return;
        }

        ArrayList<Mission> openMissions = new ArrayList<>();
        for (Mission m : missions) {
            if (!m.isCompleted()) {
                openMissions.add(m);
            }
        }
        if (openMissions.isEmpty()) {
            System.out.println("No open missions. Use option 2 to create one.");
            return;
        }

        System.out.println("Open missions:");
        for (int i = 0; i < openMissions.size(); i++) {
            Mission m = openMissions.get(i);
            String assignedNote = m.isAssigned() ? " (currently: " + m.getAssignedTo() + ")" : " (unassigned)";
            System.out.println("  " + (i + 1) + ") " + m.getTitle() + assignedNote);
        }
        int missionChoice = askIntInRange("Choose a mission #: ", 1, openMissions.size());

        System.out.println("Characters:");
        for (int i = 0; i < characters.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + characters.get(i).getName()
                    + " [" + characters.get(i).getType() + "]");
        }
        int charChoice = askIntInRange("Choose a character #: ", 1, characters.size());

        Mission mission = openMissions.get(missionChoice - 1);
        Character character = characters.get(charChoice - 1);
        mission.setAssignedTo(character.getName());

        System.out.println(character.getName() + " has been assigned to \"" + mission.getTitle() + "\".");
    }

    /**
     * Step 2 of the mission system: resolve an assigned mission with a
     * random outcome. Harder missions have a lower success chance but a
     * bigger reward. This is where health, XP, and inventory all change
     * together as the result of one action.
     */
    private void completeMission() {
        System.out.println("--- Complete a Mission ---");

        ArrayList<Mission> readyMissions = new ArrayList<>();
        for (Mission m : missions) {
            if (m.isAssigned() && !m.isCompleted()) {
                readyMissions.add(m);
            }
        }
        if (readyMissions.isEmpty()) {
            System.out.println("No assigned missions ready to complete. Use option 8 first.");
            return;
        }

        System.out.println("Assigned missions:");
        for (int i = 0; i < readyMissions.size(); i++) {
            Mission m = readyMissions.get(i);
            System.out.println("  " + (i + 1) + ") " + m.getTitle()
                    + " — assigned to " + m.getAssignedTo()
                    + " (difficulty " + m.getDifficulty() + ")");
        }
        int choice = askIntInRange("Choose a mission #: ", 1, readyMissions.size());
        Mission mission = readyMissions.get(choice - 1);

        Character character = findCharacterByName(mission.getAssignedTo());
        if (character == null) {
            System.out.println("Something went wrong — assigned character not found.");
            return;
        }

        System.out.println();
        System.out.println(character.getName() + " sets out on \"" + mission.getTitle() + "\"...");
        // The character performs its own action as part of the mission —
        // this reuses the same overridden useAbility() from option 7.
        character.useAbility();

        // Harder missions are riskier: success chance drops as difficulty rises.
        int successChance = 90 - ((mission.getDifficulty() - 1) * 20); // 90 / 70 / 50
        int roll = rng.nextInt(100) + 1; // 1-100
        boolean critical = roll >= 96;
        boolean success = roll <= successChance;

        if (critical) {
            int xpGained = mission.getDifficulty() * 40;
            character.heal(10);
            player.addXp(xpGained);
            Item reward = new Item("Rare Treasure", "reward", 1);
            player.addItem(reward);
            mission.setCompleted(true);
            System.out.println("CRITICAL SUCCESS! " + character.getName() + " completes the mission flawlessly.");
            System.out.println("  +" + xpGained + " XP, +1 Rare Treasure, " + character.getName() + " healed 10 HP.");
        } else if (success) {
            int xpGained = mission.getDifficulty() * 20;
            player.addXp(xpGained);
            Item reward = new Item("Supply Cache", "reward", 1);
            player.addItem(reward);
            mission.setCompleted(true);
            System.out.println("Success! " + character.getName() + " completes \"" + mission.getTitle() + "\".");
            System.out.println("  +" + xpGained + " XP, +1 Supply Cache.");
        } else {
            int damage = mission.getDifficulty() * 15;
            character.takeDamage(damage);
            System.out.println("Failure. " + character.getName() + " is pushed back and takes " + damage + " damage.");
            System.out.println("  " + character.getName() + " is still assigned — try again with option 9.");
        }

        System.out.println("(roll: " + roll + " / needed <= " + successChance + " for success, 96+ for critical)");
    }

    private Character findCharacterByName(String name) {
        for (Character c : characters) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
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

    /**
     * Same as askInt(), but keeps re-prompting until the number is inside
     * [min, max]. Used anywhere a menu index or difficulty level needs to
     * be validated before it's used.
     */
    private int askIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = askInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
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
     * Health changes from mission outcomes (Week 4). Health never drops
     * below zero.
     */
    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

    public void heal(int amount) {
        health += amount;
    }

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
 * Mission — what characters do and how. (From Week 2; extended in Week 4
 * with difficulty and character assignment for the quest system.)
 */
class Mission {
    private String title;
    private String description;
    private boolean completed;
    private int difficulty;     // 1 = easy, 2 = medium, 3 = hard
    private String assignedTo;  // name of the assigned Character, or null

    public Mission(String title, String description) {
        this(title, description, 1);
    }

    public Mission(String title, String description, int difficulty) {
        this.title = title;
        this.description = description;
        this.completed = false;
        this.difficulty = difficulty;
        this.assignedTo = null;
    }

    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public boolean isCompleted()   { return completed; }
    public int getDifficulty()     { return difficulty; }
    public String getAssignedTo()  { return assignedTo; }

    public void setTitle(String title)             { this.title = title; }
    public void setDescription(String description)  { this.description = description; }
    public void setCompleted(boolean completed)     { this.completed = completed; }
    public void setDifficulty(int difficulty)        { this.difficulty = difficulty; }
    public void setAssignedTo(String assignedTo)      { this.assignedTo = assignedTo; }

    public boolean isAssigned() {
        return assignedTo != null;
    }

    public void printInfo() {
        String status = completed ? "[DONE]" : "[OPEN]";
        String assignedNote = isAssigned() ? " | Assigned: " + assignedTo : " | Unassigned";
        System.out.println("  Mission " + status + " " + title + " (difficulty " + difficulty + ")"
                + assignedNote + " - " + description);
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
 * Player — the person playing. (From Week 1; extended in Week 4 with XP,
 * leveling, and a personal inventory built up from mission rewards.)
 */
class Player {
    private String name;
    private int health;
    private int level;
    private int xp;
    private final ArrayList<Item> inventory = new ArrayList<>();

    private static final int XP_PER_LEVEL = 100;

    public Player(String name) {
        this.name = name;
        this.health = 100;
        this.level = 1;
        this.xp = 0;
    }

    public void reset() {
        this.health = 100;
        this.level = 1;
        this.xp = 0;
    }

    public void printStats() {
        System.out.println("--- PLAYER STATS ---");
        System.out.println("Name:   " + name);
        System.out.println("Health: " + health);
        System.out.println("Level:  " + level);
        System.out.println("XP:     " + xp + " / " + XP_PER_LEVEL);
        System.out.println("Inventory (" + inventory.size() + " items):");
        if (inventory.isEmpty()) {
            System.out.println("  (empty — complete missions to earn rewards)");
        } else {
            for (Item i : inventory) {
                i.printInfo();
            }
        }
    }

    public String getName() { return name; }
    public int getHealth()  { return health; }
    public int getXp()      { return xp; }
    public int getLevel()   { return level; }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public void levelUp() {
        level++;
        System.out.println("  " + name + " leveled up! Now level " + level + ".");
    }

    /**
     * Adds XP and rolls any level-ups (handles gaining enough XP for
     * more than one level at once, e.g. a big critical-success reward).
     */
    public void addXp(int amount) {
        xp += amount;
        while (xp >= XP_PER_LEVEL) {
            xp -= XP_PER_LEVEL;
            levelUp();
        }
    }

    public void addItem(Item item) {
        inventory.add(item);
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