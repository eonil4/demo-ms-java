# Frontend Integration Guide

This guide shows how to integrate your frontend cost-tracker application with the REST API instead of using local storage.

## API Base URL

```
http://localhost:8080/api/v1/expenses
```

## Available Endpoints

### 1. Get All Expenses
```javascript
GET /api/v1/expenses
```

### 2. Get Expense by ID
```javascript
GET /api/v1/expenses/{id}
```

### 3. Get Expenses by User
```javascript
GET /api/v1/expenses/user/{user}
```

### 4. Create New Expense
```javascript
POST /api/v1/expenses
```

### 5. Update Expense
```javascript
PUT /api/v1/expenses/{id}
```

### 6. Delete Expense
```javascript
DELETE /api/v1/expenses/{id}
```

### 7. Search Expenses
```javascript
GET /api/v1/expenses/search?q={searchText}
```

### 8. Get Expenses by Date Range
```javascript
GET /api/v1/expenses/date-range?startDate=2024-01-01&endDate=2024-12-31
```

### 9. Get User Statistics
```javascript
GET /api/v1/expenses/user/{user}/stats
```

## Expense Data Model

```json
{
  "id": 1,
  "user": "john.doe",
  "clientName": "Acme Corp",
  "projectName": "Website Redesign",
  "name": "Domain Registration",
  "price": 15.99,
  "quantity": 1,
  "billable": true,
  "payType": "Credit Card",
  "details": "Annual domain registration for acme.com",
  "tags": "domain,hosting,annual",
  "date": "2024-01-15",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

## JavaScript Integration Examples

### 1. Replace Local Storage with API Calls

#### Before (Local Storage):
```javascript
// Save expense to local storage
const expenses = JSON.parse(localStorage.getItem('expenses') || '[]');
expenses.push(newExpense);
localStorage.setItem('expenses', JSON.stringify(expenses));

// Load expenses from local storage
const expenses = JSON.parse(localStorage.getItem('expenses') || '[]');
```

#### After (API Integration):
```javascript
// API service class
class ExpenseService {
  constructor(baseUrl = 'http://localhost:8080/api/v1') {
    this.baseUrl = baseUrl;
  }

  async getAllExpenses() {
    const response = await fetch(`${this.baseUrl}/expenses`);
    if (!response.ok) throw new Error('Failed to fetch expenses');
    return response.json();
  }

  async getExpenseById(id) {
    const response = await fetch(`${this.baseUrl}/expenses/${id}`);
    if (!response.ok) throw new Error('Failed to fetch expense');
    return response.json();
  }

