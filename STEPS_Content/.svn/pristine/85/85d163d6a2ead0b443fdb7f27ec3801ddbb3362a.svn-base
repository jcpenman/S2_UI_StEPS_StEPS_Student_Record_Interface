package com.webmethods.caf.coursedetails;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is used to contain the data used as input parameters for adding another Course Year
 * record to a Student
 * @author Paddy
 *
 */
@ManagedBean(name = "CourseChangeDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CourseChangeDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String courseChangeDate;
	private java.lang.String institutionCode;
	private java.lang.String courseCode;
	private java.lang.String courseYear;
	private java.lang.String studyStartDate;
	private java.lang.String refreshPageCourseChange;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setCourseChangeDate("");
    	this.setInstitutionCode("");
    	this.setCourseCode("");
    	this.setCourseYear("");
    	this.setStudyStartDate("");
    	this.setRefreshPageCourseChange("");
    }

	public java.lang.String getCourseChangeDate()  {
		
		return courseChangeDate;
	}

	public void setCourseChangeDate(java.lang.String courseChangeDate)  {
		this.courseChangeDate = courseChangeDate;
	}

	public java.lang.String getInstitutionCode()  {
		
		return institutionCode;
	}

	public void setInstitutionCode(java.lang.String institutionCode)  {
		this.institutionCode = institutionCode;
	}

	public java.lang.String getCourseCode()  {
		
		return courseCode;
	}

	public void setCourseCode(java.lang.String courseCode)  {
		this.courseCode = courseCode;
	}

	public java.lang.String getCourseYear()  {
		
		return courseYear;
	}

	public void setCourseYear(java.lang.String courseYear)  {
		this.courseYear = courseYear;
	}

	public java.lang.String getStudyStartDate()  {
		
		return studyStartDate;
	}

	public void setStudyStartDate(java.lang.String studyStartDate)  {
		this.studyStartDate = studyStartDate;
	}

	public java.lang.String getRefreshPageCourseChange()  {
		
		return refreshPageCourseChange;
	}

	public void setRefreshPageCourseChange(java.lang.String refreshPageCourseChange)  {
		this.refreshPageCourseChange = refreshPageCourseChange;
	};
}