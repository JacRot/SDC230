
public class Explorer extends Character {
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