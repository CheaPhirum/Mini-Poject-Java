package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateDto;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeCreateDto createDto);
    List<EmployeeResponse> getAllEmployee(int offset, int limit);
    EmployeeResponse getById(Long id);
    EmployeeResponse updateById(Long id, EmployeeUpdateDto employeeUpdateDto);
    Boolean deleteById(Long id);
}
