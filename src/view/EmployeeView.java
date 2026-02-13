package view;

import dto.*;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {
    private static final Scanner scanner = new Scanner(System.in);

    public EmployeeCreateDto displayCreateRequest(){
        String fullName = getValidString();
        Double salary = getValidDouble();
        LocalDate hireDate = getValidDate();

        return new EmployeeCreateDto(fullName, salary, hireDate);
    }

    public EmployeeUpdateDto displayUpdateRequest() {
        Long id = getValidLong("[+] Enter Employee ID to update: ");
        String fullName = getValidString();
        Double salary = getValidDouble();
        LocalDate hireDate = getValidDate();

        return new EmployeeUpdateDto(id, fullName, salary, hireDate);
    }

    public EmployeeDeleteDto displayDeleteRequest() {
        Long id = getValidLong("[+] Enter Employee ID to delete: ");
        return new EmployeeDeleteDto(id);
    }

    public Long displayGetByIdRequest() {
        return getValidLong("[+] Enter employee ID: ");
    }

    public int showMenuAndGetOption(){
        System.out.println("""
               ===== [[ Employee Management System ]] =====
               1. Create Employee
               2. Get All Employees
               3. Get By ID
               4. Update Employee
               5. Delete Employee
               0. Exit
               """);
        return getValidInt("[+] Choose an option: ");
    }

    public int showPaginationMenu(){
        System.out.println("""
               ===== [[ Pagination Options ]] =====
               1. Set up page size
               2. Go to page
               3. Next page
               4. Previous page
               0. Back to main menu
               """);
        return getValidInt("[+] Choose an option: ");
    }

    public void displayEmployeeTable(List<EmployeeResponse> responses){
        Table table = new Table(4, BorderStyle.UNICODE_BOX_HEAVY_BORDER_WIDE);
        String [] columns ={"ID","Full Name","Salary","Hire Date"};
        for(String column: columns){
            table.addCell(column);
        }
        responses.forEach(employee->{
            table.addCell(employee.id().toString());
            table.addCell(employee.fullName());
            table.addCell(String.format("%.2f", employee.salary()));
            table.addCell(employee.hireDate().toString());
        });

        System.out.println(table.render());
    }

    public void displaySingleEmployee(EmployeeResponse response) {
        Table table = new Table(4, BorderStyle.UNICODE_BOX_HEAVY_BORDER_WIDE);
        table.addCell(
                " Employee Information ",
                new CellStyle(CellStyle.HorizontalAlign.center),
                4
        );
        table.addCell(" ID ");
        table.addCell(response.id().toString(), 3);
        table.addCell(" Full Name ");
        table.addCell(response.fullName(), 3);
        table.addCell(" Salary ");
        table.addCell(String.format("%.2f", response.salary()), 3);
        table.addCell(" Hire Date ");
        table.addCell(response.hireDate().toString(), 3);

        System.out.println(table.render());
    }

    private String getValidString() {
        while (true) {
            try {
                System.out.print("[+] Enter Full Name: ");
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("[-] Input cannot be empty. Please try again.");
                    continue;
                }
                return input;
            } catch (Exception e) {
                System.out.println("[-] Invalid input. Please try again.");
                scanner.nextLine(); // Clear buffer
            }
        }
    }

    private Long getValidLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                long value = Long.parseLong(input);
                if (value <= 0) {
                    System.out.println("[-] ID must be a positive number. Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("[-] Invalid number format. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("[-] Invalid input. Please try again.");
            }
        }
    }

    private Double getValidDouble() {
        while (true) {
            try {
                System.out.print("[+] Enter Salary: ");
                String input = scanner.nextLine().trim();
                double value = Double.parseDouble(input);
                if (value <= 0) {
                    System.out.println("[-] Amount must be greater than 0. Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("[-] Invalid number format. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("[-] Invalid input. Please try again.");
            }
        }
    }

    public Integer getValidInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[-] Invalid number format. Please enter a valid integer.");
            } catch (Exception e) {
                System.out.println("[-] Invalid input. Please try again.");
            }
        }
    }

    private LocalDate getValidDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {
            try {
                System.out.print("[+] Enter Hire Date (Format yyyy-MM-dd): ");
                String input = scanner.nextLine().trim();
                LocalDate date = LocalDate.parse(input, formatter);
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("[-] Invalid date format. Please use yyyy-MM-dd format (e.g., 2026-01-15).");
            } catch (Exception e) {
                System.out.println("[-] Invalid input. Please try again.");
            }
        }
    }
}
