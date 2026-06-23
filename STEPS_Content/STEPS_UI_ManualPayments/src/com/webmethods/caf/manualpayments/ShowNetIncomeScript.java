package com.webmethods.caf.manualpayments;

public class ShowNetIncomeScript extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean showEditAIScript;
	private java.lang.Boolean showAddAIScript;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setShowAddAIScript(false);
    	this.setShowEditAIScript(false);
    }

	public java.lang.Boolean getShowEditAIScript()  {
		
		return showEditAIScript;
	}

	public void setShowEditAIScript(java.lang.Boolean showEditAIScript)  {
		this.showEditAIScript = showEditAIScript;
	}

	public java.lang.Boolean getShowAddAIScript()  {
		
		return showAddAIScript;
	}

	public void setShowAddAIScript(java.lang.Boolean showAddAIScript)  {
		this.showAddAIScript = showAddAIScript;
	};
}