package com.webmethods.caf.studentquery;

public class DocumentRegister extends
		com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String session_code;
	private java.lang.String doc_type_id;
	private java.lang.String document_type;
	private java.lang.String received_date;
	private java.lang.String returned_date;

	/**
	 * Override this method to release any resources associated with this
	 * session. Please note, the FacesContext is not valid for this function
	 */
	protected void release() {
		this.session_code = null;
		this.doc_type_id = null;
		this.document_type = null;
		this.received_date = null;
		this.returned_date = null;
	}

	public java.lang.String getSession_code() {
		return session_code;
	}

	public void setSession_code(java.lang.String value) {
		this.session_code = value;
	}

	public java.lang.String getDoc_type_id() {
		return doc_type_id;
	}

	public void setDoc_type_id(java.lang.String value) {
		this.doc_type_id = value;
	}

	public java.lang.String getDocument_type() {
		return document_type;
	}

	public void setDocument_type(java.lang.String value) {
		this.document_type = value;
	}

	public java.lang.String getReceived_date() {
		return received_date;
	}

	public void setReceived_date(java.lang.String value) {
		this.received_date = value;
	}

	public java.lang.String getReturned_date() {
		return returned_date;
	}

	public void setReturned_date(java.lang.String value) {
		this.returned_date = value;
	}
}