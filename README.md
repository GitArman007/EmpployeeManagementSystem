# Employee Management System (Core Java, No DB, No JDBC)

A console-based Employee Management System built entirely with **Core Java** —
no database, no JDBC, no external frameworks. Data is persisted between runs
using plain Java file serialization (a local `employees.dat` file).

## OOP Concepts Used

| Concept | Where |
|---|---|
| **Abstraction** | `Employee` is an abstract class; `EmployeeService` is an interface |
| **Encapsulation** | All fields are `private` with validated getters/setters |
| **Inheritance** | `Manager`, `Developer`, `Intern` extend `Employee` |
| **Polymorphism** | `calculateNetSalary()` and `getRole()` behave differently per subclass, resolved at runtime |
| **Exception Handling** | Custom checked exceptions: `EmployeeNotFoundException`, `DuplicateEmployeeException` |

## Project Structure

```
EmployeeManagementSystem/
└── src/
    └── com/employee/
        ├── model/
        │   ├── Employee.java        (abstract base class)
        │   ├── Manager.java
        │   ├── Developer.java
        │   └── Intern.java
        ├── exception/
        │   ├── EmployeeNotFoundException.java
        │   └── DuplicateEmployeeException.java
        ├── service/
        │   ├── EmployeeService.java       (interface)
        │   └── EmployeeServiceImpl.java   (in-memory ArrayList + file persistence)
        ├── util/
        │   └── FileHandler.java     (plain Java serialization to a local file)
        └── main/
            └── EmployeeManagementApp.java (console menu / entry point)
```

## How to Compile & Run

From the `EmployeeManagementSystem` folder:

```bash
mkdir bin
javac -d bin $(find src -name "*.java")
cd bin
java com.employee.main.EmployeeManagementApp
```

## Features

1. Add Employee (Manager / Developer / Intern)
2. View All Employees
3. Search Employee by ID
4. Update Employee
5. Delete Employee
6. Search by Department
7. Search by Name
8. Sort by Name
9. Sort by Net Salary
10. View Total Salary Expense
0. Exit (auto-saves data to `employees.dat`)

## Notes

- **No database** is used — all data lives in an in-memory `ArrayList<Employee>`.
- **No JDBC** — persistence between runs is done via plain `ObjectOutputStream`/`ObjectInputStream`
  writing to a local file (`employees.dat`), which is just core Java I/O, not a database driver.
- Salary calculation differs per role (polymorphism):
  - **Manager**: base + (₹500 × team size) + 20% managerial allowance
  - **Developer**: base + (₹1000 × years of experience) + 10% tech allowance
  - **Intern**: flat stipend (base salary only)
