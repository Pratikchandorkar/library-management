package com.library.library_management.service;

import com.library.library_management.entity.*;
import com.library.library_management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueService {
    
    private final IssueRecordRepository issueRecordRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    
    // ==================== STUDENT METHODS ====================
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    @Transactional
    public String saveStudent(Student student) {
        if (student.getEmail() != null && !student.getEmail().isEmpty()) {
            if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
                return "Error: A student with this email already exists!";
            }
        }
        studentRepository.save(student);
        return "Student added successfully!";
    }
    
    // ==================== BOOK METHODS ====================
    
    public List<Book> getAvailableBooks() {
        return bookRepository.findByIssuedFalse();
    }
    
    // ==================== ISSUE & RETURN METHODS ====================
    
    @Transactional
    public String issueBook(Long bookId, Long studentId) {
        try {
            Book book = bookRepository.findById(bookId).orElse(null);
            Student student = studentRepository.findById(studentId).orElse(null);
            
            if (book == null) {
                return "Error: Book not found!";
            }
            
            if (student == null) {
                return "Error: Student not found!";
            }
            
            if (book.isIssued()) {
                return "Error: This book is already issued!";
            }
            
            // Create issue record
            IssueRecord record = new IssueRecord();
            record.setBook(book);
            record.setStudent(student);
            record.setIssueDate(LocalDateTime.now());
            record.setStatus(0); // 0 = issued
            
            // Mark book as issued
            book.setIssued(true);
            bookRepository.save(book);
            
            // Save record
            issueRecordRepository.save(record);
            
            return "Success: Book issued to " + student.getName();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    @Transactional
    public String returnBook(Long recordId) {
        try {
            IssueRecord record = issueRecordRepository.findById(recordId).orElse(null);
            
            if (record == null) {
                return "Error: Record not found!";
            }
            
            if (record.getStatus() == 1) {
                return "Error: This book is already returned!";
            }
            
            // Calculate fine
            long days = java.time.Duration.between(record.getIssueDate(), LocalDateTime.now()).toDays();
            long fine = days > 14 ? (days - 14) * 10 : 0;
            
            // Mark as returned
            record.setReturnDate(LocalDateTime.now());
            record.setStatus(1);
            
            // Free the book
            Book book = record.getBook();
            book.setIssued(false);
            bookRepository.save(book);
            
            issueRecordRepository.save(record);
            
            String msg = "Success: Book returned!";
            if (fine > 0) {
                msg += " Fine: ₹" + fine + " (Overdue: " + (days - 14) + " days)";
            }
            return msg;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public List<IssueRecord> getAllIssueRecords() {
        return issueRecordRepository.findAll();
    }
    
    public List<IssueRecord> getIssuedRecords() {
        return issueRecordRepository.findByStatus(0);
    }
    
    public List<IssueRecord> getReturnedRecords() {
        return issueRecordRepository.findByStatus(1);
    }
}