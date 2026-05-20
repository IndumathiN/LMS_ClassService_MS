package com.numpyninja.classservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.numpyninja.classservice.entity.Assignment;
import com.numpyninja.classservice.entity.Batch;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

	public Optional<Assignment> findByAssignmentName(String assignmentName);

	public List<Assignment> findByBatch(Batch batch);

}
