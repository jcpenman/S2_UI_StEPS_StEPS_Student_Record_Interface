package com.webmethods.caf.studentincome;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "ClientSideError")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ClientSideError extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String title;
	private java.lang.String style;
	private java.lang.String message;

	/**
     * This method resets the managed beans fields back to default values 
     */
    protected void release() {
    	this.setTitle("");
    	this.setStyle("");
    	this.setMessage("");
    }

	public java.lang.String getTitle()  {
		
		return title;
	}

	public void setTitle(java.lang.String title)  {
		this.title = title;
	}

	public java.lang.String getStyle()  {
		
		return style;
	}

	public void setStyle(java.lang.String style)  {
		this.style = style;
	}

	public java.lang.String getMessage()  {
		
		return message;
	}

	public void setMessage(java.lang.String message)  {
		this.message = message;
	};
}