package com.numpyninja.classservice.mappers;

import java.util.List;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.numpyninja.classservice.dto.AssignmentDto;
import com.numpyninja.classservice.entity.Assignment;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {

    @Mapping(source = "assignment.batch.batchId", target = "batchId")
    @Mapping(source = "assignment.user.userId", target = "createdBy")
    @Mapping(source = "assignment.user1.userId", target = "graderId")
    @Mapping(source = "assignment.aclass.csId", target = "csId")
    AssignmentDto toAssignmentDto(Assignment assignment);

    @InheritInverseConfiguration
    Assignment toAssignment(AssignmentDto assignmentDto);

    List<AssignmentDto> toAssignmentDtoList(List<Assignment> assignments);

    List<Assignment> toAssignmentList(List<AssignmentDto> assignmentDtos);
}