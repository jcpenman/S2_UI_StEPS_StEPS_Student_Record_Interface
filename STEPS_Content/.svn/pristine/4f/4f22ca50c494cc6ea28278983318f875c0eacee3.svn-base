package com.webmethods.caf.studentdetails;

/**
 * The newAddressRequest managed bean is responsible for holding the new address to be added in the request along with extra information for Home or Term Addresses. It also has a flag to show if the address has been applied to the database.
 */
public class NewAddressRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * This field holds a value for the Outside UK flag if a home address is being added
	 */
	private java.lang.String outUK;
	/**
	 * This field holds a value for the address Location if a term address is being added.
	 */
	private java.lang.String location;
	/**
	 * The newAddress field holds the address to be added to the student.
	 */
	private com.webmethods.caf.studentdetails.Address newAddress = null;
	/**
	 * Property bindings for the newAddressRequest managed bean
	 */
	private static final String[][] NEWADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Field hold a value to state if the address has been applied to the database.
	 */
	private java.lang.Boolean isApplied;

	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.isApplied = false;
    	this.outUK = "";
    	this.location = "";
    	this.getNewAddress().release();
    }

	public java.lang.String getOutUK()  {
		
		return outUK;
	}

	public void setOutUK(java.lang.String outUK)  {
		this.outUK = outUK;
	}

	public java.lang.String getLocation()  {
		
		return location;
	}

	public void setLocation(java.lang.String location)  {
		this.location = location;
	}

	public Address getNewAddress()  {
		if (newAddress == null) {
			newAddress = new com.webmethods.caf.studentdetails.Address();
		}
	
	    resolveDataBinding(NEWADDRESS_PROPERTY_BINDINGS, newAddress, "newAddress", false, false);
		return newAddress;
	}

	public void setNewAddress(Address newAddress)  {
		this.newAddress = newAddress;
	}

	public java.lang.Boolean getIsApplied()  {
		
		return isApplied;
	}

	public void setIsApplied(java.lang.Boolean isApplied)  {
		this.isApplied = isApplied;
	};
}