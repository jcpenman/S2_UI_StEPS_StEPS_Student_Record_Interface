package com.webmethods.caf.studentquery;

public class Received extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String fileCreationDate;
	private String institution;
	private String sessionCode;
	private String status;
	private String effectiveDateWithdrawn;
	private String repeatYearReason;
	private String loaReason;
	private String courseCode;
	private String courseTitle;
	private String confirmedCourseYear;
	private String dateCourseChanged;
	private String dateRecordCreated;
	private String duplicate;
	private String processed;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.fileCreationDate = "";
    	this.institution = "";
    	this.sessionCode = "";
    	this.status = "";
    	this.effectiveDateWithdrawn = "";
    	this.repeatYearReason = "";
    	this.loaReason = "";
    	this.courseCode = "";
    	this.courseTitle = "";
    	this.confirmedCourseYear = "";
    	this.dateCourseChanged = "";
    	this.dateRecordCreated = "";
    	this.duplicate = "";
    	this.processed = "";
    }
	public String getFileCreationDate() {
		return fileCreationDate;
	}
	public void setFileCreationDate(String fileCreationDate) {
		this.fileCreationDate = fileCreationDate;
	}
	public String getInstitution() {
		return institution;
	}
	public void setInstitution(String institution) {
		this.institution = institution;
	}
	public String getSessionCode() {
		return sessionCode;
	}
	public void setSessionCode(String sessionCode) {
		this.sessionCode = sessionCode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getEffectiveDateWithdrawn() {
		return effectiveDateWithdrawn;
	}
	public void setEffectiveDateWithdrawn(String effectiveDateWithdrawn) {
		this.effectiveDateWithdrawn = effectiveDateWithdrawn;
	}
	public String getRepeatYearReason() {
		return repeatYearReason;
	}
	public void setRepeatYearReason(String repeatYearReason) {
		this.repeatYearReason = repeatYearReason;
	}
	public String getLoaReason() {
		return loaReason;
	}
	public void setLoaReason(String loaReason) {
		this.loaReason = loaReason;
	}
	public String getCourseCode() {
		return courseCode;
	}
	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}
	public String getCourseTitle() {
		return courseTitle;
	}
	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	public String getConfirmedCourseYear() {
		return confirmedCourseYear;
	}
	public void setConfirmedCourseYear(String confirmedCourseYear) {
		this.confirmedCourseYear = confirmedCourseYear;
	}
	public String getDateCourseChanged() {
		return dateCourseChanged;
	}
	public void setDateCourseChanged(String dateCourseChanged) {
		this.dateCourseChanged = dateCourseChanged;
	}
	public String getDateRecordCreated() {
		return dateRecordCreated;
	}
	public void setDateRecordCreated(String dateRecordCreated) {
		this.dateRecordCreated = dateRecordCreated;
	}
	public String getDuplicate() {
		return duplicate;
	}
	public void setDuplicate(String duplicate) {
		this.duplicate = duplicate;
	}
	public String getProcessed() {
		return processed;
	}
	public void setProcessed(String processed) {
		this.processed = processed;
	};
}