/**
 * 
 */
package com.webmethods.caf.studentincome;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */
@ManagedBean(name = "Validation")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Validation extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isValid;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.Boolean isCESBValid;
	/**
     * This method sets the managed beans fields back to default values and clears the validation messages list 
     */
    protected void release() {
    	this.setIsValid(true);
    	this.setIsCESBValid(true);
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
	}

	public java.lang.Boolean getIsCESBValid()  {
		
		return isCESBValid;
	}

	public void setIsCESBValid(java.lang.Boolean isCESBValid)  {
		this.isCESBValid = isCESBValid;
	};
}