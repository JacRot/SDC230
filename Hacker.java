
public class Hacker extends Character {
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