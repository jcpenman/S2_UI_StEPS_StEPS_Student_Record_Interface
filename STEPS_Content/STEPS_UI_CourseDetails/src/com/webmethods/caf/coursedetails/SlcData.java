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
 * This bean is used to contain the data relating to the Students Attendance  
 * @author Paddy
 *
 */
@ManagedBean(name = "SlcData")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SlcData extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean attendanceConfirmationRequested;
	private java.lang.Boolean attendanceConfirmationReceived;
	private java.lang.String attendanceDate;
	private java.lang.Boolean nonAttendanceActioned;
	private java.lang.String nonAttendanceDate;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setAttendanceConfirmationRequested(false);
    	this.setAttendanceConfirmationReceived(false);
    	this.setAttendanceDate("");
    	this.setNonAttendanceActioned(false);
    	this.setNonAttendanceDate("");
    }

	public java.lang.Boolean getAttendanceConfirmationRequested()  {
		
		return attendanceConfirmationRequested;
	}

	public void setAttendanceConfirmationRequested(java.lang.Boolean attendanceConfirmationRequested)  {
		this.attendanceConfirmationRequested = attendanceConfirmationRequested;
	}

	public java.lang.Boolean getAttendanceConfirmationReceived()  {
		
		return attendanceConfirmationReceived;
	}

	public void setAttendanceConfirmationReceived(java.lang.Boolean attendanceConfirmationReceived)  {
		this.attendanceConfirmationReceived = attendanceConfirmationReceived;
	}

	public java.lang.String getAttendanceDate()  {
		
		return attendanceDate;
	}

	public void setAttendanceDate(java.lang.String attendanceDate)  {
		this.attendanceDate = attendanceDate;
	}

	public java.lang.Boolean getNonAttendanceActioned()  {
		
		return nonAttendanceActioned;
	}

	public void setNonAttendanceActioned(java.lang.Boolean nonAttendanceActioned)  {
		this.nonAttendanceActioned = nonAttendanceActioned;
	}

	public java.lang.String getNonAttendanceDate()  {
		
		return nonAttendanceDate;
	}

	public void setNonAttendanceDate(java.lang.String nonAttendanceDate)  {
		this.nonAttendanceDate = nonAttendanceDate;
	};
}