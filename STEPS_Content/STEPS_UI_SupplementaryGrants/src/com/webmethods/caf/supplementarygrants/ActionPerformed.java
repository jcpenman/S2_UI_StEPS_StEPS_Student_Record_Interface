package com.webmethods.caf.supplementarygrants;

public class ActionPerformed extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	public enum Action {
		ADD, EDIT, DELETE
	}
	
	private java.lang.Boolean isAddDependant;
	private java.lang.Boolean isEditDependant;
	private java.lang.Boolean isDeleteDependant;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setIsAddDependant(false);
    	this.setIsDeleteDependant(false);
    	this.setIsEditDependant(false);
    }
    
    public void setAction(Action action) {
    	switch(action) {
    	case ADD :
    		this.release();
    		this.setIsAddDependant(true);
    		break;
    	case EDIT :
    		this.release();
    		this.setIsEditDependant(true);
    		break;
    	case DELETE : 
    		this.release();
    		this.setIsDeleteDependant(true);
    		break;
    	}
    }

	public java.lang.Boolean getIsAddDependant()  {
		
		return isAddDependant;
	}

	public void setIsAddDependant(java.lang.Boolean isAddDependant)  {
		this.isAddDependant = isAddDependant;
	}

	public java.lang.Boolean getIsEditDependant()  {
		
		return isEditDependant;
	}

	public void setIsEditDependant(java.lang.Boolean isEditDependant)  {
		this.isEditDependant = isEditDependant;
	}

	public java.lang.Boolean getIsDeleteDependant()  {
		
		return isDeleteDependant;
	}

	public void setIsDeleteDependant(java.lang.Boolean isDeleteDependant)  {
		this.isDeleteDependant = isDeleteDependant;
	};
}