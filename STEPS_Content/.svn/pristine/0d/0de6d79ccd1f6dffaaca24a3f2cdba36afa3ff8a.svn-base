package com.webmethods.caf.coursedetails;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is used to contain the value of flags used by the portlet for various functions.
 * @author Paddy
 *
 */
@ManagedBean(name = "CourseDetailsFlags")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CourseDetailsFlags extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isCalculated;
	private java.lang.Boolean isStudyStartDateEntered;
	private java.lang.Boolean isStudyStartDateNotified;
	private java.lang.Boolean isWithdrawalDateEntered;
	private java.lang.Boolean isWithdrawalDateNotified;
	private java.lang.Boolean renderLearnerJourney;
	private java.lang.Boolean renderNMSBLeaveOfAbsenceFields;
	private java.lang.Boolean isNMSBLeaveOfAbsenceDateEntered;
	private java.lang.Boolean isNMSBLeaveOfAbsenceCheckboxSelected;


	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setIsCalculated(false);
		this.setIsStudyStartDateEntered(false);
		this.setIsStudyStartDateNotified(true);
		this.setIsWithdrawalDateEntered(false);
		this.setIsWithdrawalDateNotified(true);
		this.setRenderLearnerJourney(false);
		this.setRenderNMSBLeaveOfAbsenceFields(false);
		this.setIsNMSBLeaveOfAbsenceDateEntered(false);
    }

	public java.lang.Boolean getIsCalculated()  {
		
		return isCalculated;
	}

	public void setIsCalculated(java.lang.Boolean isCalculated)  {
		this.isCalculated = isCalculated;
	}

	public java.lang.Boolean getIsStudyStartDateEntered()  {
		
		return isStudyStartDateEntered;
	}

	public void setIsStudyStartDateEntered(java.lang.Boolean isStudyDateEntered)  {
		this.isStudyStartDateEntered = isStudyDateEntered;
	}

	public java.lang.Boolean getIsStudyStartDateNotified()  {
		
		return isStudyStartDateNotified;
	}

	public void setIsStudyStartDateNotified(java.lang.Boolean isStudyStartDateNotified)  {
		this.isStudyStartDateNotified = isStudyStartDateNotified;
	}

	public java.lang.Boolean getIsWithdrawalDateEntered()  {
		
		return isWithdrawalDateEntered;
	}

	public void setIsWithdrawalDateEntered(java.lang.Boolean isWithdrawalDateEntered)  {
		this.isWithdrawalDateEntered = isWithdrawalDateEntered;
	}

	public java.lang.Boolean getIsWithdrawalDateNotified()  {
		
		return isWithdrawalDateNotified;
	}

	public void setIsWithdrawalDateNotified(java.lang.Boolean isWithdrawalDateNotified)  {
		this.isWithdrawalDateNotified = isWithdrawalDateNotified;
	}

	public java.lang.Boolean getRenderLearnerJourney()  {
		
		return renderLearnerJourney;
	}

	public void setRenderLearnerJourney(java.lang.Boolean renderLearnerJourney)  {
		this.renderLearnerJourney = renderLearnerJourney;
	}

	public java.lang.Boolean getRenderNMSBLeaveOfAbsenceFields() {
		return renderNMSBLeaveOfAbsenceFields;
	}

	public void setRenderNMSBLeaveOfAbsenceFields(java.lang.Boolean renderNMSBLeaveOfAbsenceFields) {
		this.renderNMSBLeaveOfAbsenceFields = renderNMSBLeaveOfAbsenceFields;
	}

	public java.lang.Boolean getIsNMSBLeaveOfAbsenceDateEntered() {
		return isNMSBLeaveOfAbsenceDateEntered;
	}

	public void setIsNMSBLeaveOfAbsenceDateEntered(java.lang.Boolean isNMSBLeaveOfAbsenceDateEntered) {
		this.isNMSBLeaveOfAbsenceDateEntered = isNMSBLeaveOfAbsenceDateEntered;
	}

	public java.lang.Boolean getIsNMSBLeaveOfAbsenceCheckboxSelected() {
		return isNMSBLeaveOfAbsenceCheckboxSelected;
	}

	public void setIsNMSBLeaveOfAbsenceCheckboxSelected(java.lang.Boolean isNMSBLeaveOfAbsenceCheckboxSelected) {
		this.isNMSBLeaveOfAbsenceCheckboxSelected = isNMSBLeaveOfAbsenceCheckboxSelected;
	}

}