package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateDto;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.dao.EmployeeDao;
import model.entities.Employee;

import java.time.LocalDate;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeDao dao;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl (EmployeeDao dao, EmployeeMapper mapper){
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateDto createDto) {
        if(createDto.fullName() == null || createDto.fullName().isBlank()){
            throw new EmployeeException("Name cannot be blank");
        }

        if(createDto.hireDate().isAfter(LocalDate.now())){
            throw new EmployeeException("Hire date cannot be in the future");
        }

        if(createDto.salary() == null || createDto.salary() <= 0){
            throw new EmployeeException("Salary must be greater than 0");
        }

        Employee employee = mapper.fromEmployeeCreateDto(createDto);
        Employee savedEmployee = dao.save(employee);
        return mapper.toEmployeeResponse(savedEmployee);
    }

    @Override
    public EmployeeResponse updateById(Long id, EmployeeUpdateDto dto) {
        Employee existingEmployee = dao.getById(id);
        if (existingEmployee == null) {
            throw new EmployeeException("Employee with ID " + id + " not found");
        }

        if (dto.fullName() == null || dto.fullName().isBlank()) {
            throw new EmployeeException("Name cannot be blank");
        }

        if (dto.hireDate().isAfter(LocalDate.now())) {
            throw new EmployeeException("Hire date cannot be in the future");
        }

        if(dto.salary() == null || dto.salary() <= 0){
            throw new EmployeeException("Salary must be greater than 0");
        }

        existingEmployee.setFullName(dto.fullName());
        existingEmployee.setSalary(dto.salary());
        existingEmployee.setHireDate(dto.hireDate());
        Employee updatedEmployee = dao.updateById(id, existingEmployee);
        return mapper.toEmployeeResponse(updatedEmployee);
    }

    @Override
    public Boolean deleteById(Long id) {
        Employee existingEmployee = dao.getById(id);
        if (existingEmployee == null) {
            return false;
        }
        dao.deleteById(id);
        return true;
    }

    @Override
    public List<EmployeeResponse> getAllEmployee(int offset, int limit) {
        return dao.getAll(offset, limit)
                .stream()
                .map(mapper::toEmployeeResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getById(Long id) {
        Employee employee = dao.getById(id);
        if (employee == null) {
            throw new EmployeeException("Employee with ID " + id + " not found");
        }
        return mapper.toEmployeeResponse(employee);
    }
}
