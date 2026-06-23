package com.webmethods.caf.studentmanualregistration;

public class Course extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String schemeType;
	private java.lang.String sessionCode;
	private java.lang.String instCode;
	private java.lang.String crseCode;
	private java.lang.String crseYearNo;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getSchemeType()  {
		
		return schemeType;
	}

	public void setSchemeType(java.lang.String schemeType)  {
		this.schemeType = schemeType;
	}

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}

	public java.lang.String getInstCode()  {
		
		return instCode;
	}

	public void setInstCode(java.lang.String instCode)  {
		this.instCode = instCode;
	}

	public java.lang.String getCrseCode()  {
		
		return crseCode;
	}

	public void setCrseCode(java.lang.String crseCode)  {
		this.crseCode = crseCode;
	}

	public java.lang.String getCrseYearNo()  {
		
		return crseYearNo;
	}

	public void setCrseYearNo(java.lang.String crseYearNo)  {
		this.crseYearNo = crseYearNo;
	};
}