package com.numpyninja.classservice.repository;

import com.numpyninja.classservice.entity.AssignmentSubmit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentSubmitRepository extends JpaRepository<AssignmentSubmit, Long> {

	List<AssignmentSubmit> findByUser_userId(String userId);

	@Query(value = "select * FROM tbl_lms_submissions WHERE sub_student_id= :stdId AND sub_a_id= :assignId", nativeQuery = true)
	Optional<List<AssignmentSubmit>> findByStudentIdAndAssignmentId(String stdId, Long assignId);

	@Query(value = "select * FROM tbl_lms_submissions WHERE sub_a_id= :assignmentId", nativeQuery = true)
	List<AssignmentSubmit> getGradesByAssignmentId(Long assingmentId);

	@Query(value = "select * FROM tbl_lms_submissions WHERE sub_student_id= :studentID AND grade > -1;", nativeQuery = true)
	List<AssignmentSubmit> getGradesByStudentID(String studentID);

	List<AssignmentSubmit> findByAssignment_Batch_BatchId(Integer batchId);

	List<AssignmentSubmit> findByAssignment_AssignmentIdIn(List<Long> assignmentIds);

	List<AssignmentSubmit> findByAssignment_assignmentId(Long assignmentId);

	//@Query(value = "SELECT s.* FROM tbl_lms_submissions s Inner JOIN tbl_lms_assignments a ON s.sub_a_id = a.a_id Inner JOIN tbl_lms_batch b ON a.a_batch_id= b.batch_id WHERE b.batch_program_id = ?1", nativeQuery = true)
	//List<AssignmentSubmit> getGradesByProgramId(Long programId);
	
	@Query(value = """
	        SELECT s.* 
	        FROM tbl_lms_submissions s 
	        INNER JOIN tbl_lms_assignments a ON s.sub_a_id = a.a_id 
	        INNER JOIN tbl_lms_batch b ON a.a_batch_id = b.batch_id 
	        WHERE b.batch_program_id = :programId
	        """, nativeQuery = true)
	List<AssignmentSubmit> getGradesByProgramId(@Param("programId") Long programId);

	List<AssignmentSubmit> findByAssignment_Aclass_CsId(Long csId);

	List<AssignmentSubmit> findByUser_UserId(String userId);
}
