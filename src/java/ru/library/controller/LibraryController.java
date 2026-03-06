package ru.library.controller;

import ru.library.model.Author;
import ru.library.model.Book;
import ru.library.model.Genre;
import ru.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class LibraryController {

    @Autowired
    private LibraryService service;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("authors", service.getAllAuthors());
        model.addAttribute("genres", service.getAllGenres());
        model.addAttribute("books", service.getAllBooks());
        model.addAttribute("currentAuthor", new Author());
        model.addAttribute("currentGenre", new Genre());
        model.addAttribute("currentBook", new Book());
        return "index";
    }

    // Авторы
    @PostMapping("/author/save")
    public String saveAuthor(@ModelAttribute Author author) {
        service.saveAuthor(author);
        return "redirect:/";
    }

    @GetMapping("/author/edit/{id}")
    public String editAuthor(@PathVariable int id, Model model) {
        model.addAttribute("authors", service.getAllAuthors());
        model.addAttribute("genres", service.getAllGenres());
        model.addAttribute("books", service.getAllBooks());
        model.addAttribute("currentAuthor", service.getAuthor(id));
        model.addAttribute("currentGenre", new Genre());
        model.addAttribute("currentBook", new Book());
        return "index";
    }

    @GetMapping("/author/delete/{id}")
    public String deleteAuthor(@PathVariable int id) {
        service.deleteAuthor(id);
        return "redirect:/";
    }

    // Жанры
    @PostMapping("/genre/save")
    public String saveGenre(@ModelAttribute Genre genre) {
        service.saveGenre(genre);
        return "redirect:/";
    }

    @GetMapping("/genre/edit/{id}")
    public String editGenre(@PathVariable int id, Model model) {
        model.addAttribute("authors", service.getAllAuthors());
        model.addAttribute("genres", service.getAllGenres());
        model.addAttribute("books", service.getAllBooks());
        model.addAttribute("currentAuthor", new Author());
        model.addAttribute("currentGenre", service.getGenre(id));
        model.addAttribute("currentBook", new Book());
        return "index";
    }

    @GetMapping("/genre/delete/{id}")
    public String deleteGenre(@PathVariable int id) {
        service.deleteGenre(id);
        return "redirect:/";
    }

    // Книги
    @PostMapping("/book/save")
    public String saveBook(@ModelAttribute Book book) {
        service.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/book/edit/{id}")
    public String editBook(@PathVariable int id, Model model) {
        model.addAttribute("authors", service.getAllAuthors());
        model.addAttribute("genres", service.getAllGenres());
        model.addAttribute("books", service.getAllBooks());
        model.addAttribute("currentAuthor", new Author());
        model.addAttribute("currentGenre", new Genre());
        model.addAttribute("currentBook", service.getBook(id));
        return "index";
    }

    @GetMapping("/book/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "redirect:/";
    }
}