package com.webmethods.caf.benefactordetails;

public class AddDependantRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isValidDependant;
	private java.lang.Boolean toggleModal;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setIsValidDependant(false);
    	this.setToggleModal(false);
    }

	public java.lang.Boolean getIsValidDependant()  {
		
		return isValidDependant;
	}

	public void setIsValidDependant(java.lang.Boolean isValidDependant)  {
		this.isValidDependant = isValidDependant;
	}

	public java.lang.Boolean getToggleModal()  {
		
		return toggleModal;
	}

	public void setToggleModal(java.lang.Boolean toggleModal)  {
		this.toggleModal = toggleModal;
	}
	
	public void setValidDepenedant()  {
		this.setIsValidDependant(true);
		this.setToggleModal(false);
	}
	
	public void setInvalidDepenedant()  {
		this.setIsValidDependant(false);
		this.setToggleModal(true);
	};
}