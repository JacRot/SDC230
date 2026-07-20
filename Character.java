
public class Character {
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