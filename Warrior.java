
public class Warrior extends Character {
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