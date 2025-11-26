package backend.notes.service;


import backend.notes.entity.Note;
import backend.notes.model.NoteCategory;
import backend.notes.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class NoteService {

    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public Note create(Note note) {
        return repository.save(note);
    }

    public Note update(Long id, Note updated) {
        Note existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        existing.setTitle(updated.getTitle());
        existing.setContent(updated.getContent());
        existing.setCategory(updated.getCategory());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Note archive(Long id) {
        Note note = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        note.setArchived(true);
        return repository.save(note);
    }

    public Note unarchive(Long id) {
        Note note = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        note.setArchived(false);
        return repository.save(note);
    }

    // Listar notas con filtros básicos
    public List<Note> list(Boolean archived, NoteCategory category) {
        if (archived == null && category == null) {
            return repository.findAll();
        } else if (archived != null && category == null) {
            return archived ? repository.findByArchivedTrue() : repository.findByArchivedFalse();
        } else if (archived == null) {
            return repository.findByCategory(category);
        } else {
            return repository.findByArchivedAndCategory(archived, category);
        }
    }

    public List<Note> listActive() {
        return repository.findByArchivedFalse();
    }

    public List<Note> listArchived() {
        return repository.findByArchivedTrue();
    }
}