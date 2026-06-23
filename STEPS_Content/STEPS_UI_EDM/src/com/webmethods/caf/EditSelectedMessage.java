package com.webmethods.caf;

public class EditSelectedMessage extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String stud_ref_no;
	private java.lang.String stud_msg_id;
	private java.lang.String created_by;
	private java.lang.String message_text;
	private java.lang.String display_from;
	private java.lang.String display_to;
	private java.lang.String message_subject;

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

	public java.lang.String getStud_msg_id()  {
		
		return stud_msg_id;
	}

	public void setStud_msg_id(java.lang.String stud_msg_id)  {
		this.stud_msg_id = stud_msg_id;
	}

	public java.lang.String getCreated_by()  {
		
		return created_by;
	}

	public void setCreated_by(java.lang.String created_by)  {
		this.created_by = created_by;
	}

	public java.lang.String getMessage_text()  {
		
		return message_text;
	}

	public void setMessage_text(java.lang.String message_text)  {
		this.message_text = message_text;
	}

	public java.lang.String getDisplay_from()  {
		
		return display_from;
	}

	public void setDisplay_from(java.lang.String display_from)  {
		this.display_from = display_from;
	}

	public java.lang.String getDisplay_to()  {
		
		return display_to;
	}

	public void setDisplay_to(java.lang.String display_to)  {
		this.display_to = display_to;
	}

	public java.lang.String getMessage_subject()  {
		
		return message_subject;
	}

	public void setMessage_subject(java.lang.String message_subject)  {
		this.message_subject = message_subject;
	};
}