package com.webmethods.caf.benefactordetails;

public class DeleteRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String benefactorNumber;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenefactorNumber("");
    }

	public java.lang.String getBenefactorNumber()  {
		
		return benefactorNumber;
	}

	public void setBenefactorNumber(java.lang.String benefactorNumber)  {
		this.benefactorNumber = benefactorNumber;
	};
}