  async createExpense(expense) {
    const response = await fetch(`${this.baseUrl}/expenses`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(expense)
    });
    if (!response.ok) throw new Error('Failed to create expense');
    return response.json();
  }

  async updateExpense(id, expense) {
    const response = await fetch(`${this.baseUrl}/expenses/${id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(expense)
    });
    if (!response.ok) throw new Error('Failed to update expense');
    return response.json();
  }

  async deleteExpense(id) {
    const response = await fetch(`${this.baseUrl}/expenses/${id}`, {
      method: 'DELETE'
    });
    if (!response.ok) throw new Error('Failed to delete expense');
  }

  async searchExpenses(query) {
    const response = await fetch(`${this.baseUrl}/expenses/search?q=${encodeURIComponent(query)}`);
    if (!response.ok) throw new Error('Failed to search expenses');
    return response.json();
  }

  async getExpensesByUser(user) {
    const response = await fetch(`${this.baseUrl}/expenses/user/${encodeURIComponent(user)}`);
    if (!response.ok) throw new Error('Failed to fetch user expenses');
    return response.json();
  }

  async getExpensesByDateRange(startDate, endDate) {
    const response = await fetch(`${this.baseUrl}/expenses/date-range?startDate=${startDate}&endDate=${endDate}`);
    if (!response.ok) throw new Error('Failed to fetch expenses by date range');
    return response.json();
  }

  async getUserStats(user) {
    const response = await fetch(`${this.baseUrl}/expenses/user/${encodeURIComponent(user)}/stats`);
    if (!response.ok) throw new Error('Failed to fetch user stats');
    return response.json();
  }
}

// Initialize service
const expenseService = new ExpenseService();
```

### 2. React Integration Example

```jsx
import React, { useState, useEffect } from 'react';

const ExpenseTracker = () => {
  const [expenses, setExpenses] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  // Load expenses on component mount
  useEffect(() => {
    loadExpenses();
  }, []);

  const loadExpenses = async () => {
    try {
      setLoading(true);
      const data = await expenseService.getAllExpenses();
      setExpenses(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const addExpense = async (expenseData) => {
    try {
      const newExpense = await expenseService.createExpense(expenseData);
      setExpenses(prev => [...prev, newExpense]);
    } catch (err) {
      setError(err.message);
    }
  };

  const updateExpense = async (id, expenseData) => {
    try {
      const updatedExpense = await expenseService.updateExpense(id, expenseData);
      setExpenses(prev => prev.map(exp => exp.id === id ? updatedExpense : exp));
    } catch (err) {
      setError(err.message);
    }
  };

  const deleteExpense = async (id) => {
    try {
      await expenseService.deleteExpense(id);
      setExpenses(prev => prev.filter(exp => exp.id !== id));
    } catch (err) {
      setError(err.message);
    }
  };

  if (loading) return <div>Loading...</div>;
  if (error) return <div>Error: {error}</div>;

  return (
    <div>
      {/* Your expense tracker UI here */}
      {expenses.map(expense => (
        <div key={expense.id}>
          <h3>{expense.name}</h3>
          <p>Amount: ${expense.price * expense.quantity}</p>
          <p>Client: {expense.clientName}</p>
          <p>Project: {expense.projectName}</p>
          <button onClick={() => deleteExpense(expense.id)}>Delete</button>
        </div>
      ))}
    </div>
  );
};
```

### 3. Vue.js Integration Example

```vue
<template>
  <div>
    <div v-if="loading">Loading...</div>
    <div v-else-if="error">Error: {{ error }}</div>
    <div v-else>
      <div v-for="expense in expenses" :key="expense.id">
        <h3>{{ expense.name }}</h3>
        <p>Amount: ${{ expense.price * expense.quantity }}</p>
        <p>Client: {{ expense.clientName }}</p>
        <p>Project: {{ expense.projectName }}</p>
        <button @click="deleteExpense(expense.id)">Delete</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      expenses: [],
      loading: false,
      error: null
    };
  },
  async mounted() {
    await this.loadExpenses();
  },
  methods: {
    async loadExpenses() {
      try {
        this.loading = true;
        this.expenses = await expenseService.getAllExpenses();
      } catch (err) {
        this.error = err.message;
      } finally {
        this.loading = false;
      }
    },
    async addExpense(expenseData) {
      try {
        const newExpense = await expenseService.createExpense(expenseData);
        this.expenses.push(newExpense);
      } catch (err) {
        this.error = err.message;
      }
    },
    async updateExpense(id, expenseData) {
      try {
        const updatedExpense = await expenseService.updateExpense(id, expenseData);
        const index = this.expenses.findIndex(exp => exp.id === id);
        this.expenses.splice(index, 1, updatedExpense);
      } catch (err) {
        this.error = err.message;
      }
    },
    async deleteExpense(id) {
      try {
        await expenseService.deleteExpense(id);
        this.expenses = this.expenses.filter(exp => exp.id !== id);
      } catch (err) {
        this.error = err.message;
      }
    }
  }
};
</script>
```

### 4. Angular Integration Example

```typescript
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ExpenseService {
  private baseUrl = 'http://localhost:8080/api/v1/expenses';

  constructor(private http: HttpClient) {}

  getAllExpenses(): Observable<Expense[]> {
    return this.http.get<Expense[]>(this.baseUrl);
  }

  getExpenseById(id: number): Observable<Expense> {
    return this.http.get<Expense>(`${this.baseUrl}/${id}`);
  }

  createExpense(expense: Expense): Observable<Expense> {
    return this.http.post<Expense>(this.baseUrl, expense);
  }

  updateExpense(id: number, expense: Expense): Observable<Expense> {
    return this.http.put<Expense>(`${this.baseUrl}/${id}`, expense);
  }

  deleteExpense(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  searchExpenses(query: string): Observable<Expense[]> {
    return this.http.get<Expense[]>(`${this.baseUrl}/search?q=${encodeURIComponent(query)}`);
  }

  getExpensesByUser(user: string): Observable<Expense[]> {
    return this.http.get<Expense[]>(`${this.baseUrl}/user/${encodeURIComponent(user)}`);
  }

  getUserStats(user: string): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/user/${encodeURIComponent(user)}/stats`);
  }
}

interface Expense {
  id?: number;
  user: string;
  clientName: string;
  projectName: string;
  name: string;
  price: number;
  quantity: number;
  billable: boolean;
  payType: string;
  details?: string;
  tags?: string;
  date: string;
  createdAt?: string;
  updatedAt?: string;
}
```

## Error Handling

Always implement proper error handling when making API calls:

```javascript
try {
  const expenses = await expenseService.getAllExpenses();
  // Handle success
} catch (error) {
  console.error('Failed to fetch expenses:', error);
  // Show user-friendly error message
  alert('Failed to load expenses. Please try again.');
}
```

## Testing the API

You can test the API using:

1. **Swagger UI**: http://localhost:8080/swagger-ui.html
2. **H2 Console**: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:expensedb)
3. **Postman** or **curl** commands

### Sample curl commands:

```bash
# Get all expenses
curl -X GET http://localhost:8080/api/v1/expenses

# Create new expense
curl -X POST http://localhost:8080/api/v1/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "user": "john.doe",
    "clientName": "Acme Corp",
    "projectName": "Website Redesign",
    "name": "Domain Registration",
    "price": 15.99,
    "quantity": 1,
    "billable": true,
    "payType": "Credit Card",
    "details": "Annual domain registration",
    "tags": "domain,hosting",
    "date": "2024-01-15"
  }'

# Get expenses by user
curl -X GET http://localhost:8080/api/v1/expenses/user/john.doe

# Search expenses
curl -X GET "http://localhost:8080/api/v1/expenses/search?q=domain"

# Get user statistics
curl -X GET http://localhost:8080/api/v1/expenses/user/john.doe/stats
```

## Migration Steps

1. **Backup existing data**: Export your current local storage data
2. **Start the API server**: Run `mvn spring-boot:run`
3. **Test API endpoints**: Use Swagger UI or curl to verify functionality
4. **Update frontend code**: Replace local storage calls with API calls
5. **Import existing data**: Create a migration script to POST your existing data to the API
6. **Test thoroughly**: Verify all CRUD operations work correctly
7. **Deploy**: Update your production environment

## Benefits of API Integration

- **Centralized data storage**: All data stored in a database
- **Multi-user support**: Multiple users can access the same data
- **Data persistence**: Data survives browser refreshes and device changes
- **Advanced features**: Search, filtering, statistics, and reporting
- **Scalability**: Can handle large amounts of data
- **Backup and recovery**: Database backups protect your data
- **Real-time updates**: Multiple clients can see changes immediately
