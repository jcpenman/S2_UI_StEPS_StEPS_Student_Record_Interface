package com.webmethods.caf.income;

public class NewBenefactorIncomeRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String newBenefactorIncome_Id;
	private java.lang.Boolean toggleModal;
	private java.lang.String benefactorNumber;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setNewBenefactorIncome_Id("");
    	this.setBenefactorNumber("");
    	this.setToggleModal(false);
    }

	public java.lang.String getNewBenefactorIncome_Id()  {
		
		return newBenefactorIncome_Id;
	}

	public void setNewBenefactorIncome_Id(java.lang.String newBenefactorIncome_Id)  {
		this.newBenefactorIncome_Id = newBenefactorIncome_Id;
	}

	public java.lang.Boolean getToggleModal()  {
		
		return toggleModal;
	}

	public void setToggleModal(java.lang.Boolean toggleModal)  {
		this.toggleModal = toggleModal;
	}

	public java.lang.String getBenefactorNumber()  {
		
		return benefactorNumber;
	}

	public void setBenefactorNumber(java.lang.String benefactorNumber)  {
		this.benefactorNumber = benefactorNumber;
	};
}