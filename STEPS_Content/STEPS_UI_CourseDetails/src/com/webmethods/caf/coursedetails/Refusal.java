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
 * This bean is used to contain the data relating the a Students Refusal for 
 * course support
 * @author Paddy
 *
 */
@ManagedBean(name = "Refusal")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Refusal extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String refusalStatus;
	private java.lang.String refusalDate;
	private java.lang.String refusalCancelledDate;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setRefusalStatus("");
    	this.setRefusalDate("");
    	this.setRefusalCancelledDate("");
    }

	public java.lang.String getRefusalStatus()  {
		
		return refusalStatus;
	}

	public void setRefusalStatus(java.lang.String refusalStatus)  {
		this.refusalStatus = refusalStatus;
	}

	public java.lang.String getRefusalDate()  {
		
		return refusalDate;
	}

	public void setRefusalDate(java.lang.String refusalDate)  {
		this.refusalDate = refusalDate;
	}

	public java.lang.String getRefusalCancelledDate()  {
		
		return refusalCancelledDate;
	}

	public void setRefusalCancelledDate(java.lang.String refusalCancelledDate)  {
		this.refusalCancelledDate = refusalCancelledDate;
	};
}