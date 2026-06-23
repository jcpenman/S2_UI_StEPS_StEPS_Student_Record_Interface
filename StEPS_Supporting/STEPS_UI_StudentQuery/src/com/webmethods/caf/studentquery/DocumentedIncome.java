package com.webmethods.caf.studentquery;

public class DocumentedIncome extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String amount;
	private java.lang.Boolean isDocumentsRequested;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.amount = "";
    	this.isDocumentsRequested = false;
    }

	public java.lang.String getAmount() {
		return amount;
	}

	public void setAmount(java.lang.String amount) {
		this.amount = amount;
	}

	public java.lang.Boolean getIsDocumentsRequested() {
		return isDocumentsRequested;
	}

	public void setIsDocumentsRequested(java.lang.Boolean isDocumentsRequested) {
		this.isDocumentsRequested = isDocumentsRequested;
	}

}