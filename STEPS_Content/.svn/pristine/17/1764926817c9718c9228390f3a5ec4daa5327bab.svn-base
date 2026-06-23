package com.webmethods.caf.studentdetails;

import com.webmethods.caf.faces.bean.*;

/**
 * The StduentAddresses managed bean holds all address information relating to the student.
 */
public class StudentAddresses extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * homeAddress holds of the the Home Addresses associated with the student
	 */
	private java.util.ArrayList<HomeAddress> homeAddresses = null;
	/**
	 * Field holds the property bindings for the HomeAddress managed bean
	 */
	private static final String[][] HOMEADDRESSES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * homeAddress holds of the the Term Addresses associated with the student
	 */
	private java.util.ArrayList<TermAddress> termAddresses = null;
	/**
	 * Field holds the property bindings for the TermAddress managed bean
	 */
	private static final String[][] TERMADDRESSES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Field contains a list of all the Home Address start dates associated with the student. These are used when updating an address and are refreshed when addresses are retrieved from the data base. They constitute the original start date of the Home address before any change.
	 */
	private java.util.ArrayList<java.lang.String> homeAddressStartDates = null;
	/**
	 * Field holds the property bindings for the HomeAddressStartDates list
	 */
	private static final String[][] HOMEADDRESSSTARTDATES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Field contains a list of all the Term Address start dates associated with the student. These are used when updating an address and are refreshed when addresses are retrieved from the data base. They constitute the original start date of the Term address before any change.
	 */
	private java.util.ArrayList<java.lang.String> termAddressStartDates = null;
	/**
	 * Field holds the property bindings for the TermAddressStartDates list
	 */
	private static final String[][] TERMADDRESSSTARTDATES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * This method reverts all variables to an initial state. It also invokes the release() method on any child managed beans.
	 */
    protected void release() {
    	this.homeAddresses = null;
    	this.termAddresses = null;
    	this.homeAddressStartDates = null;
    	this.termAddressStartDates = null;
    }

	public java.util.ArrayList<HomeAddress> getHomeAddresses()  {
		if (homeAddresses == null) {
			homeAddresses = new java.util.ArrayList<com.webmethods.caf.studentdetails.HomeAddress>();
		}
	
	    resolveDataBinding(HOMEADDRESSES_PROPERTY_BINDINGS, homeAddresses, "homeAddresses", false, false);
		return homeAddresses;
	}

	public void setHomeAddresses(java.util.ArrayList<HomeAddress> homeAddresses)  {
		this.homeAddresses = homeAddresses;
	}

	public java.util.ArrayList<TermAddress> getTermAddresses()  {
		if (termAddresses == null) {
			termAddresses = new java.util.ArrayList<com.webmethods.caf.studentdetails.TermAddress>();
		}
	
	    resolveDataBinding(TERMADDRESSES_PROPERTY_BINDINGS, termAddresses, "termAddresses", false, false);
		return termAddresses;
	}

	public void setTermAddresses(java.util.ArrayList<TermAddress> termAddresses)  {
		this.termAddresses = termAddresses;
	}

	public java.util.ArrayList<java.lang.String> getHomeAddressStartDates()  {
		if (homeAddressStartDates == null) {
			homeAddressStartDates = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(HOMEADDRESSSTARTDATES_PROPERTY_BINDINGS, homeAddressStartDates, "homeAddressStartDates", false, false);
		return homeAddressStartDates;
	}

	public void setHomeAddressStartDates(java.util.ArrayList<java.lang.String> homeAddressStartDates)  {
		this.homeAddressStartDates = homeAddressStartDates;
	}

	public java.util.ArrayList<java.lang.String> getTermAddressStartDates()  {
		if (termAddressStartDates == null) {
			termAddressStartDates = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(TERMADDRESSSTARTDATES_PROPERTY_BINDINGS, termAddressStartDates, "termAddressStartDates", false, false);
		return termAddressStartDates;
	}

	public void setTermAddressStartDates(java.util.ArrayList<java.lang.String> termAddressStartDates)  {
		this.termAddressStartDates = termAddressStartDates;
	};
}