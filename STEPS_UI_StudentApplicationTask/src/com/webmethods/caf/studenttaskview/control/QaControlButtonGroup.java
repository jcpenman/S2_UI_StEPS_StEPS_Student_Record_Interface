package com.webmethods.caf.studenttaskview.control;

/**
 * This bean holds the information for the QA Control buttons
 * @author Paddy
 *
 */
public class QaControlButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties pass = null;
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties fail_ReturnToUser = null;
	private static final String[][] FAIL_RETURNTOUSER_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ButtonVisualProperties fail_Progress = null;
	private static final String[][] FAIL_PROGRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #AA93A2";

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getFail_Progress().release();
    	this.getFail_ReturnToUser().release();
    	this.getPass().release();
    }

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getPass()  {
		if (pass == null) {
			pass = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(PASS_PROPERTY_BINDINGS, pass, "pass", false, false);
		return pass;
	}

	public void setPass(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties pass)  {
		this.pass = pass;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getFail_ReturnToUser()  {
		if (fail_ReturnToUser == null) {
			fail_ReturnToUser = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(FAIL_RETURNTOUSER_PROPERTY_BINDINGS, fail_ReturnToUser, "fail_ReturnToUser", false, false);
		return fail_ReturnToUser;
	}

	public void setFail_ReturnToUser(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties fail_ReturnToUser)  {
		this.fail_ReturnToUser = fail_ReturnToUser;
	}

	public com.webmethods.caf.studenttaskview.control.ButtonVisualProperties getFail_Progress()  {
		if (fail_Progress == null) {
			fail_Progress = new com.webmethods.caf.studenttaskview.control.ButtonVisualProperties();
		}
	
	    resolveDataBinding(FAIL_PROGRESS_PROPERTY_BINDINGS, fail_Progress, "fail_Progress", false, false);
		return fail_Progress;
	}

	public void setFail_Progress(com.webmethods.caf.studenttaskview.control.ButtonVisualProperties fail_Progress)  {
		this.fail_Progress = fail_Progress;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}