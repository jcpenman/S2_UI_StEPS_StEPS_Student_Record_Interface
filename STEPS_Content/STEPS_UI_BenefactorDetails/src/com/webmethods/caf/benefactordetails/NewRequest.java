package com.webmethods.caf.benefactordetails;

public class NewRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String benefactorNumber;
	private java.lang.Boolean toggleModal;
	private java.lang.Boolean showDuplicateWarning;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenefactorNumber("");
    	this.setToggleModal(false);
    	this.setShowDuplicateWarning(false);
    }

	public java.lang.String getBenefactorNumber()  {
		
		return benefactorNumber;
	}

	public void setBenefactorNumber(java.lang.String benefactorNumber)  {
		this.benefactorNumber = benefactorNumber;
	}

	public java.lang.Boolean getToggleModal()  {
		
		return toggleModal;
	}

	public void setToggleModal(java.lang.Boolean toggleModal)  {
		this.toggleModal = toggleModal;
	}

	public java.lang.Boolean getShowDuplicateWarning()  {
		
		return showDuplicateWarning;
	}

	public void setShowDuplicateWarning(java.lang.Boolean showDuplicateWarning)  {
		this.showDuplicateWarning = showDuplicateWarning;
	};
}