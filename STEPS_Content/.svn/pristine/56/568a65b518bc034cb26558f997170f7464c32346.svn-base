package com.webmethods.caf.studentdetails;

/**
 * The AddressRequestBean is responsible for holding details about requests for updating or adding addresses to a Students records via the user interface.
 */
public class AddressRequestBean extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * This field is used to store the postcode of an address that a user wishes to add a new address record from. The field is passed to the FirstLineAddressWrapper in the fetchFirstLineAddress action and to the AddressLookupWrapper in the fetchCompleteAddress action.
	 */
	private java.lang.String postCode;
	/**
	 * This field is used to hold the address panel that the user wishes to update between user interface requests. The value should only be 'Home' or 'Term'
	 */
	private java.lang.String addressPanel;
	/**
	 * This field is used to store the premise of an address that is selected in the dropdown by a user when they are adding a new address record. The field is passed to the AddressLookupWrapper in the fetchCompleteAddress action.
	 */
	private java.lang.String premise;
	/**
	 * The newAddressRequest holds the actual address submitted by the user along with extra information, such as the Out UK flag, Location and if the address is applied to the database.
	 */
	private com.webmethods.caf.studentdetails.NewAddressRequest newAddressRequest = null;
	/**
	 * This field is used by the user interface to determine if the 'Details are not saved' banner and to render the script block which refreshes and displays the validation messages modal dialog.
	 */
	private java.lang.Boolean isValid;
	/**
	 * The addressTransaction holds details of the transaction on the students addresses, such as type (update/insert), validation errors and errors invoking the validation service.
	 */
	private com.webmethods.caf.studentdetails.AddressTransaction addressTransaction = null;
	/**
	 * Field holds the property bindings for the NewAddressRequest managed bean
	 */
	private static final String[][] NEWADDRESSREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Field holds the property bindings for the AddressTransaction managed bean
	 */
	private static final String[][] ADDRESSTRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.postCode = "";
    	this.premise = "";
    	this.addressPanel = "";
    	this.isValid = true;
    	this.getNewAddressRequest().release();
    	this.getAddressTransaction().release();
    }

	public java.lang.String getPremise()  {
		
		return premise;
	}

	public void setPremise(java.lang.String premise)  {
		this.premise = premise;
	}

	public java.lang.String getPostCode()  {
		
		return postCode;
	}

	public void setPostCode(java.lang.String postCode)  {
		this.postCode = postCode;
	}

	public java.lang.String getAddressPanel()  {
		
		return addressPanel;
	}

	public void setAddressPanel(java.lang.String addressPanel)  {
		this.addressPanel = addressPanel;
	}

	public NewAddressRequest getNewAddressRequest()  {
		if (newAddressRequest == null) {
		    newAddressRequest = (com.webmethods.caf.studentdetails.NewAddressRequest)resolveExpression("#{NewAddressRequest}");
		}
	
	    resolveDataBinding(NEWADDRESSREQUEST_PROPERTY_BINDINGS, newAddressRequest, "newAddressRequest", false, false);
		return newAddressRequest;
	}

	public java.lang.Boolean getIsValid()  {
		
		return isValid;
	}

	public void setIsValid(java.lang.Boolean isValid)  {
		this.isValid = isValid;
	}

	public AddressTransaction getAddressTransaction()  {
		if (addressTransaction == null) {
		    addressTransaction = (com.webmethods.caf.studentdetails.AddressTransaction)resolveExpression("#{AddressTransaction}");
		}
	
	    resolveDataBinding(ADDRESSTRANSACTION_PROPERTY_BINDINGS, addressTransaction, "addressTransaction", false, false);
		return addressTransaction;
	};
}