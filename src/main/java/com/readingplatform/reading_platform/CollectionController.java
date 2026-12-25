package com.readingplatform.reading_platform;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class CollectionController {

    private final BookCollectionRepository collectionRepository;
    private final UserRepository userRepository;

    public CollectionController(BookCollectionRepository collectionRepository,
                                UserRepository userRepository) {
        this.collectionRepository = collectionRepository;
        this.userRepository = userRepository;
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

    @GetMapping("/collections/{id}")
   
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

     public String detail(@PathVariable Long id, Model model) {
        BookCollection collection = collectionRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!collection.getOwner().getId().equals(currentUser().getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("collection", collection);
        return "collection-detail";
    }


    private User currentUser() {
        return userRepository.findByUsername("Ujjwal").orElseThrow();
    }
}