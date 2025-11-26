package backend.notes.mapper;


import backend.notes.DTOs.NoteRequest;
import backend.notes.DTOs.NoteResponse;
import backend.notes.entity.Note;

public class NoteMapper {

    public static Note toEntity(NoteRequest request) {
        Note n = new Note();
        n.setTitle(request.getTitle());
        n.setContent(request.getContent());
        n.setCategory(request.getCategory());
        return n;
    }

    public static NoteResponse toResponse(Note note) {
        NoteResponse r = new NoteResponse();
        r.setId(note.getId());
        r.setTitle(note.getTitle());
        r.setContent(note.getContent());
        r.setCategory(note.getCategory());
        r.setArchived(note.isArchived());
        r.setCreatedAt(note.getCreatedAt());
        r.setUpdatedAt(note.getUpdatedAt());
        return r;
    }
}