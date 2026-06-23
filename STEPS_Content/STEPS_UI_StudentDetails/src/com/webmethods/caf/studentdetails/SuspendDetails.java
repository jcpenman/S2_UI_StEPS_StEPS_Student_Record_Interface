package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The SuspendDetails managed bean holds suspend information relating to the student.
 */
public class SuspendDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Field holds the Suspend flag for Student level suspending of correspondence / payments in StEPS.
	 */
	private java.lang.Boolean studentSuspend;
	/**
	 * Field holds the Suspend flag for complete level suspending of correspondence / payments in GRASS.
	 */
	private java.lang.Boolean grassSuspend;
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.studentSuspend = false;
    	this.grassSuspend = false;
    }

	public java.lang.Boolean getStudentSuspend()  {
		
		return studentSuspend;
	}

	public void setStudentSuspend(java.lang.Boolean studentSuspend)  {
		this.studentSuspend = studentSuspend;
	}

	public java.lang.Boolean getGrassSuspend()  {
		
		return grassSuspend;
	}

	public void setGrassSuspend(java.lang.Boolean grassSuspend)  {
		this.grassSuspend = grassSuspend;
	};
}