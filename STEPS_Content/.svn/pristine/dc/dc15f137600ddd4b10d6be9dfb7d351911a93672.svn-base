/**
 * 
 */
package com.webmethods.caf.coursedetails;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is used to contain data relating to a Courses term
 * @author Paddy
 *
 */
@ManagedBean(name = "Term")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Term extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String termNo;
	private String startDate;
	private String endDate;
	private String days;
	
	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setTermNo("");
    	this.setStartDate("");
    	this.setEndDate("");
    	this.setDays("");
    }
	/**
	 * @return the termNo
	 */
	public String getTermNo() {
		return termNo;
	}
	/**
	 * @param termNo the termNo to set
	 */
	public void setTermNo(String termNo) {
		this.termNo = termNo;
	}
	/**
	 * @return the startDate
	 */
	public String getStartDate() {
		return startDate;
	}
	/**
	 * @param startDate the startDate to set
	 */
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	/**
	 * @return the endDate
	 */
	public String getEndDate() {
		return endDate;
	}
	/**
	 * @param endDate the endDate to set
	 */
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	/**
	 * @return the days
	 */
	public String getDays() {
		return days;
	}
	/**
	 * @param days the days to set
	 */
	public void setDays(String days) {
		this.days = days;
	};
}