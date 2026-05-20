package com.numpyninja.classservice.util;

import com.numpyninja.classservice.entity.AssignmentSubmit;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class AssignmentGradedEvent extends ApplicationEvent {
	private final transient AssignmentSubmit assignmentSubmit;

	public AssignmentGradedEvent(AssignmentSubmit assignmentSubmit) {
		super(assignmentSubmit);
		this.assignmentSubmit = assignmentSubmit;
	}
}
