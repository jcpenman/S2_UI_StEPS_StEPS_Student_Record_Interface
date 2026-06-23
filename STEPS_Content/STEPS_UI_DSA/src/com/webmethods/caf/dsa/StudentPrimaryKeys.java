package com.webmethods.caf.dsa;

import java.io.Serializable;

public class StudentPrimaryKeys extends com.webmethods.caf.faces.bean.BaseFacesSessionBean implements Serializable{

	private static final long serialVersionUID = 1L;
	private java.lang.String stud_ref_no;
	private java.lang.String stud_session_id;
	private java.lang.String stud_crse_year_id;
	private java.lang.String session_code;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getStud_ref_no()  {
		
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id)  {
		this.stud_session_id = stud_session_id;
	}

	public java.lang.String getStud_crse_year_id()  {
		
		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id)  {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public java.lang.String getSession_code()  {
		
		return session_code;
	}

	public void setSession_code(java.lang.String session_code)  {
		this.session_code = session_code;
	};
}