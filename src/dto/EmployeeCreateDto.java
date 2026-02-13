package dto;

import lombok.Builder;
import java.time.LocalDate;

@Builder
public record EmployeeCreateDto(
        String fullName,
        Double salary,
        LocalDate hireDate
) {
}
