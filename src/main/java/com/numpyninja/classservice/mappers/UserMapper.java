package com.numpyninja.classservice.mappers;

import com.numpyninja.classservice.dto.UserDto;
import com.numpyninja.classservice.dto.UserLoginDto;
import com.numpyninja.classservice.dto.UserLoginRoleDTO;
import com.numpyninja.classservice.dto.UserRoleIdDTO;
import com.numpyninja.classservice.dto.UserRoleMapSlimDTO;
import com.numpyninja.classservice.dto.UserRoleProgramBatchSlimDto;
import com.numpyninja.classservice.dto.UserRoleProgramBatchMapDto;
import com.numpyninja.classservice.dto.UserRoleProgramBatchDto;
import com.numpyninja.classservice.dto.UserAndRoleDTO;
import com.numpyninja.classservice.entity.User;
import com.numpyninja.classservice.entity.UserLogin;
import com.numpyninja.classservice.entity.UserRoleMap;
import com.numpyninja.classservice.entity.UserRoleProgramBatchMap;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto userDto(User user);

    User user(UserDto userDto);

    List<UserDto> userDtos(List<User> users);


    //for user role creation
    User toUser(UserAndRoleDTO userAndRoleDto);

    User toUser(UserLoginRoleDTO userLoginRoleDTO);

    UserLogin toUserLogin(UserLoginDto userLogin);


    UserRoleMap userRoleMap(UserRoleMapSlimDTO userRoleMapSlimDto);

    List<UserRoleMap> userRoleMapList(List<UserRoleMapSlimDTO> userRoleMapSlimDto);

    UserRoleMap userRoleMap(UserAndRoleDTO userAndRoleDto);
    
    UserRoleMap userRole(UserRoleIdDTO updateRoleId);
    
    List<UserRoleMap> touserRoleMapList(List<UserAndRoleDTO> userAndRoleDto);

    //UserRoleDTO userRoleDto(UserRoleMap userRoleMap);

    @Mapping(source = "role.roleId", target = "roleId")
    UserRoleMapSlimDTO toUserSlimRoleMapDto(UserRoleMap userRoleMap);

    @Mapping(source = "batchId", target = "batch.batchId")
    UserRoleProgramBatchMap toUserRoleProgramBatchMap(UserRoleProgramBatchSlimDto userRoleProgramBatchSlimDto);


    List<UserRoleProgramBatchDto> toUserRoleProgramBatchMapDtoList(List<UserRoleProgramBatchMap> UserProgBatch);

   // List<UserRoleMapSlimDTO> toUserRoleMapSlimDtos(List<UserRUserRoleMapDTO.javaoleMap> userRoleMaps);
    List<UserRoleMapSlimDTO> toUserRoleMapSlimDtos(List<UserRoleMap> userRoleMaps);

}
