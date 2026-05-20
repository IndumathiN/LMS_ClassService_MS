package com.numpyninja.classservice.dto;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClassDto {
	private Long csId;
	private Integer batchId;
	private Integer classNo;
	//@DateTimeFormat(pattern = "dd/MM/yyyy h:mm a")
	//private Date classDate;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date classDate;
	private String classTopic;
	private String classStatus;
	private String classStaffId;
	private String classDescription;
	private String classComments;
	private String classNotes;
	private String classRecordingPath;
	private String batchName;

	//@DateTimeFormat(pattern = "dd/MM/yyyy")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date[] classScheduledDates;
//private String createdby;

//private Timestamp creationTime;
//private Timestamp lastModTime;
}
