package com.webmethods.caf.dsa;

public class SelectedAllowanceDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String categoryId;
	private java.lang.String categoryDesc;
	private java.lang.String typeId;
	private java.lang.String typeDesc;
	private java.lang.String maximum;
	private java.lang.String paid;
	private java.lang.String available;
	private java.lang.String allowanceId;

	/**
     * Allows View classes in different package to clear bean values 
     */
	public void publicRelease() {
		release();
	}
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.categoryId = null;
    	this.categoryDesc = null;
    	this.typeId = null;
    	this.typeDesc = null;
    	this.maximum = null;
    	this.paid = null;
    	this.available = null;
    	this.allowanceId = null;    
    }

	public java.lang.String getCategoryId()  {
		
		return categoryId;
	}

	public void setCategoryId(java.lang.String categoryId)  {
		this.categoryId = categoryId;
	}

	public java.lang.String getCategoryDesc()  {
		
		return categoryDesc;
	}

	public void setCategoryDesc(java.lang.String categoryDesc)  {
		this.categoryDesc = categoryDesc;
	}

	public java.lang.String getTypeId()  {
		
		return typeId;
	}

	public void setTypeId(java.lang.String typeId)  {
		this.typeId = typeId;
	}

	public java.lang.String getTypeDesc()  {
		
		return typeDesc;
	}

	public void setTypeDesc(java.lang.String typeDesc)  {
		this.typeDesc = typeDesc;
	}

	public java.lang.String getMaximum()  {
		
		return maximum;
	}

	public void setMaximum(java.lang.String maximum)  {
		this.maximum = maximum;
	}

	public java.lang.String getPaid()  {
		
		return paid;
	}

	public void setPaid(java.lang.String paid)  {
		this.paid = paid;
	}

	public java.lang.String getAvailable()  {
		
		return available;
	}

	public void setAvailable(java.lang.String available)  {
		this.available = available;
	}

	public java.lang.String getAllowanceId()  {
		
		return allowanceId;
	}

	public void setAllowanceId(java.lang.String allowanceId)  {
		this.allowanceId = allowanceId;
	};
}