
public class GameWorld {

    private boolean generated = false;

    public void generate() {
        generated = true;
        System.out.println("The world has been generated.");
    }

    public void explore(Player player) {
        if (!generated) {
            System.out.println("There's nothing to explore yet. Start a new game first!");
            return;
        }
        System.out.println(player.getName() + " explores the world...");
        System.out.println("(Nothing dangerous here yet — gameplay coming soon!)");
    }
}