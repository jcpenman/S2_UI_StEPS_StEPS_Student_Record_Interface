package com.webmethods.caf.benefactordetails;

public class SynchroniseBenefactors extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean benefactorOne;
	private java.lang.Boolean benefactorTwo;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenefactorOne(true);
    	this.setBenefactorTwo(true);
    }

	public java.lang.Boolean getBenefactorOne()  {
		
		return benefactorOne;
	}

	public void setBenefactorOne(java.lang.Boolean benefactorOne)  {
		this.benefactorOne = benefactorOne;
	}

	public java.lang.Boolean getBenefactorTwo()  {
		
		return benefactorTwo;
	}

	public void setBenefactorTwo(java.lang.Boolean benefactorTwo)  {
		this.benefactorTwo = benefactorTwo;
	};
}