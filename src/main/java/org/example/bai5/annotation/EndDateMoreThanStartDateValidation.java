package org.example.bai5.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.bai5.model.TourDTO;

public class EndDateMoreThanStartDateValidation implements ConstraintValidator<EndDateMoreThanStartDateValid, TourDTO> {
    @Override
    public boolean isValid(TourDTO value, ConstraintValidatorContext context) {
        context.buildConstraintViolationWithTemplate("Ngày kết thúc phải lớn hơn ngày bắt đầu")
                .addPropertyNode("endDate")
                .addConstraintViolation();
        if (value.getStartDate() == null || value.getEndDate() == null) return true;
        return value.getEndDate().isAfter(value.getStartDate());
    }
}
