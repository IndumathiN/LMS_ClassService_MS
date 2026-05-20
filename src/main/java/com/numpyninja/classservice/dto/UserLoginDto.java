package com.numpyninja.classservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.numpyninja.classservice.config.ValidateStatus;

import com.numpyninja.classservice.util.Constants;
import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonIgnoreProperties(value = {"roleIds"}, allowGetters = true)
public class UserLoginDto {
    @NotBlank(message = "UserLoginEmail is mandatory")
    @Pattern(regexp = Constants.REGEX_EMAIL_ID , message = "userLoginEmail " + Constants.MSG_INVALID_EMAIL_ID)
    private String userLoginEmail;

    //private String password;	// Can be deleted, it is not being in use. There is LoginDto exist for password purposes.

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @ValidateStatus
    private String loginStatus;

  //created custom annotation to validate status( accepts only "Active" and "Inactive")
    @ValidateStatus
    //@JsonIgnore
    private String status;

    private List<String> roleIds;

}
