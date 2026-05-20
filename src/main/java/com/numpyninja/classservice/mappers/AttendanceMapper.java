package com.numpyninja.classservice.mappers;

import com.numpyninja.classservice.dto.AttendanceDto;
import com.numpyninja.classservice.entity.Attendance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AttendanceMapper {

    @Mapping(source = "objClass.csId", target = "csId")
    AttendanceDto toAttendanceDto(Attendance attendance);

    @Mapping(source = "csId", target = "objClass.csId")
    Attendance toAttendance(AttendanceDto dto);

    List<AttendanceDto> toAttendanceDtoList(List<Attendance> attendances);
}
//@Mapper(componentModel = "spring")//, uses = { ClassScheduleMapper.class, UserMapper.class })
//public interface AttendanceMapper {
//
//	AttendanceMapper INSTANCE = Mappers.getMapper(AttendanceMapper.class);
//
//	@Mapping(source = "attendance.objClass.csId", target = "csId")
//	//@Mapping(source = "attendance.user.userId", target = "studentId")
//	AttendanceDto toAttendanceDto(Attendance attendance);
//
//	@Mapping(source = "attendanceDto.csId", target = "objClass.csId")
//	//@Mapping(source = "attendanceDto.studentId", target = "user.userId")
//	Attendance toAttendance(AttendanceDto attendanceDto);
//
//	List<AttendanceDto> toAttendanceDtoList(List<Attendance> attendances);
//
//	List<Attendance> toAttendanceList(List<AttendanceDto> AttendanceDtos);
//}
