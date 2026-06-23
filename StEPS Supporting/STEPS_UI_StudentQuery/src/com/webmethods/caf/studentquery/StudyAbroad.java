package com.webmethods.caf.studentquery;

public class StudyAbroad extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private Boolean isStudyingAbroad;
	private Boolean isErasmus;
	private Boolean isNonErasmus;
	private String country;
	private String startDate;
	private String endDate;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.isStudyingAbroad = false;
    	this.isErasmus = false;
    	this.isNonErasmus = false;
    	this.country = "";
    	this.startDate = "";
    	this.endDate = "";
    }
	public Boolean getIsStudyingAbroad() {
		return isStudyingAbroad;
	}
	public void setIsStudyingAbroad(Boolean isStudyingAbroad) {
		this.isStudyingAbroad = isStudyingAbroad;
	}
	public Boolean getIsErasmus() {
		return isErasmus;
	}
	public void setIsErasmus(Boolean isErasmus) {
		this.isErasmus = isErasmus;
	}
	public Boolean getIsNonErasmus() {
		return isNonErasmus;
	}
	public void setIsNonErasmus(Boolean isNonErasmus) {
		this.isNonErasmus = isNonErasmus;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	};
}