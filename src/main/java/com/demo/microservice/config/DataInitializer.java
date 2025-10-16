package com.demo.microservice.config;

import com.demo.microservice.model.Expense;
import com.demo.microservice.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize data if the repository is empty
        if (expenseRepository.count() == 0) {
            initializeSampleData();
        }
    }
    
    private void initializeSampleData() {
        // Sample expenses for testing
        Expense expense1 = new Expense();
        expense1.setUser("john.doe");
        expense1.setClientName("Acme Corporation");
        expense1.setProjectName("Website Redesign");
        expense1.setName("Domain Registration");
        expense1.setPrice(new BigDecimal("15.99"));
        expense1.setQuantity(1);
        expense1.setBillable(true);
        expense1.setPayType("Credit Card");
        expense1.setDetails("Annual domain registration for acme.com");
        expense1.setTags("domain,hosting,annual");
        expense1.setDate(LocalDate.now().minusDays(5));
        
        Expense expense2 = new Expense();
        expense2.setUser("jane.smith");
        expense2.setClientName("TechStart Inc");
        expense2.setProjectName("Mobile App Development");
        expense2.setName("Cloud Hosting");
        expense2.setPrice(new BigDecimal("29.99"));
        expense2.setQuantity(1);
        expense2.setBillable(true);
        expense2.setPayType("PayPal");
        expense2.setDetails("Monthly cloud hosting for mobile app backend");
        expense2.setTags("hosting,cloud,monthly");
        expense2.setDate(LocalDate.now().minusDays(3));
        
        Expense expense3 = new Expense();
        expense3.setUser("john.doe");
        expense3.setClientName("Acme Corporation");
        expense3.setProjectName("Website Redesign");
        expense3.setName("SSL Certificate");
        expense3.setPrice(new BigDecimal("89.99"));
        expense3.setQuantity(1);
        expense3.setBillable(true);
        expense3.setPayType("Credit Card");
        expense3.setDetails("Wildcard SSL certificate for *.acme.com");
        expense3.setTags("ssl,security,certificate");
        expense3.setDate(LocalDate.now().minusDays(2));
        
        Expense expense4 = new Expense();
        expense4.setUser("bob.wilson");
        expense4.setClientName("Local Business");
        expense4.setProjectName("Marketing Campaign");
        expense4.setName("Coffee Meeting");
        expense4.setPrice(new BigDecimal("12.50"));
        expense4.setQuantity(2);
        expense4.setBillable(false);
        expense4.setPayType("Cash");
        expense4.setDetails("Coffee meeting with client to discuss project requirements");
        expense4.setTags("meeting,coffee,client");
        expense4.setDate(LocalDate.now().minusDays(1));
        
        Expense expense5 = new Expense();
        expense5.setUser("jane.smith");
        expense5.setClientName("TechStart Inc");
        expense5.setProjectName("Mobile App Development");
        expense5.setName("API Subscription");
        expense5.setPrice(new BigDecimal("49.99"));
        expense5.setQuantity(1);
        expense5.setBillable(true);
        expense5.setPayType("Credit Card");
        expense5.setDetails("Monthly subscription to third-party API service");
        expense5.setTags("api,subscription,monthly");
        expense5.setDate(LocalDate.now());
        
        // Save all sample expenses
        expenseRepository.save(expense1);
        expenseRepository.save(expense2);
        expenseRepository.save(expense3);
        expenseRepository.save(expense4);
        expenseRepository.save(expense5);
        
        System.out.println("Sample expense data initialized successfully!");
    }
}
