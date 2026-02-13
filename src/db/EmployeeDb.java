package db;

import model.entities.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {

    private static List<Employee> employee = new ArrayList<>(){{
        add(new Employee(
                "Employee1",
                3000.00,
                LocalDate.of(2026, 1, 31)
        ));
        add(new Employee(
                "Employee2",
                3500.00,
                LocalDate.of(2025, 12, 15)
        ));
        add(new Employee(
                "Employee3",
                2700.00,
                LocalDate.now()
        ));
        add(new Employee(
                "Employee4",
                3050.00,
                LocalDate.of(2020, 1, 11)
        ));
        add(new Employee(
                "Employee5",
                400.00,
                LocalDate.of(2015, 12, 25)
        ));
        add(new Employee(
                "Employee6",
                100.00,
                LocalDate.now()
        ));
    }};

    public List<Employee> getEmployeeList() {
        return employee;
    }
}
