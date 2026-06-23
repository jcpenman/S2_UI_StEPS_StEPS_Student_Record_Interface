package com.webmethods.caf.studenttaskview.control;

/**
 * This bean holds the information for the Info buttons
 * @author Paddy
 *
 */
public class InfoButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties displayMessages = null;
	private static final String[][] DISPLAYMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties workflowHistory = null;
	private static final String[][] WORKFLOWHISTORY_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #A2BAA0";

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getDisplayMessages().release();
    	this.getWorkflowHistory().release();
    }

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getDisplayMessages()  {
		if (displayMessages == null) {
			displayMessages = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(DISPLAYMESSAGES_PROPERTY_BINDINGS, displayMessages, "displayMessages", false, false);
		return displayMessages;
	}

	public void setDisplayMessages(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties displayMessages)  {
		this.displayMessages = displayMessages;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getWorkflowHistory()  {
		if (workflowHistory == null) {
			workflowHistory = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(WORKFLOWHISTORY_PROPERTY_BINDINGS, workflowHistory, "workflowHistory", false, false);
		return workflowHistory;
	}

	public void setWorkflowHistory(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties workflowHistory)  {
		this.workflowHistory = workflowHistory;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}