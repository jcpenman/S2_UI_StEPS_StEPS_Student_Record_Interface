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
 * This bean is used to contain the associated primary keys derived from a Students
 * STUD_CRSE_YEAR_ID
 * @author Paddy
 *
 */
@ManagedBean(name = "CourseDetailsPrimaryKeys")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CourseDetailsPrimaryKeys extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String stud_ref_no;
	private java.lang.String stud_session_id;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setStud_ref_no("");
    	this.setStud_session_id("");
    }

	public java.lang.String getStud_ref_no()  {
		
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id)  {
		this.stud_session_id = stud_session_id;
	};
}