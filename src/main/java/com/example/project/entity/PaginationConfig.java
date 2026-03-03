package com.example.project.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "paginationconfig")
@Data
public class PaginationConfig {

    @Id
    @Column(name = "paginationid")
    private Long paginationId;

    @Column(name = "empname")
    private String empName;
    
    @Column(name = "pagesize")
    private int pageSize;

    @Column(name = "currentpage")
    private int currentPage;

    @Column(name = "totalpages")
    private int totalPages;

    @Column(name = "sortby")
    private String sortBy;

    @Column(name = "sortdirection")
    private String sortDirection;

}
