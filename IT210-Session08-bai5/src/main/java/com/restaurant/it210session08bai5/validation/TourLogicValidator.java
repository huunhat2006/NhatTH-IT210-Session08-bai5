package com.restaurant.it210session08bai5.validation;

import com.restaurant.it210session08bai5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class TourLogicValidator implements ConstraintValidator<ValidTour, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        if (dto.getChildPrice() != null && dto.getAdultPrice() != null &&
                dto.getChildPrice() > dto.getAdultPrice()) {

            context.buildConstraintViolationWithTemplate("Giá trẻ em phải <= giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();

            valid = false;
        }

        if (dto.getStartDate() != null && dto.getEndDate() != null &&
                dto.getEndDate().isBefore(dto.getStartDate())) {

            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();

            valid = false;
        }

        return valid;
    }
}