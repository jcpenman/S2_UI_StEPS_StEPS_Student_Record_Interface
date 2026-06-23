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
 * This bean is used to contain data relating to a Students Course suspend status
 * @author Paddy
 *
 */
@ManagedBean(name = "Suspend")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Suspend extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean suspendCourseYear;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setSuspendCourseYear(false);
    }

	public java.lang.Boolean getSuspendCourseYear()  {
		
		return suspendCourseYear;
	}

	public void setSuspendCourseYear(java.lang.Boolean suspendCourseYear)  {
		this.suspendCourseYear = suspendCourseYear;
	};
}