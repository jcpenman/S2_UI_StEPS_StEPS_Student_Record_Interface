package com.webmethods.caf.portletnavigation;

public class StudentData extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String debtOnlyMessage;
	private java.lang.String name;
	private java.lang.String scheme;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setName("");
    	this.setScheme("");
    	this.setDebtOnlyMessage("");
    }

	public java.lang.String getName()  {
		
		return name;
	}

	public void setName(java.lang.String name)  {
		this.name = name;
	}

	public java.lang.String getScheme()  {
		
		return scheme;
	}

	public void setScheme(java.lang.String scheme)  {
		this.scheme = scheme;
	}
	
	public java.lang.String getDebtOnlyMessage() {
		return debtOnlyMessage;
	}

	public void setDebtOnlyMessage(java.lang.String debtOnlyMessage) {
		this.debtOnlyMessage = debtOnlyMessage;
	};
}