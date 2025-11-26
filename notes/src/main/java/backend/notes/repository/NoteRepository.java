package backend.notes.repository;

import backend.notes.entity.Note;
import backend.notes.model.NoteCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByArchivedFalse();

    List<Note> findByArchivedTrue();

    List<Note> findByCategory(NoteCategory category);

    List<Note> findByArchivedAndCategory(boolean archived, NoteCategory category);
}