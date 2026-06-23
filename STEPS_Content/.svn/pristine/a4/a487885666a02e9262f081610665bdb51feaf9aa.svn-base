/**
 * 
 */
package com.webmethods.caf.benefactorincome;

/**
 * @author Paddy
 *
 */
public class Validation extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isValid;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * This method resets the bean back to default values 
     */
    protected void release() {
    	this.setIsValid(true);
    	this.getValidationMessages().clear();
    }

	public java.lang.Boolean getIsValid()  {
		
		return isValid;
	}

	public void setIsValid(java.lang.Boolean isValid)  {
		this.isValid = isValid;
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