package com.numpyninja.classservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.numpyninja.classservice.util.Constants;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRoleMapDTO {
    @JsonProperty("userId")
    private String userId;

    @NotEmpty(message = "User First Name is cannot be null or empty")
    @JsonProperty("userFirstName")
    private String userFirstName;

    @NotEmpty(message = "User Last Name is cannot be null or empty")
    @JsonProperty("userLastName")
    private String userLastName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("userMiddleName")
    private String userMiddleName;

    @NotEmpty(message = "Phone Number is required")
    @JsonProperty("userPhoneNumber")
    private String userPhoneNumber;

    @JsonProperty("userLocation")
    private String userLocation;

    @JsonProperty("userTimeZone")
    private String userTimeZone;

    @JsonProperty("userLinkedinUrl")
    private String userLinkedinUrl;

    @JsonProperty("userEduUg")
    private String userEduUg;

    @JsonProperty("userVisaStatus")
    private String userVisaStatus;

    @Pattern(regexp = Constants.REGEX_EMAIL_ID ,
            message = "userLoginEmail " + Constants.MSG_INVALID_EMAIL_ID)
    @JsonProperty("userLoginEmail")
    private String userLoginEmail;
    private String roleId;
    private String roleName;
}
