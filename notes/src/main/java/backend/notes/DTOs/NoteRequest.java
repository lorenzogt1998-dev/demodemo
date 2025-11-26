package backend.notes.DTOs;

import backend.notes.model.NoteCategory;

public class NoteRequest {
    private String title;
    private String content;
    private NoteCategory category;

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

    public NoteCategory getCategory() {
        return category;
    }

    public void setCategory(NoteCategory category) {
        this.category = category;
    }
}