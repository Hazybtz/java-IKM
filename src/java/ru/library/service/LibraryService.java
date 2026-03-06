// LibraryService.java
package ru.library.service;

import ru.library.model.Author;
import ru.library.model.Book;
import ru.library.model.Genre;
import ru.library.repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    @Autowired
    private LibraryRepository repo;

    public List<Author> getAllAuthors() {
        return repo.getAllAuthors();
    }

    public void saveAuthor(Author a) {
        repo.saveAuthor(a);
    }

    public void deleteAuthor(int id) {
        repo.deleteAuthor(id);
    }

    public Author getAuthor(int id) {
        return repo.getAuthor(id);
    }

    public List<Genre> getAllGenres() {
        return repo.getAllGenres();
    }

    public void saveGenre(Genre g) {
        repo.saveGenre(g);
    }
    public void deleteGenre(int id) {
        repo.deleteGenre(id);
    }

    public Genre getGenre(int id) {
        return repo.getGenre(id);
    }

    public List<Book> getAllBooks() {
        return repo.getAllBooks();
    }

    public void saveBook(Book b) {
        repo.saveBook(b);
    }

    public void deleteBook(int id) {
        repo.deleteBook(id);
    }

    public Book getBook(int id) {
        return repo.getBook(id);
    }
}