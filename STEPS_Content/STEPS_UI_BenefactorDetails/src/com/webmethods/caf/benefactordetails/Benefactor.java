package com.webmethods.caf.benefactordetails;

public class Benefactor extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String benId;
	private java.lang.String title;
	private java.lang.String forename;
	private java.lang.String initials;
	private java.lang.String surname;
	private java.lang.String nino;
	private java.lang.String houseNoName;
	private java.lang.String addrL1;
	private java.lang.String addrL2;
	private java.lang.String addrL3;
	private java.lang.String addrL4;
	private java.lang.String postCode;
	private java.lang.String mailSort;
	private java.lang.String teleNo;
	private java.lang.String relationship;
	private java.lang.Boolean renderBenefactor;
	private java.lang.String consentToShare;
	private java.lang.String emailAddr;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getBenId()  {
		
		return benId;
	}

	public void setBenId(java.lang.String benId)  {
		this.benId = benId;
	}

	public java.lang.String getTitle()  {
		
		return title;
	}

	public void setTitle(java.lang.String title)  {
		this.title = title;
	}

	public java.lang.String getForename()  {
		
		return forename;
	}

	public void setForename(java.lang.String forename)  {
		this.forename = forename;
	}

	public java.lang.String getInitials()  {
		
		return initials;
	}

	public void setInitials(java.lang.String initials)  {
		this.initials = initials;
	}

	public java.lang.String getSurname()  {
		
		return surname;
	}

	public void setSurname(java.lang.String surname)  {
		this.surname = surname;
	}

	public java.lang.String getNino()  {
		
		return nino;
	}

	public void setNino(java.lang.String nino)  {
		this.nino = nino;
	}

	public java.lang.String getHouseNoName()  {
		
		return houseNoName;
	}

	public void setHouseNoName(java.lang.String houseNoName)  {
		this.houseNoName = houseNoName;
	}

	public java.lang.String getAddrL1()  {
		
		return addrL1;
	}

	public void setAddrL1(java.lang.String addrL1)  {
		this.addrL1 = addrL1;
	}

	public java.lang.String getAddrL2()  {
		
		return addrL2;
	}

	public void setAddrL2(java.lang.String addrL2)  {
		this.addrL2 = addrL2;
	}

	public java.lang.String getAddrL3()  {
		
		return addrL3;
	}

	public void setAddrL3(java.lang.String addrL3)  {
		this.addrL3 = addrL3;
	}

	public java.lang.String getAddrL4()  {
		
		return addrL4;
	}

	public void setAddrL4(java.lang.String addrL4)  {
		this.addrL4 = addrL4;
	}

	public java.lang.String getPostCode()  {
		
		return postCode;
	}

	public void setPostCode(java.lang.String postCode)  {
		this.postCode = postCode;
	}

	public java.lang.String getMailSort()  {
		
		return mailSort;
	}

	public void setMailSort(java.lang.String mailSort)  {
		this.mailSort = mailSort;
	}

	public java.lang.String getTeleNo()  {
		
		return teleNo;
	}

	public void setTeleNo(java.lang.String teleNo)  {
		this.teleNo = teleNo;
	}

	public java.lang.String getRelationship()  {
		
		return relationship;
	}

	public void setRelationship(java.lang.String relationship)  {
		this.relationship = relationship;
	}

	public java.lang.Boolean getRenderBenefactor()  {
		
		return renderBenefactor;
	}

	public void setRenderBenefactor(java.lang.Boolean renderBenefactor)  {
		this.renderBenefactor = renderBenefactor;
	}

	public java.lang.String getConsentToShare()  {
		
		return consentToShare;
	}

	public void setConsentToShare(java.lang.String consentToShare)  {
		this.consentToShare = consentToShare;
	}

	public java.lang.String getEmailAddr()  {
		
		return emailAddr;
	}

	public void setEmailAddr(java.lang.String emailAddr)  {
		this.emailAddr = emailAddr;
	};
}