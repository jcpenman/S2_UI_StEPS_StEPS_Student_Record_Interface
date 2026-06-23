package com.webmethods.caf.studentmanualregistration;

public class AddressRequestBean extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String postCode;
	private java.lang.String addressPanel;
	private java.lang.String showAddressScript;
	private java.lang.String homePremise;
	private java.lang.String termPremise;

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

	public java.lang.String getShowAddressScript()  {
		
		return showAddressScript;
	}

	public void setShowAddressScript(java.lang.String showAddressScript)  {
		this.showAddressScript = showAddressScript;
	}

	public java.lang.String getHomePremise()  {
		
		return homePremise;
	}

	public void setHomePremise(java.lang.String homePremise)  {
		this.homePremise = homePremise;
	}

	public java.lang.String getTermPremise()  {
		
		return termPremise;
	}

	public void setTermPremise(java.lang.String termPremise)  {
		this.termPremise = termPremise;
	};
}