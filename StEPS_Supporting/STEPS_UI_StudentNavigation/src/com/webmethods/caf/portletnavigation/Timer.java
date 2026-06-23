package com.webmethods.caf.portletnavigation;

public class Timer extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String lastRequestTime;
	private java.lang.String inactivityTime;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setInactivityTime("");
    	this.setLastRequestTime("");
    }

	public java.lang.String getLastRequestTime()  {
		
		return lastRequestTime;
	}

	public void setLastRequestTime(java.lang.String lastRequestTime)  {
		this.lastRequestTime = lastRequestTime;
	}

	public java.lang.String getInactivityTime()  {
		
		return inactivityTime;
	}

	public void setInactivityTime(java.lang.String inactivityTime)  {
		this.inactivityTime = inactivityTime;
	};
}