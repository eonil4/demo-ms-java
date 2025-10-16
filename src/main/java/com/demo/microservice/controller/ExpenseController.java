package com.demo.microservice.controller;

import com.demo.microservice.model.Expense;
import com.demo.microservice.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/expenses")
@Tag(name = "Expenses", description = "Expense management endpoints")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ExpenseController {
    
    @Autowired
    private ExpenseService expenseService;
    
    /**
     * Get all expenses
     */
    @GetMapping
    @Operation(
        summary = "Get all expenses",
        description = "Retrieve a list of all expenses"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved expenses"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getAllExpenses() {
        List<Expense> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expense by ID
     */
    @GetMapping("/{id}")
    @Operation(
        summary = "Get expense by ID",
        description = "Retrieve a specific expense by its ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved expense"),
        @ApiResponse(responseCode = "404", description = "Expense not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Expense> getExpenseById(
            @Parameter(description = "Expense ID") @PathVariable Long id) {
        Optional<Expense> expense = expenseService.getExpenseById(id);
        return expense.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get expenses by user
     */
    @GetMapping("/user/{user}")
    @Operation(
        summary = "Get expenses by user",
        description = "Retrieve all expenses for a specific user"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user expenses"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByUser(
            @Parameter(description = "User name") @PathVariable String user) {
        List<Expense> expenses = expenseService.getExpensesByUser(user);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expenses by client
     */
    @GetMapping("/client/{clientName}")
    @Operation(
        summary = "Get expenses by client",
        description = "Retrieve all expenses for a specific client"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved client expenses"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByClient(
            @Parameter(description = "Client name") @PathVariable String clientName) {
        List<Expense> expenses = expenseService.getExpensesByClient(clientName);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expenses by project
     */
    @GetMapping("/project/{projectName}")
    @Operation(
        summary = "Get expenses by project",
        description = "Retrieve all expenses for a specific project"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved project expenses"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByProject(
            @Parameter(description = "Project name") @PathVariable String projectName) {
        List<Expense> expenses = expenseService.getExpensesByProject(projectName);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get billable expenses
     */
    @GetMapping("/billable")
    @Operation(
        summary = "Get billable expenses",
        description = "Retrieve all billable expenses"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved billable expenses"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getBillableExpenses() {
        List<Expense> expenses = expenseService.getBillableExpenses();
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get non-billable expenses
     */
    @GetMapping("/non-billable")
    @Operation(
        summary = "Get non-billable expenses",
        description = "Retrieve all non-billable expenses"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved non-billable expenses"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getNonBillableExpenses() {
        List<Expense> expenses = expenseService.getNonBillableExpenses();
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expenses by date range
     */
    @GetMapping("/date-range")
    @Operation(
        summary = "Get expenses by date range",
        description = "Retrieve expenses within a specific date range"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved expenses in date range"),
        @ApiResponse(responseCode = "400", description = "Invalid date parameters"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByDateRange(
            @Parameter(description = "Start date (yyyy-MM-dd)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "End date (yyyy-MM-dd)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<Expense> expenses = expenseService.getExpensesByDateRange(startDate, endDate);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expenses by user and date range
     */
    @GetMapping("/user/{user}/date-range")
    @Operation(
        summary = "Get expenses by user and date range",
        description = "Retrieve expenses for a specific user within a date range"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user expenses in date range"),
        @ApiResponse(responseCode = "400", description = "Invalid date parameters"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByUserAndDateRange(
            @Parameter(description = "User name") @PathVariable String user,
            @Parameter(description = "Start date (yyyy-MM-dd)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "End date (yyyy-MM-dd)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<Expense> expenses = expenseService.getExpensesByUserAndDateRange(user, startDate, endDate);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Search expenses
     */
    @GetMapping("/search")
    @Operation(
        summary = "Search expenses",
        description = "Search expenses by text in name or details"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved search results"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> searchExpenses(
            @Parameter(description = "Search text") @RequestParam String q) {
        List<Expense> expenses = expenseService.searchExpenses(q);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Search expenses by user
     */
    @GetMapping("/user/{user}/search")
    @Operation(
        summary = "Search expenses by user",
        description = "Search expenses for a specific user by text in name or details"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user search results"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> searchExpensesByUser(
            @Parameter(description = "User name") @PathVariable String user,
            @Parameter(description = "Search text") @RequestParam String q) {
        List<Expense> expenses = expenseService.searchExpensesByUser(user, q);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expenses by tag
     */
    @GetMapping("/tag/{tag}")
    @Operation(
        summary = "Get expenses by tag",
        description = "Retrieve expenses containing a specific tag"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved expenses by tag"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByTag(
            @Parameter(description = "Tag name") @PathVariable String tag) {
        List<Expense> expenses = expenseService.getExpensesByTag(tag);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Get expenses by user and tag
     */
    @GetMapping("/user/{user}/tag/{tag}")
    @Operation(
        summary = "Get expenses by user and tag",
        description = "Retrieve expenses for a specific user containing a specific tag"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user expenses by tag"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Expense>> getExpensesByUserAndTag(
            @Parameter(description = "User name") @PathVariable String user,
            @Parameter(description = "Tag name") @PathVariable String tag) {
        List<Expense> expenses = expenseService.getExpensesByUserAndTag(user, tag);
        return ResponseEntity.ok(expenses);
    }
    
    /**
     * Create a new expense
     */
    @PostMapping
    @Operation(
        summary = "Create a new expense",
        description = "Create a new expense record"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Expense created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid expense data"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Expense> createExpense(
            @Parameter(description = "Expense data") @Valid @RequestBody Expense expense) {
        Expense createdExpense = expenseService.createExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdExpense);
    }
    
    /**
     * Update an existing expense
     */
    @PutMapping("/{id}")
    @Operation(
        summary = "Update an expense",
        description = "Update an existing expense by ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Expense updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid expense data"),
        @ApiResponse(responseCode = "404", description = "Expense not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Expense> updateExpense(
            @Parameter(description = "Expense ID") @PathVariable Long id,
            @Parameter(description = "Updated expense data") @Valid @RequestBody Expense expenseDetails) {
        try {
            Expense updatedExpense = expenseService.updateExpense(id, expenseDetails);
            return ResponseEntity.ok(updatedExpense);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Delete an expense
     */
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete an expense",
        description = "Delete an expense by ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Expense deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Expense not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Void> deleteExpense(
            @Parameter(description = "Expense ID") @PathVariable Long id) {
        try {
            expenseService.deleteExpense(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Get expense statistics for a user
     */
    @GetMapping("/user/{user}/stats")
    @Operation(
        summary = "Get expense statistics for user",
        description = "Get expense count and total amounts for a specific user"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user statistics"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Map<String, Object>> getUserExpenseStats(
            @Parameter(description = "User name") @PathVariable String user) {
        Map<String, Object> stats = new HashMap<>();
        
        long totalCount = expenseService.getExpenseCountByUser(user);
        long billableCount = expenseService.getBillableExpenseCountByUser(user);
        long nonBillableCount = expenseService.getNonBillableExpenseCountByUser(user);
        
        BigDecimal totalAmount = expenseService.calculateTotalAmountByUser(user);
        BigDecimal billableAmount = expenseService.calculateBillableAmountByUser(user);
        BigDecimal nonBillableAmount = totalAmount.subtract(billableAmount);
        
        stats.put("user", user);
        stats.put("totalExpenses", totalCount);
        stats.put("billableExpenses", billableCount);
        stats.put("nonBillableExpenses", nonBillableCount);
        stats.put("totalAmount", totalAmount);
        stats.put("billableAmount", billableAmount);
        stats.put("nonBillableAmount", nonBillableAmount);
        
        return ResponseEntity.ok(stats);
    }
}
