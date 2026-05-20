package com.numpyninja.classservice.dto;


import jakarta.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.numpyninja.classservice.config.ValidateStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRoleMapOrgDTO {
	
	@JsonProperty("userId")
	private String userId;
	
	@NotEmpty(message = "Role Id is mandatory")
	@JsonProperty("roleId")
	private String roleId;
	
	//@JsonProperty("roleName")
	//private String roleName;
	
	//created custom annotation to validate status( accepts only "Active" and "Inactive")
    @ValidateStatus
	@NotEmpty(message = "Role Status is Mandatory")
	@JsonProperty("userRoleStatus")
	private String userRoleStatus;
}
