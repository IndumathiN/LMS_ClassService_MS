package com.numpyninja.classservice.config;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class StatusValidator implements ConstraintValidator<ValidateStatus, String>{

	@Override
	public boolean isValid(String status, ConstraintValidatorContext cxt) {
		
		List<String> statusList = Arrays.asList("active", "inactive");
        
		return Objects.nonNull(status) && statusList.contains(status.toLowerCase());
	}

}
