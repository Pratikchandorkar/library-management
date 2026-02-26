package com.library.library_management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "issue_records")
@Data
public class IssueRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;
    
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
    
    @Column(name = "issue_date")
    private LocalDateTime issueDate;
    
    @Column(name = "return_date")
    private LocalDateTime returnDate;
    
    private Integer status = 0; // 0 = issued, 1 = returned
}