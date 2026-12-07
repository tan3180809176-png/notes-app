package com.example.notes.service;

import com.example.notes.config.CurrentUser;
import com.example.notes.dto.NoteRequest;
import com.example.notes.dto.NoteResponse;
import com.example.notes.entity.Note;
import com.example.notes.exception.ApiException;
import com.example.notes.repository.NoteRepository;
import com.example.notes.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;
    private final CurrentUser currentUser;

    public NoteService(NoteRepository noteRepository,
                       UserRepository userRepository,
                       CurrentUser currentUser) {
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
        this.currentUser = currentUser;
    }

    public List<NoteResponse> list() {
        return noteRepository.findByUserIdOrderByUpdatedAtDesc(currentUser.id())
                .stream()
                .map(NoteResponse::from)
                .toList();
    }

    public NoteResponse get(Long id) {
        return NoteResponse.from(findOwned(id));
    }

    @Transactional
    public NoteResponse create(NoteRequest request) {
        Note note = new Note();
        note.setUser(userRepository.getReferenceById(currentUser.id()));
        note.setTitle(request.title());
        note.setContent(request.content());
        return NoteResponse.from(noteRepository.save(note));
    }

    @Transactional
    public NoteResponse update(Long id, NoteRequest request) {
        Note note = findOwned(id);
        note.setTitle(request.title());
        note.setContent(request.content());
        return NoteResponse.from(noteRepository.saveAndFlush(note));
    }

    @Transactional
    public void delete(Long id) {
        noteRepository.delete(findOwned(id));
    }

    private Note findOwned(Long id) {
        return noteRepository.findByIdAndUserId(id, currentUser.id())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "笔记不存在"));
    }
}