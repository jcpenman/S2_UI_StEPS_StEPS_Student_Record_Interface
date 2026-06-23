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
 * This bean contains data relating to a Students Type
 * @author Paddy
 *
 */
@ManagedBean(name = "StudentType")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class StudentType extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String commenceSession;
	private java.lang.String studentType;
	private java.lang.Boolean completedLearnerJourney;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setCommenceSession("");
    	this.setStudentType("");
    	this.setCompletedLearnerJourney(false);
    }

	public java.lang.String getCommenceSession()  {
		
		return commenceSession;
	}

	public void setCommenceSession(java.lang.String commenceSession)  {
		this.commenceSession = commenceSession;
	}

	public java.lang.String getStudentType()  {
		
		return studentType;
	}

	public void setStudentType(java.lang.String studentType)  {
		this.studentType = studentType;
	}

	public java.lang.Boolean getCompletedLearnerJourney()  {
		
		return completedLearnerJourney;
	}

	public void setCompletedLearnerJourney(java.lang.Boolean completedLearnerJourney)  {
		this.completedLearnerJourney = completedLearnerJourney;
	};
}