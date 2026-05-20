package com.numpyninja.classservice.controller;

import java.io.FileNotFoundException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.numpyninja.classservice.dto.ClassDto;
import com.numpyninja.classservice.dto.ClassRecordingDTO;
import com.numpyninja.classservice.exception.DuplicateResourceFoundException;
import com.numpyninja.classservice.exception.ResourceNotFoundException;
import com.numpyninja.classservice.services.ClassService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("class/")
@Slf4j
@Tag(name = "Class Controller", description = "Class CRUD Operations")
//@Api(tags="Class Controller", description="Class CRUD Operations")
public class ClassController {

	private static final Logger logger = LoggerFactory.getLogger(ClassController.class);

	@Autowired
	ClassService classServices;

	// createClass
	@PostMapping(path = "/CreateClassSchedule", consumes = "application/json", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Create new Class")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<ClassDto> createAndSaveClass(@Valid @RequestBody ClassDto classDTO)
			throws DuplicateResourceFoundException {
		ClassDto savedClassDTO = classServices.createClass(classDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedClassDTO);
	}

	// GetAllClasses
	@GetMapping(value = "allClasses", produces = "application/json")
	@Operation(summary = "Get all Class List")
	public ResponseEntity<?> getAllClassesList() throws ResourceNotFoundException {
		System.out.println("CLASS SERVICE ************");
		List<ClassDto> ClassesList = classServices.getAllClasses();
		return ResponseEntity.ok(ClassesList);
	}

	// GetClassesByClassId
	@GetMapping(path = "classById/{classId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Get Class details by ID")
	public ResponseEntity<?> getClassesById(@PathVariable("classId") @NotNull @Positive Long classId)
			throws ResourceNotFoundException {
		ClassDto classesDTOList = classServices.getClassByClassId(classId);
		return ResponseEntity.ok(classesDTOList);
	}

	// GetAllClassesByClassTopic
	@GetMapping(value = "classByTopic/{classTopic}", produces = "application/json")
	@Operation(summary = "Get all Classes by Class Topic ")
	public ResponseEntity<?> getAllClassesByClassTopic(@PathVariable("classTopic") @NotBlank String classTopic)
			throws ResourceNotFoundException {
		List<ClassDto> ClassesList = classServices.getClassesByClassTopic(classTopic);
		return ResponseEntity.ok(ClassesList);
	}

	// get all classes by batchId
	@GetMapping(path = "classesByBatch/{batchId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Get all Classes by Batch ID")
	public ResponseEntity<?> getClassesByBatchId(@PathVariable("batchId") @NotNull @Positive Integer batchId)
			throws ResourceNotFoundException {
		List<ClassDto> classesDTOList = classServices.getClassesByBatchId(batchId);
		return ResponseEntity.ok(classesDTOList);
	}

	// get all classes by classStaffId
	@GetMapping(path = "classesByStaff/{staffId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Get all Classes by Staff ID")
	public ResponseEntity<?> getClassesByStaffId(@PathVariable(value = "staffId") @NotBlank String staffId)
			throws ResourceNotFoundException {
		List<ClassDto> classesDTOList = classServices.getClassesByStaffId(staffId);
		return ResponseEntity.ok(classesDTOList);
	}

	@GetMapping(path = "upcomingClasses/{studentId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Get all Upcoming Classes for particular Student")
	public ResponseEntity getUpcomingClassesForStudent(@PathVariable(value = "studentId") String studentId)
			throws ResourceNotFoundException {
		List<ClassDto> classesDTOList = classServices.getUpcomingClassesForStudent(studentId);
		return ResponseEntity.ok(classesDTOList);
	}

	// Update Class Schedule by Id
	@PutMapping(path = "updateClass/{classId}", consumes = "application/json", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Update Class Schedule by Class ID")
	//@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<ClassDto> updateClassScheduleById(@PathVariable @NotNull @Positive Long classId,
			@Valid @RequestBody ClassDto modifyClassSchedule) throws ResourceNotFoundException {
		return ResponseEntity.ok(classServices.updateClassByClassId(classId, modifyClassSchedule));
	}

	// DeleteClassById
	@DeleteMapping(path = "deleteByClass/{classId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Delete Class by Class ID")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<?> deleteByClassId(@PathVariable("classId") @NotNull @Positive Long classId)
			throws ResourceNotFoundException {
		boolean deleted = classServices.deleteByClassId(classId);
		if (deleted)
			return ResponseEntity.status(HttpStatus.OK).build();
		else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	// Update Class Recording by ClassId
	@PutMapping(path = "updateClassrecording/{classId}", consumes = "application/json", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Update Class Recordings By Class ID")
	@PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_STAFF')")
	public ResponseEntity<ClassDto> updateClassRecordingByClassId(@PathVariable @NotNull @Positive Long classId,
			@Valid @RequestBody ClassRecordingDTO classRecordingDTO) throws ResourceNotFoundException {
		return ResponseEntity.ok(classServices.updateClassRecordingByClassId(classId, classRecordingDTO));
	}

	// get class Recording by classId
	@GetMapping(path = "classRecordings/{classId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Get Class Recordings by Class ID")
	public ResponseEntity<ClassRecordingDTO> getClassRecordingByClassId(
			@PathVariable("classId") @NotNull @Positive Long classId)
			throws ResourceNotFoundException, FileNotFoundException {
		return ResponseEntity.ok(classServices.getClassRecordingByClassId(classId));
	}

	@GetMapping(path = "batchRecordings/{batchId}", produces = "application/json")
	@ResponseBody
	@Operation(summary = "Get Class Recordings by Batch ID")
	public ResponseEntity<List<ClassRecordingDTO>> getClassRecordingByBatchId(
			@PathVariable("batchId") @NotNull @Positive Integer batchId) throws ResourceNotFoundException {
		return ResponseEntity.ok(classServices.getClassesRecordingByBatchId(batchId));
	}

	@GetMapping(path = "classrecordings")
	@Operation(summary = "Get All Recordings")
	public ResponseEntity<List<ClassRecordingDTO>> getAllClassRecordings() {
		return ResponseEntity.ok(classServices.getAllClassRecordings());
	}

	@GetMapping(path = "download/{csId}")
	@Operation(summary = "Download Class Recordings")
	public ResponseEntity<ClassRecordingDTO> downloadClassRecordings(@PathVariable Long csId)
			throws FileNotFoundException {
		ClassRecordingDTO recording = classServices.getClassRecordingByClassId(csId);

		return ResponseEntity.ok().body(recording);
	}

}
