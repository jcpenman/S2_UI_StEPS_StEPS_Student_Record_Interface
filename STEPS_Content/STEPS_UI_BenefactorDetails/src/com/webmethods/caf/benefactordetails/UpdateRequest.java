package com.webmethods.caf.benefactordetails;

public class UpdateRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String benefactorNumber;
	private java.lang.String benefactorRelationship;
	private java.lang.String benefactorOneRelationshipMessage;
	private java.lang.String benefactorTwoRelationshipMessage;
	private java.lang.Boolean benefactorOneRelationshipRenderMessage;
	private java.lang.Boolean benefactorTwoRelationshipRenderMessage;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenefactorNumber("");
    	this.setBenefactorOneRelationshipMessage(benefactorOneRelationshipMessage);
    	this.setBenefactorOneRelationshipRenderMessage(false);
    	this.setBenefactorRelationship("");
    	this.setBenefactorTwoRelationshipMessage("");
    	this.setBenefactorTwoRelationshipRenderMessage(false);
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
	}

	public java.lang.String getBenefactorOneRelationshipMessage()  {
		
		return benefactorOneRelationshipMessage;
	}

	public void setBenefactorOneRelationshipMessage(java.lang.String benefactorOneRelationshipMessage)  {
		this.benefactorOneRelationshipMessage = benefactorOneRelationshipMessage;
	}

	public java.lang.String getBenefactorTwoRelationshipMessage()  {
		
		return benefactorTwoRelationshipMessage;
	}

	public void setBenefactorTwoRelationshipMessage(java.lang.String benefactorTwoRelationshipMessage)  {
		this.benefactorTwoRelationshipMessage = benefactorTwoRelationshipMessage;
	}

	public java.lang.Boolean getBenefactorOneRelationshipRenderMessage()  {
		
		return benefactorOneRelationshipRenderMessage;
	}

	public void setBenefactorOneRelationshipRenderMessage(java.lang.Boolean benefactorOneRelationshipRenderMessage)  {
		this.benefactorOneRelationshipRenderMessage = benefactorOneRelationshipRenderMessage;
	}

	public java.lang.Boolean getBenefactorTwoRelationshipRenderMessage()  {
		
		return benefactorTwoRelationshipRenderMessage;
	}

	public void setBenefactorTwoRelationshipRenderMessage(java.lang.Boolean benefactorTwoRelationshipRenderMessage)  {
		this.benefactorTwoRelationshipRenderMessage = benefactorTwoRelationshipRenderMessage;
	};
}