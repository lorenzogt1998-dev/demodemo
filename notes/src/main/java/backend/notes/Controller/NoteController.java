package backend.notes.Controller;


import backend.notes.DTOs.NoteRequest;
import backend.notes.DTOs.NoteResponse;
import backend.notes.entity.Note;
import backend.notes.mapper.NoteMapper;
import backend.notes.model.NoteCategory;
import backend.notes.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*") // luego podés restringir para el frontend real
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    // CREATE DONE
    @PostMapping
    public NoteResponse create(@RequestBody NoteRequest request) {
        Note note = NoteMapper.toEntity(request);
        Note saved = service.create(note);
        return NoteMapper.toResponse(saved);
    }

    // READ (lista con filtros opcionales)
    // /api/notes?archived=true&category=TRABAJO
    @GetMapping
    public List<NoteResponse> list(
            @RequestParam(required = false) Boolean archived,
            @RequestParam(required = false) NoteCategory category
    ) {
        return service.list(archived, category)
                .stream()
                .map(NoteMapper::toResponse)
                .toList();
    }

    // Listar activas
    @GetMapping("/active")
    public List<NoteResponse> listActive() {
        return service.listActive().stream()
                .map(NoteMapper::toResponse)
                .toList();
    }

    // Listar archivadas
    @GetMapping("/archived")
    public List<NoteResponse> listArchived() {
        return service.listArchived().stream()
                .map(NoteMapper::toResponse)
                .toList();
    }

    // UPDATE
    @PutMapping("/{id}")
    public NoteResponse update(@PathVariable Long id, @RequestBody NoteRequest request) {
        Note note = NoteMapper.toEntity(request);
        Note updated = service.update(id, note);
        return NoteMapper.toResponse(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // ARCHIVE ACCIÓN ARCHIVAR
    @PatchMapping("/{id}/archive")
    public NoteResponse archive(@PathVariable Long id) {
        return NoteMapper.toResponse(service.archive(id));
    }

    // UNARCHIVE ACCIÓN DESARCHIVAR
    @PatchMapping("/{id}/unarchive")
    public NoteResponse unarchive(@PathVariable Long id) {
        return NoteMapper.toResponse(service.unarchive(id));
    }
}