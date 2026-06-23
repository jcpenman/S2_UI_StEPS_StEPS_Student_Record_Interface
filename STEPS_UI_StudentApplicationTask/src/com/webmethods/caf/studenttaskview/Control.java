package com.webmethods.caf.studenttaskview;

/**
 * This bean is responsible for holding information regarding the controlling of the portlets buttons
 * and text associated with any errors displayed in modal dialogs
 * @author Paddy
 *
 */
public class Control extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String errorDialogScript;
	private java.lang.Boolean requestComplete;
	private java.lang.Boolean isProcessorUser;
	private com.webmethods.caf.studenttaskview.control.ButtonGroupController buttonGroupController = null;
	private static final String[][] BUTTONGROUPCONTROLLER_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.setErrorDialogScript("");
    	this.setRequestComplete(false);
    	this.getButtonGroupController().resetButtonGroups();
    }

	public java.lang.String getErrorDialogScript()  {
		
		return errorDialogScript;
	}

	public void setErrorDialogScript(java.lang.String errorDialogScript)  {
		this.errorDialogScript = errorDialogScript;
	}

	public java.lang.Boolean getRequestComplete()  {
		
		return requestComplete;
	}

	public void setRequestComplete(java.lang.Boolean requestComplete)  {
		this.requestComplete = requestComplete;
	}

	public java.lang.Boolean getIsProcessorUser()  {
		
		return isProcessorUser;
	}

	public void setIsProcessorUser(java.lang.Boolean isProcessorUser)  {
		this.isProcessorUser = isProcessorUser;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonGroupController getButtonGroupController()  {
		if (buttonGroupController == null) {
		    buttonGroupController = (com.webmethods.caf.studenttaskview.control.ButtonGroupController)resolveExpression("#{ButtonGroupController}");
		}
	
	    resolveDataBinding(BUTTONGROUPCONTROLLER_PROPERTY_BINDINGS, buttonGroupController, "buttonGroupController", false, false);
		return buttonGroupController;
	}

}