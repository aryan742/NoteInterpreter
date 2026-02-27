package model;

public class Note {
    private int id;
    private String content;
    private String timestamp;

    public Note(int id, String content, String timestamp) {
        this.id = id;
        this.content = content;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return id + " | " + content + " | " + timestamp;
    }
}

