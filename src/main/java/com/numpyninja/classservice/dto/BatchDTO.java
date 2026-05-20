package com.numpyninja.classservice.dto;

import jakarta.validation.constraints.*;

import com.numpyninja.classservice.config.ValidateStatus;
import com.numpyninja.classservice.util.Constants;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BatchDTO {
	private Integer batchId;


	@NotNull(message = "Batch Name is mandatory")
	@Pattern(regexp = Constants.REGEX_ALPHANUMERIC_HYPHEN,
			message = "batchName " + Constants.MSG_ALPHANUMERIC_HYPHEN)
	private String batchName;

	@Pattern(regexp = Constants.REGEX_DESCRIPTION_ALPHA_NUMERIC_SPCL,
			message = "batchDescription " + Constants.MSG_DESCRIPTION_ALPHA_NUMERIC_SPCL)
	private String batchDescription;
	

	@NotBlank ( message = "Batch status is needed"  )
	//created custom annotation to validate status( accepts only "Active" and "Inactive")
	@ValidateStatus
	private String batchStatus;
	
	@Positive ( message = " No of Classes is needed; It should be a positive number " )
	@Max(value = 99, message = "No of classes should be a 1 digit or 2 digit number. Cannot exceed 2 digits")
	private int batchNoOfClasses;
	
	@NotNull ( message = " ProgramId field is needed; It should be a positive number " )
	@Positive ( message = " ProgramId should be a positive number " )
	private Long programId;

	@Pattern(regexp = Constants.REGEX_MIN_2_ALPHA_NUMERIC,
			message = "programName " + Constants.MSG_ALPHANUMERIC_ONLY_MIN_2)
	private String programName;
	
}
