package com.webmethods.caf.studentdetails;

/**
 * The AddressTransaction managed bean holds information of the current transaction on the students addresses while it is in progress
 */
public class AddressTransaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * Field is updated once the address has been validated to show if the address contain valid information.
	 */
	private java.lang.Boolean isNewAddressValid;
	/**
	 * Field is updated once the validation service is invoked so it can be checked if there was an error validating the address
	 */
	private java.lang.Boolean hasValidationErrored;
	/**
	 * Field contains the type of transaction (Update or Insert) that is being performed on the students address.
	 */
	private java.lang.String transactionType;

	/**
	 * This method reverts all variables to an initial state.
	 */
    protected void release() {
    	this.setIsNewAddressValid(true);
    	this.setHasValidationErrored(false);
    }

	public java.lang.Boolean getIsNewAddressValid()  {
		
		return isNewAddressValid;
	}

	public void setIsNewAddressValid(java.lang.Boolean isNewAddressValid)  {
		this.isNewAddressValid = isNewAddressValid;
	};

	public java.lang.Boolean getHasValidationErrored()  {
		
		return hasValidationErrored;
	}

	public void setHasValidationErrored(java.lang.Boolean hasValidationErrored)  {
		this.hasValidationErrored = hasValidationErrored;
	}

	public java.lang.String getTransactionType()  {
		
		return transactionType;
	}

	public void setTransactionType(java.lang.String transactionType)  {
		this.transactionType = transactionType;
	};
}