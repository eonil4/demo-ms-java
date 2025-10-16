package com.demo.microservice.repository;

import com.demo.microservice.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    
    /**
     * Find all expenses by user
     */
    List<Expense> findByUser(String user);
    
    /**
     * Find all expenses by client name
     */
    List<Expense> findByClientName(String clientName);
    
    /**
     * Find all expenses by project name
     */
    List<Expense> findByProjectName(String projectName);
    
    /**
     * Find all billable expenses
     */
    List<Expense> findByBillableTrue();
    
    /**
     * Find all non-billable expenses
     */
    List<Expense> findByBillableFalse();
    
    /**
     * Find expenses by date range
     */
    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Find expenses by user and date range
     */
    List<Expense> findByUserAndDateBetween(String user, LocalDate startDate, LocalDate endDate);
    
    /**
     * Find expenses by user and client name
     */
    List<Expense> findByUserAndClientName(String user, String clientName);
    
    /**
     * Find expenses by user and project name
     */
    List<Expense> findByUserAndProjectName(String user, String projectName);
    
    /**
     * Find expenses by payment type
     */
    List<Expense> findByPayType(String payType);
    
    /**
     * Find expenses containing specific text in name or details
     */
    @Query("SELECT e FROM Expense e WHERE e.name LIKE %:searchText% OR e.details LIKE %:searchText%")
    List<Expense> findByNameOrDetailsContaining(@Param("searchText") String searchText);
    
    /**
     * Find expenses by user and containing specific text in name or details
     */
    @Query("SELECT e FROM Expense e WHERE e.user = :user AND (e.name LIKE %:searchText% OR e.details LIKE %:searchText%)")
    List<Expense> findByUserAndNameOrDetailsContaining(@Param("user") String user, @Param("searchText") String searchText);
    
    /**
     * Find expenses by tags containing specific text
     */
    @Query("SELECT e FROM Expense e WHERE e.tags LIKE %:tag%")
    List<Expense> findByTagsContaining(@Param("tag") String tag);
    
    /**
     * Find expenses by user and tags containing specific text
     */
    @Query("SELECT e FROM Expense e WHERE e.user = :user AND e.tags LIKE %:tag%")
    List<Expense> findByUserAndTagsContaining(@Param("user") String user, @Param("tag") String tag);
    
    /**
     * Count expenses by user
     */
    long countByUser(String user);
    
    /**
     * Count billable expenses by user
     */
    long countByUserAndBillableTrue(String user);
    
    /**
     * Count non-billable expenses by user
     */
    long countByUserAndBillableFalse(String user);
}
