package com.numpyninja.classservice.dto;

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
public class BatchSlimDto {

    private Integer batchId;

    private String batchName;

    //created custom annotation to validate status( accepts only "Active" and "Inactive")
    @ValidateStatus
    @JsonProperty("userBatchStatus")
    private String userRoleProgramBatchStatus;

}
