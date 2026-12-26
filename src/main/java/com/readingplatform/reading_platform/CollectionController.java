package com.readingplatform.reading_platform;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
public class CollectionController {

    private final BookCollectionRepository collectionRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public CollectionController(BookCollectionRepository collectionRepository,
                                UserRepository userRepository,
                                BookRepository bookRepository) {
        this.collectionRepository = collectionRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @GetMapping("/collections")
    public String list(Model model) {
        model.addAttribute("collections", collectionRepository.findByOwner(currentUser()));
        return "collections";
    }

    @GetMapping("/collections/new")
    public String newForm(Model model) {
        model.addAttribute("form", new CollectionForm());
        return "collection-form";
    }

    @PostMapping("/collections")
    public String create(@Valid @ModelAttribute("form") CollectionForm form,
                         BindingResult result) {
        User user = currentUser();
        if (!result.hasFieldErrors("name")
                && collectionRepository.existsByOwnerAndName(user, form.getName())) {
            result.rejectValue("name", "duplicate", "You already have a collection with this name.");
        }
        if (result.hasErrors()) {
            return "collection-form";
        }
        BookCollection c = new BookCollection();
        c.setName(form.getName());
        c.setDescription(form.getDescription());
        c.setOwner(user);
        collectionRepository.save(c);
        return "redirect:/collections";
    }

    @GetMapping("/collections/{id}")
    public String detail(@PathVariable Long id, Model model) {
        BookCollection collection = collectionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!collection.getOwner().getId().equals(currentUser().getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("collection", collection);
        model.addAttribute("allBooks", bookRepository.findAll());
        return "collection-detail";
    }

    @PostMapping("/collections/{id}/books")
    @Transactional
    public String addBook(@PathVariable Long id, @RequestParam Long bookId) {
        BookCollection collection = collectionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!collection.getOwner().getId().equals(currentUser().getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!collection.containsBook(book)) {
            collection.addBook(book);
        }
        return "redirect:/collections/" + id;
    }

    @PostMapping("/collections/{id}/books/{bookId}/remove")
    @Transactional
    public String removeBook(@PathVariable Long id, @PathVariable Long bookId) {
        BookCollection collection = collectionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!collection.getOwner().getId().equals(currentUser().getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        collection.removeBook(book);
        return "redirect:/collections/" + id;
    }

    private User currentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username).orElseThrow();
    }
}