package com.numpyninja.classservice.services;

import com.numpyninja.classservice.dto.AttendanceDto;
import com.numpyninja.classservice.dto.UserDto;
import com.numpyninja.classservice.entity.Attendance;
import com.numpyninja.classservice.entity.Class;
import com.numpyninja.classservice.entity.User;
import com.numpyninja.classservice.exception.DuplicateResourceFoundException;
import com.numpyninja.classservice.exception.ResourceNotFoundException;
import com.numpyninja.classservice.mappers.AttendanceMapper;
import com.numpyninja.classservice.mappers.UserMapper;
import com.numpyninja.classservice.repository.AttendanceRepository;
import com.numpyninja.classservice.repository.ClassRepository;
import com.numpyninja.classservice.clients.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AttendanceServices {
	@Autowired
	private AttendanceRepository attendanceRepository;
	@Autowired
	private ClassRepository classRepository;
	@Autowired
	//private UserRepository userRepository;
	private UserClient userClient;

	@Autowired
	private AttendanceMapper attendanceMapper;
	
	@Autowired
	private UserMapper userMapper;

	// get all Attendances
	public List<AttendanceDto> getAllAttendances() {
		return attendanceMapper.toAttendanceDtoList(attendanceRepository.findAll());
	}

	// get Attendance by id
	public AttendanceDto getAttendanceById(Long id) {
		Attendance attendance = this.attendanceRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Attendance", "Id", id));
		return attendanceMapper.toAttendanceDto(attendance);
	}

	// get Attendance by Student id
	public List<AttendanceDto> getAttendanceForStudent(String studentId) {
		this.userClient.findById(studentId);
				//.orElseThrow(() -> new ResourceNotFoundException("Student Id " + studentId + " not Found!!"));
		// List<Attendance> attendance = this.attendanceRepository.findByUser(user);
		List<Attendance> attendance = this.attendanceRepository.findByStudentId(studentId);
		List<AttendanceDto> attendanceDtos = attendanceMapper.toAttendanceDtoList(attendance);
		return attendanceDtos;
	}

	// get Attendance by Class id
	public List<AttendanceDto> getAttendanceByClass(Long csId) {
		this.classRepository.findById(csId)
				.orElseThrow(() -> new ResourceNotFoundException("Class Id " + csId + " not Found!!"));
		// List<Attendance> attendance = this.attendanceRepository.findByUser(user);
		List<Attendance> attendance = this.attendanceRepository.findByobjClass_csId(csId);
		List<AttendanceDto> attendanceDtos = attendanceMapper.toAttendanceDtoList(attendance);
		return attendanceDtos;
	}

	// get Attendance by Batch id
	public List<AttendanceDto> getAttendanceByBatch(Integer batchId) {
		List<Class> Classes = this.classRepository.findByBatchInClass_batchId(batchId);

		List<Attendance> attendance = null;
		List<Long> csIds = new ArrayList<Long>();

		for (int i = 0; i <= Classes.size() - 1; i++) {
			csIds.add(i, Classes.get(i).getCsId());
		}

		attendance = this.attendanceRepository.findByobjClass_csIdIn(csIds);
		if (attendance.isEmpty())
			throw new ResourceNotFoundException("Attendance", "Batch Id", batchId);
		List<AttendanceDto> attendanceDtos = attendanceMapper.toAttendanceDtoList(attendance);
		return attendanceDtos;
	}

	// Delete Attendance By Id
	public void deleteAttendance(Long AttId) {
		attendanceRepository.findById(AttId)
				.orElseThrow(() -> new ResourceNotFoundException("Attendance", "Id", AttId));
		attendanceRepository.deleteById(AttId);
	}

	// create new Attendance under class
	public AttendanceDto createAttendance(AttendanceDto attendanceDto) {
		Long classId = attendanceDto.getCsId();
		String studentId = attendanceDto.getStudentId();

		Class objClass = classRepository.findById(classId)
				.orElseThrow(() -> new ResourceNotFoundException("Class", "Id", classId));
		UserDto userDto = userClient.findById(studentId);
				//.orElseThrow(() -> new ResourceNotFoundException("Student Id " + studentId + " not found"));

		if (!validAttendanceDate(attendanceDto.getAttendanceDate())) {
			throw new com.numpyninja.classservice.exception.InvalidDataException(
					"Invalid attendance date: must be within 7 days of class date");
		}

		List<Attendance> attendanceRecord = this.attendanceRepository
				.findByobjClass_csIdAndUser_userIdAndAttendanceDate(objClass.getCsId(), userDto.getUserId(),
						attendanceDto.getAttendanceDate());

		// Check if an attendance record already exists for the given classId and
		// studentId
		if (!attendanceRecord.isEmpty()) {
			throw new DuplicateResourceFoundException(String.format("Student %s's attendance is marked for %s, for %s",
					studentId, objClass.getClassTopic(), attendanceDto.getAttendanceDate()));
		}

		Attendance attendance = attendanceMapper.toAttendance(attendanceDto);
		LocalDateTime now = LocalDateTime.now();
		Timestamp timestamp = Timestamp.valueOf(now);
		attendance.setCreationTime(timestamp);
		attendance.setLastModTime(timestamp);

		Attendance newAttendance = attendanceRepository.save(attendance);
		return attendanceMapper.toAttendanceDto(newAttendance);
	}

	private boolean validAttendanceDate(LocalDate classDate) {
		LocalDate dateBefore7days = LocalDate.now().minusDays(7);
		return classDate.isBefore(java.time.LocalDate.now()) && classDate.isAfter(dateBefore7days)
				|| classDate.equals(LocalDate.now());
	}

	// Update new Attendance under class
	public AttendanceDto updateAttendance(AttendanceDto attendanceDto, Long attendanceId) {
		Long classId = attendanceDto.getCsId();
		String studentId = attendanceDto.getStudentId();
		Class objClass = classRepository.findById(classId)
				.orElseThrow(() -> new ResourceNotFoundException("Class", "Id", classId));
		UserDto userDto = userClient.findById(studentId);
				//.orElseThrow(() -> new ResourceNotFoundException("Student Id " + studentId + " not found"));
		Attendance attendanceById = this.attendanceRepository.findById(attendanceId)
				.orElseThrow(() -> new ResourceNotFoundException("Attendance", "Id", attendanceId));
		Attendance updateAttendance = attendanceMapper.toAttendance(attendanceDto);

		//User user = userMapper.user(userDto);
		
		updateAttendance.setAttId(attendanceId);
		updateAttendance.setObjClass(objClass);
		//updateAttendance.setUser(user);
		updateAttendance.setStudentId(attendanceDto.getStudentId());
		updateAttendance.setCreationTime(attendanceById.getCreationTime());
		updateAttendance.setLastModTime(Timestamp.valueOf(LocalDateTime.now()));
		Attendance updatedAttendance = this.attendanceRepository.save(updateAttendance);
		AttendanceDto updatedAttendanceDto = attendanceMapper.toAttendanceDto(updatedAttendance);
		return updatedAttendanceDto;
	}

}
