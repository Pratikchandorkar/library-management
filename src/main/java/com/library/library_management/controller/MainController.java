package com.library.library_management.controller;

import com.library.library_management.entity.Book;
import com.library.library_management.entity.Student;
import com.library.library_management.service.BookService;
import com.library.library_management.service.IssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final BookService bookService;
    private final IssueService issueService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("totalBooks", bookService.getAllBooks().size());
        model.addAttribute("issuedBooks", issueService.getIssuedRecords().size());
        return "index";
    }

    // ==================== BOOKS ====================
    
    @GetMapping("/books")
    public String books(Model model, @RequestParam(required = false) String query) {
        if (query != null && !query.isEmpty()) {
            model.addAttribute("books", bookService.searchBooks(query));
        } else {
            model.addAttribute("books", bookService.getAllBooks());
        }
        return "books";
    }

    @GetMapping("/books/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book) {
        book.setIssued(false);
        bookService.saveBook(book);
        return "redirect:/books";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    // ==================== STUDENTS ====================
    
    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", issueService.getAllStudents());
        return "students";
    }

    @GetMapping("/students/add")
    public String addStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute Student student, Model model) {
        String result = issueService.saveStudent(student);
        
        if (result.startsWith("Error")) {
            model.addAttribute("error", result);
            model.addAttribute("student", student);
            return "add-student";
        }
        
        return "redirect:/students";
    }

    // ==================== ISSUE ====================
    
    @GetMapping("/issue")
    public String issueBookForm(Model model) {
        model.addAttribute("books", issueService.getAvailableBooks());
        model.addAttribute("students", issueService.getAllStudents());
        return "issue-book";
    }

    @PostMapping("/issue/save")
    public String issueBook(@RequestParam Long bookId, @RequestParam Long studentId, Model model) {
        String result = issueService.issueBook(bookId, studentId);
        
        if (result.startsWith("Error")) {
            model.addAttribute("error", result);
        } else {
            model.addAttribute("success", result);
        }
        
        model.addAttribute("books", issueService.getAvailableBooks());
        model.addAttribute("students", issueService.getAllStudents());
        return "issue-book";
    }

    // ==================== RETURN ====================
    
    @GetMapping("/return")
    public String returnBookForm(Model model) {
        model.addAttribute("records", issueService.getIssuedRecords());
        return "return-book";
    }

    @PostMapping("/return/save")
    public String returnBook(@RequestParam Long recordId, Model model) {
        String result = issueService.returnBook(recordId);
        
        if (result.startsWith("Error")) {
            model.addAttribute("error", result);
        } else {
            model.addAttribute("success", result);
        }
        
        model.addAttribute("records", issueService.getIssuedRecords());
        return "return-book";
    }
}