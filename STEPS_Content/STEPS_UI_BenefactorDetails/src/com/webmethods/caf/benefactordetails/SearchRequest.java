package com.webmethods.caf.benefactordetails;

public class SearchRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String benefactorNumber;
	private java.lang.String benefactorRelationship;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenefactorNumber("");
    	this.setBenefactorRelationship("");
    }

	public java.lang.String getBenefactorNumber()  {
		
		return benefactorNumber;
	}

	public void setBenefactorNumber(java.lang.String benefactorNumber)  {
		this.benefactorNumber = benefactorNumber;
	}

	public java.lang.String getBenefactorRelationship()  {
		
		return benefactorRelationship;
	}

	public void setBenefactorRelationship(java.lang.String benefactorRelationship)  {
		this.benefactorRelationship = benefactorRelationship;
	};
}