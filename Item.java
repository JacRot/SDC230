
public class Item {
    private String name;
    private String type;
    private int quantity;

    public Item(String name, String type, int quantity) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
    }

    public String getName()     { return name; }
    public String getType()     { return type; }
    public int getQuantity()    { return quantity; }

    public void setName(String name)            { this.name = name; }
    public void setType(String type)            { this.type = type; }
    public void setQuantity(int quantity)       { this.quantity = quantity; }

    public void printInfo() {
        System.out.println("  Item: " + name
                + " (" + type + ") x" + quantity);
    }
}