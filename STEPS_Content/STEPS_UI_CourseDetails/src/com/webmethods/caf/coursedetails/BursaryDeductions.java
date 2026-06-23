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
 * This bean is used to contain data relating to a Students Bursary deductions
 * @author Paddy
 *
 */
@ManagedBean(name = "BursaryDeductions")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class BursaryDeductions extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String bursaryDeduction;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setBursaryDeduction("");
    }

	public java.lang.String getBursaryDeduction()  {
		
		return bursaryDeduction;
	}

	public void setBursaryDeduction(java.lang.String bursaryDeduction)  {
		this.bursaryDeduction = bursaryDeduction;
	};
}