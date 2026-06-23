package com.webmethods.caf.studenttaskview;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 * This bean is responsible for holding information relating to pending a task
 * @author Paddy
 *
 */
public class PendRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String pendStatus;
	private java.lang.String dueDate;

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.setPendStatus("");
    	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	    Calendar cal  = new GregorianCalendar();
	    cal.add(Calendar.DATE, 1);
	    Date tomorrow = cal.getTime();
	    String tomorrowFormatted = sdf.format(tomorrow);
	    this.setDueDate(tomorrowFormatted);
    }

	public java.lang.String getPendStatus()  {
		
		return pendStatus;
	}

	public void setPendStatus(java.lang.String pendStatus)  {
		this.pendStatus = pendStatus;
	}

	public java.lang.String getDueDate()  {
		
		return dueDate;
	}

	public void setDueDate(java.lang.String dueDate)  {
		this.dueDate = dueDate;
	};
}