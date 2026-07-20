
public class Player {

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