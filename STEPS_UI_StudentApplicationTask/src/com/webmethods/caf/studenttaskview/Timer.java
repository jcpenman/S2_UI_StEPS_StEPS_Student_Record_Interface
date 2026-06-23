package com.webmethods.caf.studenttaskview;

/**
 * This class holds the information necessary for the refresh timer to function
 * @author Paddy
 *
 */
public class Timer extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String lastRequestTime;
	private java.lang.String inactivityTime;

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    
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