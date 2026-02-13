package controller;

import db.EmployeeDb;
import dto.*;
import exception.EmployeeException;
import model.service.EmployeeService;
import view.EmployeeView;

import java.util.List;
import java.util.Scanner;

public class EmployeeController {
    private int pageSize = 5;
    private int currentPage = 1;
    Scanner scanner = new Scanner(System.in);
    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController(EmployeeView view, EmployeeService service){
        this.view = view;
        this.service = service;
    }

    public void create() {
        try {
            EmployeeCreateDto createDto = view.displayCreateRequest();
            EmployeeResponse response = service.createEmployee(createDto);
            System.out.println("\n[+] Employee created successfully!");
            view.displaySingleEmployee(response);
        } catch (EmployeeException e) {
            System.out.println("[-] Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[-] Unexpected error occurred: " + e.getMessage());
        }
    }

    public void update() {
        try {
            EmployeeUpdateDto updateDto = view.displayUpdateRequest();
            EmployeeResponse response = service.updateById(updateDto.id(), updateDto);
            System.out.println("\n[+] Employee updated successfully!");
            view.displaySingleEmployee(response);
        } catch (EmployeeException e) {
            System.out.println("[-] Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[-] Unexpected error occurred: " + e.getMessage());
        }
    }

    public void displayEmployees() {
        try {
            EmployeeDb employeeDb = new EmployeeDb();
            int size = employeeDb.getEmployeeList().size();
            int totalPages = (size + pageSize - 1) / pageSize;
            int offset = (currentPage - 1) * pageSize;
            List<EmployeeResponse> employeeList = service.getAllEmployee(offset, pageSize);

            if (employeeList.isEmpty()) {
                System.out.println("\n[-] No employees found on this page.");
            } else {
                view.displayEmployeeTable(employeeList);
            }
            System.out.println("==>>>Page " + currentPage + " of " + totalPages + "<<<===");
        } catch (Exception e) {
            System.out.println("[-] Error displaying employees: " + e.getMessage());
        }
    }

    private void nextPage() {
        try {
            EmployeeDb employeeDb = new EmployeeDb();
            int size = employeeDb.getEmployeeList().size();
            int totalPages = (size + pageSize - 1) / pageSize;
            if (currentPage < totalPages) {
                currentPage++;
            } else {
                System.out.println("[-] You are already on the last page.");
            }
        } catch (Exception e) {
            System.out.println("[-] Error navigating to next page: " + e.getMessage());
        }
    }

    private void previousPage() {
        try {
            if (currentPage > 1) {
                currentPage--;
            } else {
                System.out.println("[-] You are already on the first page.");
            }
        } catch (Exception e) {
            System.out.println("[-] Error navigating to previous page: " + e.getMessage());
        }
    }

    private void goToPage() {
        try {
            System.out.print("[+] Enter page number to go to: ");
            int page = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            EmployeeDb employeeDb = new EmployeeDb();
            int size = employeeDb.getEmployeeList().size();
            int totalPages = (size + pageSize - 1) / pageSize;

            if (page >= 1 && page <= totalPages) {
                currentPage = page;
            } else {
                System.out.println("[-] Page must be between 1 and " + totalPages);
            }
        } catch (Exception e) {
            System.out.println("[-] Invalid input. Please enter a valid page number.");
            scanner.nextLine(); // Clear buffer
        }
    }

    public void delete() {
        try {
            EmployeeDeleteDto deleteDto = view.displayDeleteRequest();
            Long id = deleteDto.id();
            Boolean response = service.deleteById(id);
            if (response) {
                System.out.println("\n[+] Employee with ID " + id + " has been deleted successfully.");
            } else {
                System.out.println("[-] Employee with ID " + id + " was not found.");
            }
        } catch (EmployeeException e) {
            System.out.println("[-] Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[-] Unexpected error occurred: " + e.getMessage());
        }
    }

    public void getById() {
        try {
            Long id = view.displayGetByIdRequest();
            EmployeeResponse employeeResponse = service.getById(id);
            System.out.println("\n[+] Employee found:");
            view.displaySingleEmployee(employeeResponse);
        } catch (EmployeeException e) {
            System.out.println("[-] Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[-] Unexpected error occurred: " + e.getMessage());
        }
    }

    private void setPageSize() {
        System.out.print("[+] Enter new page size: ");
        try {
            int newSize = scanner.nextInt();
            scanner.nextLine();

            if (newSize <= 0) {
                System.out.println("[-] Page size must be greater than 0.");
                return;
            }
            pageSize = newSize;
            currentPage = 1;
            System.out.println("[+] Page size updated to " + pageSize);
        } catch (Exception e) {
            System.out.println("[-] Invalid number!");
            scanner.nextLine();
        }
    }

    public void handlePaginationMenu() {
        currentPage = 1;

        while(true) {
            displayEmployees();

            // Show pagination menu
            int option = view.showPaginationMenu();

            switch(option) {
                case 1 -> setPageSize();
                case 2 -> goToPage();
                case 3 -> nextPage();
                case 4 -> previousPage();
                case 0 -> {
                    return;
                }
                default -> System.out.println("[-] Invalid option. Please choose between 0-4.");
            }
        }
    }

    public void run(){
        while(true){
            try {
                int option = view.showMenuAndGetOption();
                switch(option){
                    case 1 -> create();
                    case 2 -> handlePaginationMenu();
                    case 3 -> getById();
                    case 4 -> update();
                    case 5 -> delete();
                    case 0 -> {
                        System.out.println("\n[+] Thank you for using Employee Management System!");
                        System.out.println("[+] Exiting...");
                        System.exit(0);
                    }
                    default -> System.out.println("[-] Invalid option. Please choose between 0-5.");
                }
            } catch (Exception e) {
                System.out.println("[-] Error: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}