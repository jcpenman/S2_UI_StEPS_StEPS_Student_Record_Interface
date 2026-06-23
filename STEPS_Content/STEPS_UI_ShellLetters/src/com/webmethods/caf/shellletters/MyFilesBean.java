package com.webmethods.caf.shellletters;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "myFilesBean")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class MyFilesBean extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String fullName;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getFullName()  {
		
		return fullName;
	}

	public void setFullName(java.lang.String fullName)  {
		this.fullName = fullName;
	};
}