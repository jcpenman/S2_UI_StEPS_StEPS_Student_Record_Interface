package com.webmethods.caf.benefactordetails;

public class AddressRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String benOnePostCode;
	private java.lang.String benTwoPostCode;
	private java.lang.String newBenPostCode;
	private java.lang.String benOnePremises;
	private java.lang.String benTwoPremises;
	private java.lang.String newBenPremises;
	private java.lang.String benefactorNumber;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenOnePostCode("");
    	this.setBenOnePremises("");
    	this.setBenTwoPostCode("");
    	this.setBenTwoPremises("");
    	this.setNewBenPostCode("");
    	this.setNewBenPremises("");
    }

	public java.lang.String getBenOnePostCode()  {
		
		return benOnePostCode;
	}

	public void setBenOnePostCode(java.lang.String benOnePostCode)  {
		this.benOnePostCode = benOnePostCode;
	}

	public java.lang.String getBenTwoPostCode()  {
		
		return benTwoPostCode;
	}

	public void setBenTwoPostCode(java.lang.String benTwoPostCode)  {
		this.benTwoPostCode = benTwoPostCode;
	}

	public java.lang.String getNewBenPostCode()  {
		
		return newBenPostCode;
	}

	public void setNewBenPostCode(java.lang.String newBenPostCode)  {
		this.newBenPostCode = newBenPostCode;
	}

	public java.lang.String getBenOnePremises()  {
		
		return benOnePremises;
	}

	public void setBenOnePremises(java.lang.String benOnePremises)  {
		this.benOnePremises = benOnePremises;
	}

	public java.lang.String getBenTwoPremises()  {
		
		return benTwoPremises;
	}

	public void setBenTwoPremises(java.lang.String benTwoPremises)  {
		this.benTwoPremises = benTwoPremises;
	}

	public java.lang.String getNewBenPremises()  {
		
		return newBenPremises;
	}

	public void setNewBenPremises(java.lang.String newBenPremises)  {
		this.newBenPremises = newBenPremises;
	}

	public java.lang.String getBenefactorNumber()  {
		
		return benefactorNumber;
	}

	public void setBenefactorNumber(java.lang.String benefactorNumber)  {
		this.benefactorNumber = benefactorNumber;
	};
}