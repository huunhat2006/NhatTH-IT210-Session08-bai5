package com.restaurant.it210session08bai5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = TourCodeValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TourCode {
    String message() default "Mã tour sai định dạng (VN_12345 hoặc INT_12345)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}