package com.webmethods.caf.studentquery;

public class StudentAddresses extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<com.webmethods.caf.studentquery.HomeAddress> homeAddresses = null;
	private static final String[][] HOMEADDRESSES_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<com.webmethods.caf.studentquery.TermAddress> termAddresses = null;
	private static final String[][] TERMADDRESSES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getHomeAddresses().clear();
    	this.getTermAddresses().clear();
    }

	public java.util.ArrayList<com.webmethods.caf.studentquery.HomeAddress> getHomeAddresses()  {
		if (homeAddresses == null) {
			homeAddresses = new java.util.ArrayList<com.webmethods.caf.studentquery.HomeAddress>();
		}
	
	    resolveDataBinding(HOMEADDRESSES_PROPERTY_BINDINGS, homeAddresses, "homeAddresses", false, false);
		return homeAddresses;
	}

	public void setHomeAddresses(java.util.ArrayList<com.webmethods.caf.studentquery.HomeAddress> homeAddresses)  {
		this.homeAddresses = homeAddresses;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.TermAddress> getTermAddresses()  {
		if (termAddresses == null) {
			termAddresses = new java.util.ArrayList<com.webmethods.caf.studentquery.TermAddress>();
		}
	
	    resolveDataBinding(TERMADDRESSES_PROPERTY_BINDINGS, termAddresses, "termAddresses", false, false);
		return termAddresses;
	}

	public void setTermAddresses(java.util.ArrayList<com.webmethods.caf.studentquery.TermAddress> termAddresses)  {
		this.termAddresses = termAddresses;
	}

}