package org.example.bai5.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.bai5.model.TourDTO;

public class AdultPriceMoreThanChildPriceValidation
        implements ConstraintValidator<AdultPriceMoreThanChildPriceValid, TourDTO> {

    @Override
    public boolean isValid(TourDTO value, ConstraintValidatorContext context) {
        context.buildConstraintViolationWithTemplate("Giá vé người lớn phải lớn hơn trẻ con")
                .addPropertyNode("childPrice")
                .addConstraintViolation();
        if (value == null) {
            return true;
        }
        if (value.getAdultPrice() == null || value.getChildPrice() == null) {
            return true;
        }

        return value.getAdultPrice() > value.getChildPrice();
    }
}