package com.numpyninja.classservice.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRoleIdDTO {
	
	/*
	 * @NotEmpty(message="Role Id is mandatory")
	 * 
	 * @JsonProperty("roleId") private String roleId;
	 */
    
	@NotNull
    @NotEmpty(message = "User Role Info is mandatory")
    @Valid
    @JsonProperty("userRoleList")
    private List<String> userRoleList;
    
    

}
