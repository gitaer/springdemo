package com.example.springdemo.controller;


import com.example.springdemo.entity.Note;
import com.example.springdemo.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/notes")
public class NoteController {
    private final NoteService noteService;

    @Autowired
    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public String listNotes(Model model, @RequestParam(value = "search", required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("notes", noteService.searchNotes(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("notes", noteService.getAllNotes());
        }
        return "notes/list";
    }

    @GetMapping("/new")
    public String showNoteForm(Model model) {
        model.addAttribute("note", new Note());
        return "notes/form";
    }

    @PostMapping("/save")
    public String saveNote(@ModelAttribute Note note) {
        noteService.saveNote(note);
        return "redirect:/notes";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Note> note = noteService.getNoteById(id);
        if (note.isPresent()) {
            model.addAttribute("note", note.get());
            return "notes/form";
        } else {
            return "redirect:/notes";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return "redirect:/notes";
    }

    @GetMapping("/view/{id}")
    public String viewNote(@PathVariable Long id, Model model) {
        Optional<Note> note = noteService.getNoteById(id);
        if (note.isPresent()) {
            model.addAttribute("note", note.get());
            return "notes/view";
        } else {
            return "redirect:/notes";
        }
    }
}