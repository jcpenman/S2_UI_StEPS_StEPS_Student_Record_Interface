package com.webmethods.caf.studentquery;

public class Message extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String session;
	private String type;
	private String message;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.session = "";
    	this.type = "";
    	this.message = "";
    }
	public String getSession() {
		return session;
	}
	public void setSession(String session) {
		this.session = session;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	};
}