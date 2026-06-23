package com.webmethods.caf.caseworkernotes;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This managed bean is used to track the transaction details(either ADD, EDIT or DELETE) over multiple browser requests. It also contains attributes to render the appropriate JS custom script block at the end of a transaction.
 */
@ManagedBean(name = "Transaction")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Transaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * This field contains the type of transaction being performed on the case notes. It may either be ADD, EDIT or DELETE.
	 */
	private java.lang.String type;
	/**
	 * This flag is used to determine if the current transaction is completed.
	 */
	private java.lang.Boolean isTransactionComplete;
	/**
	 * This flag is used to determine if the note being added/amended passed validation.
	 */
	private java.lang.Boolean isValidNote;
	/**
	 * This flag is used to determine if the future review being added/amended passed validation.
	 */
	private java.lang.Boolean isValidFutureReview;	
	/**
	 * This list contains all the validation messages that may be created in performing a transaction on the notes.
	 */
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};

	/**
	 * This method sets all the managed beans data items to default values.
	 */
    protected void release() {
    	this.setType("");
    	this.setIsTransactionComplete(false);
    	this.setIsValidNote(true);
    	this.setIsValidFutureReview(true);
    	this.getValidationMessages().clear();
    }

	public java.lang.String getType()  {
		
		return type;
	}

	public void setType(java.lang.String type)  {
		this.type = type;
	}

	public java.lang.Boolean getIsTransactionComplete()  {
		
		return isTransactionComplete;
	}

	public void setIsTransactionComplete(java.lang.Boolean isTransactionComplete)  {
		this.isTransactionComplete = isTransactionComplete;
	}

	public java.lang.Boolean getIsValidNote()  {
		
		return isValidNote;
	}

	public void setIsValidNote(java.lang.Boolean isValidNote)  {
		this.isValidNote = isValidNote;
	}

	public java.lang.Boolean getIsValidFutureReview() {
		return isValidFutureReview;
	}

	public void setIsValidFutureReview(java.lang.Boolean isValidFutureReview) {
		this.isValidFutureReview = isValidFutureReview;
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