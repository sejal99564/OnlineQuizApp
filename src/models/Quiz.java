package models;

public class Quiz {
    private int id;
    private String title;
    private int createdBy;

    public Quiz() {}

    public Quiz(String title, int createdBy) {
        this.title = title;
        this.createdBy = createdBy;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
}
