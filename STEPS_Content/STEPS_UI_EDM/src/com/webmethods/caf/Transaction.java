package com.webmethods.caf;

public class Transaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isValidMsg;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.Boolean getIsValidMsg()  {
		
		return isValidMsg;
	}

	public void setIsValidMsg(java.lang.Boolean isValidMsg)  {
		this.isValidMsg = isValidMsg;
	}

	public java.util.ArrayList<java.lang.String> getValidationMessages()  {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	public void setValidationMessages(java.util.ArrayList<java.lang.String> validationMessages)  {
		this.validationMessages = validationMessages;
	};
}