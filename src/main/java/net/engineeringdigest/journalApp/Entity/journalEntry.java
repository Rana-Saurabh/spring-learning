package net.engineeringdigest.journalApp.Entity;

public class journalEntry {
    //pojo plain old java object
    public journalEntry(int id, String tile, String content){
        this.id=id;
        this.content=content;
        this.title=tile;
    }
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    private long id;
    private String title;
    private String content;
}
