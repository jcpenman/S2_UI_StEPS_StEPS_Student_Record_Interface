package com.webmethods.caf.studenttaskview.control;

/**
 * This bean holds the information for the generic control buttons
 * @author Paddy
 *
 */
public class GenericControlButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties updateWorkItemCategory = null;
	private static final String[][] UPDATEWORKITEMCATEGORY_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties saveForLater = null;
	private static final String[][] SAVEFORLATER_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties relocateToWorkQueue = null;
	private static final String[][] RELOCATETOWORKQUEUE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties returnToWorkflow = null;
	private static final String[][] RETURNTOWORKFLOW_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties pend = null;
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties complete = null;
	private static final String[][] COMPLETE_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #B8B9A2";

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getComplete().release();
    	this.getPend().release();
    	this.getRelocateToWorkQueue().release();
    	this.getReturnToWorkflow().release();
    	this.getSaveForLater().release();
    	this.getUpdateWorkItemCategory().release();
    }

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getUpdateWorkItemCategory()  {
		if (updateWorkItemCategory == null) {
			updateWorkItemCategory = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(UPDATEWORKITEMCATEGORY_PROPERTY_BINDINGS, updateWorkItemCategory, "updateWorkItemCategory", false, false);
		return updateWorkItemCategory;
	}

	public void setUpdateWorkItemCategory(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties updateWorkItemCategory)  {
		this.updateWorkItemCategory = updateWorkItemCategory;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getSaveForLater()  {
		if (saveForLater == null) {
			saveForLater = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(SAVEFORLATER_PROPERTY_BINDINGS, saveForLater, "saveForLater", false, false);
		return saveForLater;
	}

	public void setSaveForLater(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties saveForLater)  {
		this.saveForLater = saveForLater;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getRelocateToWorkQueue()  {
		if (relocateToWorkQueue == null) {
			relocateToWorkQueue = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(RELOCATETOWORKQUEUE_PROPERTY_BINDINGS, relocateToWorkQueue, "relocateToWorkQueue", false, false);
		return relocateToWorkQueue;
	}

	public void setRelocateToWorkQueue(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties relocateToWorkQueue)  {
		this.relocateToWorkQueue = relocateToWorkQueue;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getReturnToWorkflow()  {
		if (returnToWorkflow == null) {
			returnToWorkflow = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(RETURNTOWORKFLOW_PROPERTY_BINDINGS, returnToWorkflow, "returnToWorkflow", false, false);
		return returnToWorkflow;
	}

	public void setReturnToWorkflow(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties returnToWorkflow)  {
		this.returnToWorkflow = returnToWorkflow;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getPend()  {
		if (pend == null) {
			pend = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, pend, "pend", false, false);
		return pend;
	}

	public void setPend(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties pend)  {
		this.pend = pend;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getComplete()  {
		if (complete == null) {
			complete = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(COMPLETE_PROPERTY_BINDINGS, complete, "complete", false, false);
		return complete;
	}

	public void setComplete(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties complete)  {
		this.complete = complete;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}