
public class Mission {
    private String title;
    private String description;
    private boolean completed;

    public Mission(String title, String description) {
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public String getTitle()        { return title; }
    public String getDescription()  { return description; }
    public boolean isCompleted()    { return completed; }

    public void setTitle(String title)              { this.title = title; }
    public void setDescription(String description)  { this.description = description; }
    public void setCompleted(boolean completed)     { this.completed = completed; }

    public void printInfo() {
        String status = completed ? "[DONE]" : "[OPEN]";
        System.out.println("  Mission " + status + " " + title + " - " + description);
    }
}