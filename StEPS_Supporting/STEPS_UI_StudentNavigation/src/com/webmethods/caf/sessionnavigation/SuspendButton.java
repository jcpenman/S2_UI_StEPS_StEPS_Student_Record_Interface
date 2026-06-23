package com.webmethods.caf.sessionnavigation;

public class SuspendButton extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private static final java.lang.String RED = "background-color: #FF8080";
	private static final java.lang.String BLUE = "background-color: #0080FF";
	private java.lang.String label;
	private java.lang.String colour;
	private java.lang.Boolean isRendered;
	private static final String[][] SUSPENDED_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] UNSUSPENDED_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setLabel("");
    	this.setColour("");
    	this.setIsRendered(false);
    }

	public java.lang.String getLabel()  {
		
		return label;
	}

	public void setLabel(java.lang.String label)  {
		this.label = label;
	}

	public java.lang.String getColour()  {
		
		return colour;
	}

	public void setColour(java.lang.String colour)  {
		this.colour = colour;
	}

	public java.lang.Boolean getIsRendered()  {
		
		return isRendered;
	}

	public void setIsRendered(java.lang.Boolean isRendered)  {
		this.isRendered = isRendered;
	}

	public String suspended() {
		this.setLabel("Unsuspend");
		this.setColour(RED);
	    
		return OUTCOME_OK;
	}

	public String unsuspended() {
		this.setLabel("Suspend");
		this.setColour(BLUE);
	    
		return OUTCOME_OK;
	}

}