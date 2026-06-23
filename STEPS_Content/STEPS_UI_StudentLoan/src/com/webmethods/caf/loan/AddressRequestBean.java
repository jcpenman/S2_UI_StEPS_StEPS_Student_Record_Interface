package com.webmethods.caf.loan;

public class AddressRequestBean extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String postCode;
	private java.lang.String addressPanel;
	private java.lang.String premiseContactOne;
	private java.lang.String premiseContactTwo;
	private java.lang.String showAddressScript;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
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

	public java.lang.String getPremiseContactOne()  {
		
		return premiseContactOne;
	}

	public void setPremiseContactOne(java.lang.String premiseContactOne)  {
		this.premiseContactOne = premiseContactOne;
	}

	public java.lang.String getPremiseContactTwo()  {
		
		return premiseContactTwo;
	}

	public void setPremiseContactTwo(java.lang.String premiseContactTwo)  {
		this.premiseContactTwo = premiseContactTwo;
	}

	public java.lang.String getShowAddressScript()  {
		
		return showAddressScript;
	}

	public void setShowAddressScript(java.lang.String showAddressScript)  {
		this.showAddressScript = showAddressScript;
	};
}