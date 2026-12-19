package com.readingplatform.reading_platform;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public DataLoader(BookRepository bookRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
}

    @Override
    public void run(String... args) {
        bookRepository.save(new Book("Pride and Prejudice", "Jane Austen", "https://www.gutenberg.org/ebooks/1342"));
        bookRepository.save(new Book("Frankenstein", "Mary Shelley", "https://www.gutenberg.org/ebooks/84"));
        bookRepository.save(new Book("Alice's Adventures in Wonderland", "Lewis Carroll", "https://www.gutenberg.org/ebooks/11"));
        bookRepository.save(new Book("The Adventures of Sherlock Holmes", "Arthur Conan Doyle", "https://www.gutenberg.org/ebooks/1661"));
        bookRepository.save(new Book("Moby Dick", "Herman Melville", "https://www.gutenberg.org/ebooks/2701"));
        bookRepository.save(new Book("Dracula", "Bram Stoker", "https://www.gutenberg.org/ebooks/345"));
        bookRepository.save(new Book("Jane Eyre", "Charlotte Bronte",  "https://www.gutenberg.org/ebooks/1260"));
        bookRepository.save(new Book("Great Expectations", "Charles Dickens", "https://www.gutenberg.org/ebooks/1400"));
        bookRepository.save(new Book("The Picture of Dorian Gray", "Oscar Wilde", "https://www.gutenberg.org/ebooks/174"));
        bookRepository.save(new Book("Walden-Deliberately changed by Ujjwal Chauhan", "Henry David Thoreau", "https://www.gutenberg.org/ebooks/2005"));

        if (userRepository.count() == 0) {
            User u = new User();
            u.setUsername("Ujjwal");
            u.setEmail("ujjwal@gmail.com");
            u.setPasswordHash("placeholder");
            userRepository.save(u);
        }

        System.out.println("Data loaded successfully.");
    }
}