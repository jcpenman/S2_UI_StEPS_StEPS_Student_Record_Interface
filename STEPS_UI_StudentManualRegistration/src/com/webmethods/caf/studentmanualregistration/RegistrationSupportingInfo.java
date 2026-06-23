package com.webmethods.caf.studentmanualregistration;

public class RegistrationSupportingInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String sessionCode ;
	private java.lang.String releaseYear;
	private java.lang.String stud_ref_no;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}

	public java.lang.String getReleaseYear()  {
		
		return releaseYear;
	}

	public void setReleaseYear(java.lang.String releaseYear)  {
		this.releaseYear = releaseYear;
	}

	public java.lang.String getStud_ref_no()  {
		
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	};
}