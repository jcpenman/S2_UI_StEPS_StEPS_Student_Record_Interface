package com.webmethods.caf.studenttaskview.control;

/**
 * This bean holds the information for the Reassignment buttons
 * @author Paddy
 *
 */
public class ReassignButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties reassignToWorkQueue = null;
	private static final String[][] REASSIGNTOWORKQUEUE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties reassignToUser = null;
	private static final String[][] REASSIGNTOUSER_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties reassignToTeamLeader = null;
	private static final String[][] REASSIGNTOTEAMLEADER_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #8F9DAD";
	
	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getReassignToTeamLeader().release();
    	this.getReassignToUser().release();
    	this.getReassignToWorkQueue().release();
    }

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getReassignToWorkQueue()  {
		if (reassignToWorkQueue == null) {
			reassignToWorkQueue = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(REASSIGNTOWORKQUEUE_PROPERTY_BINDINGS, reassignToWorkQueue, "reassignToWorkQueue", false, false);
		return reassignToWorkQueue;
	}

	public void setReassignToWorkQueue(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties reassignToWorkQueue)  {
		this.reassignToWorkQueue = reassignToWorkQueue;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getReassignToUser()  {
		if (reassignToUser == null) {
			reassignToUser = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(REASSIGNTOUSER_PROPERTY_BINDINGS, reassignToUser, "reassignToUser", false, false);
		return reassignToUser;
	}

	public void setReassignToUser(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties reassignToUser)  {
		this.reassignToUser = reassignToUser;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getReassignToTeamLeader()  {
		if (reassignToTeamLeader == null) {
			reassignToTeamLeader = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(REASSIGNTOTEAMLEADER_PROPERTY_BINDINGS, reassignToTeamLeader, "reassignToTeamLeader", false, false);
		return reassignToTeamLeader;
	}

	public void setReassignToTeamLeader(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties reassignToTeamLeader)  {
		this.reassignToTeamLeader = reassignToTeamLeader;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	}

}