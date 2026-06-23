package com.webmethods.caf.studenttaskview.control;

/**
 * This bean holds the information for the Change Task Type buttons
 * @author Paddy
 *
 */
public class ChangeTaskTypeButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToStudentCorres = null;
	private static final String[][] CHANGETOSTUDENTCORRES_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToDSACorres = null;
	private static final String[][] CHANGETODSACORRES_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToNMSBApp = null;
	private static final String[][] CHANGETONMSBAPP_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToStudApp = null;
	private static final String[][] CHANGETOSTUDAPP_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #C4AFAC";

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getChangeToDSACorres().release();
    	this.getChangeToNMSBApp().release();
    	this.getChangeToStudApp().release();
    	this.getChangeToStudentCorres().release();
    }

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getChangeToStudentCorres()  {
		if (changeToStudentCorres == null) {
			changeToStudentCorres = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETOSTUDENTCORRES_PROPERTY_BINDINGS, changeToStudentCorres, "changeToStudentCorres", false, false);
		return changeToStudentCorres;
	}

	public void setChangeToStudentCorres(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToStudentCorres)  {
		this.changeToStudentCorres = changeToStudentCorres;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getChangeToDSACorres()  {
		if (changeToDSACorres == null) {
			changeToDSACorres = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETODSACORRES_PROPERTY_BINDINGS, changeToDSACorres, "changeToDSACorres", false, false);
		return changeToDSACorres;
	}

	public void setChangeToDSACorres(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToDSACorres)  {
		this.changeToDSACorres = changeToDSACorres;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getChangeToNMSBApp()  {
		if (changeToNMSBApp == null) {
			changeToNMSBApp = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETONMSBAPP_PROPERTY_BINDINGS, changeToNMSBApp, "changeToNMSBApp", false, false);
		return changeToNMSBApp;
	}

	public void setChangeToNMSBApp(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToNMSBApp)  {
		this.changeToNMSBApp = changeToNMSBApp;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getChangeToStudApp()  {
		if (changeToStudApp == null) {
			changeToStudApp = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(CHANGETOSTUDAPP_PROPERTY_BINDINGS, changeToStudApp, "changeToStudApp", false, false);
		return changeToStudApp;
	}

	public void setChangeToStudApp(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties changeToStudApp)  {
		this.changeToStudApp = changeToStudApp;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}