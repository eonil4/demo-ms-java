package com.demo.microservice.service;

import com.demo.microservice.model.Expense;
import com.demo.microservice.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    /**
     * Get all expenses
     */
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }
    
    /**
     * Get expense by ID
     */
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }
    
    /**
     * Get all expenses by user
     */
    public List<Expense> getExpensesByUser(String user) {
        return expenseRepository.findByUser(user);
    }
    
    /**
     * Get all expenses by client name
     */
    public List<Expense> getExpensesByClient(String clientName) {
        return expenseRepository.findByClientName(clientName);
    }
    
    /**
     * Get all expenses by project name
     */
    public List<Expense> getExpensesByProject(String projectName) {
        return expenseRepository.findByProjectName(projectName);
    }
    
    /**
     * Get all billable expenses
     */
    public List<Expense> getBillableExpenses() {
        return expenseRepository.findByBillableTrue();
    }
    
    /**
     * Get all non-billable expenses
     */
    public List<Expense> getNonBillableExpenses() {
        return expenseRepository.findByBillableFalse();
    }
    
    /**
     * Get expenses by date range
     */
    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByDateBetween(startDate, endDate);
    }
    
    /**
     * Get expenses by user and date range
     */
    public List<Expense> getExpensesByUserAndDateRange(String user, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
    
    /**
     * Get expenses by user and client
     */
    public List<Expense> getExpensesByUserAndClient(String user, String clientName) {
        return expenseRepository.findByUserAndClientName(user, clientName);
    }
    
    /**
     * Get expenses by user and project
     */
    public List<Expense> getExpensesByUserAndProject(String user, String projectName) {
        return expenseRepository.findByUserAndProjectName(user, projectName);
    }
    
    /**
     * Get expenses by payment type
     */
    public List<Expense> getExpensesByPaymentType(String payType) {
        return expenseRepository.findByPayType(payType);
    }
    
    /**
     * Search expenses by text in name or details
     */
    public List<Expense> searchExpenses(String searchText) {
        return expenseRepository.findByNameOrDetailsContaining(searchText);
    }
    
    /**
     * Search expenses by user and text in name or details
     */
    public List<Expense> searchExpensesByUser(String user, String searchText) {
        return expenseRepository.findByUserAndNameOrDetailsContaining(user, searchText);
    }
    
    /**
     * Get expenses by tag
     */
    public List<Expense> getExpensesByTag(String tag) {
        return expenseRepository.findByTagsContaining(tag);
    }
    
    /**
     * Get expenses by user and tag
     */
    public List<Expense> getExpensesByUserAndTag(String user, String tag) {
        return expenseRepository.findByUserAndTagsContaining(user, tag);
    }
    
    /**
     * Create a new expense
     */
    public Expense createExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
    
    /**
     * Update an existing expense
     */
    public Expense updateExpense(Long id, Expense expenseDetails) {
        Optional<Expense> optionalExpense = expenseRepository.findById(id);
        if (optionalExpense.isPresent()) {
            Expense expense = optionalExpense.get();
            expense.setUser(expenseDetails.getUser());
            expense.setClientName(expenseDetails.getClientName());
            expense.setProjectName(expenseDetails.getProjectName());
            expense.setName(expenseDetails.getName());
            expense.setPrice(expenseDetails.getPrice());
            expense.setQuantity(expenseDetails.getQuantity());
            expense.setBillable(expenseDetails.getBillable());
            expense.setPayType(expenseDetails.getPayType());
            expense.setDetails(expenseDetails.getDetails());
            expense.setTags(expenseDetails.getTags());
            expense.setDate(expenseDetails.getDate());
            
            return expenseRepository.save(expense);
        } else {
            throw new RuntimeException("Expense not found with id: " + id);
        }
    }
    
    /**
     * Delete an expense
     */
    public void deleteExpense(Long id) {
        if (expenseRepository.existsById(id)) {
            expenseRepository.deleteById(id);
        } else {
            throw new RuntimeException("Expense not found with id: " + id);
        }
    }
    
    /**
     * Check if expense exists
     */
    public boolean expenseExists(Long id) {
        return expenseRepository.existsById(id);
    }
    
    /**
     * Get expense count by user
     */
    public long getExpenseCountByUser(String user) {
        return expenseRepository.countByUser(user);
    }
    
    /**
     * Get billable expense count by user
     */
    public long getBillableExpenseCountByUser(String user) {
        return expenseRepository.countByUserAndBillableTrue(user);
    }
    
    /**
     * Get non-billable expense count by user
     */
    public long getNonBillableExpenseCountByUser(String user) {
        return expenseRepository.countByUserAndBillableFalse(user);
    }
    
    /**
     * Calculate total amount for a list of expenses
     */
    public BigDecimal calculateTotalAmount(List<Expense> expenses) {
        return expenses.stream()
                .map(Expense::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    /**
     * Calculate total amount for a user's expenses
     */
    public BigDecimal calculateTotalAmountByUser(String user) {
        List<Expense> userExpenses = getExpensesByUser(user);
        return calculateTotalAmount(userExpenses);
    }
    
    /**
     * Calculate total billable amount for a user's expenses
     */
    public BigDecimal calculateBillableAmountByUser(String user) {
        List<Expense> userExpenses = getExpensesByUser(user);
        return userExpenses.stream()
                .filter(Expense::getBillable)
                .map(Expense::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
