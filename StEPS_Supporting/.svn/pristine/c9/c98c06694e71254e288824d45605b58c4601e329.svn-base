package com.webmethods.caf.portletnavigation;

import java.util.ArrayList;

import org.apache.commons.lang.StringUtils;

public class ContentTabs extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ArrayList<String[]> contentPortlets = null;
	private java.util.ArrayList<String[]> relevantPortlets = null;
	private java.lang.String chosenContentPortlet;
	private java.lang.String chosenDatabase;
	private java.lang.String scheme;
	private java.lang.String refreshDisplayPortletScript;
	private static final int MWS_ALIAS = 0;
	private static final int DISPLAY_NAME = 1;
	private static final int RELEVANT_DATABASE = 2;
	private static final String[][] CONTENTPORTLETS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RELEVANTPORTLETS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REFRESHRELEVANTPORTLETS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String sessionCode;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setChosenContentPortlet("");
    	this.setChosenDatabase("");
    	this.setScheme("");
    	this.setSessionCode("0000");
    }

	public java.lang.String getChosenContentPortlet()  {
		
		return chosenContentPortlet;
	}

	public void setChosenContentPortlet(java.lang.String chosenContentPortlet)  {
		this.chosenContentPortlet = chosenContentPortlet;
	}

	public java.lang.String getChosenDatabase()  {
		
		return chosenDatabase;
	}

	public void setChosenDatabase(java.lang.String chosenDatabase)  {
		this.chosenDatabase = chosenDatabase;
	}

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}

	public java.lang.String getScheme()  {
		
		return scheme;
	}

	public void setScheme(java.lang.String scheme)  {
		this.scheme = scheme;
	}

	public java.lang.String getRefreshDisplayPortletScript()  {
		
		return refreshDisplayPortletScript;
	}

	public void setRefreshDisplayPortletScript(java.lang.String refreshDisplayPortletScript)  {
		this.refreshDisplayPortletScript = refreshDisplayPortletScript;
	}

	public java.util.ArrayList<java.lang.String[]> getContentPortlets()  {
		
	    resolveDataBinding(CONTENTPORTLETS_PROPERTY_BINDINGS, contentPortlets, "contentPortlets", false, false);
		return contentPortlets;
	}

	public void setContentPortlets(java.util.ArrayList<String[]> contentPortlets)  {
		this.contentPortlets = contentPortlets;
	}

	public java.util.ArrayList<String[]> getRelevantPortlets()  {
		/*
		 * This ArrayList represents a filtered result of portlets relevant to
		 * the specific database for the student
		 */
		relevantPortlets = null;
		relevantPortlets = new java.util.ArrayList<String[]>();
		
		/*
		 * Defect 510 - update check for session to avoid NumberFormatException: For input string: ""
		 */
		//Integer session = Integer.parseInt(this.sessionCode);
		Integer session = StringUtils.isNotBlank(this.sessionCode) ? Integer.parseInt(this.sessionCode) : 0;
		if (session != 0) {
			for (int i = 0; i < this.getContentPortlets().size(); i++) {
				if (this.getContentPortlets().get(i)[RELEVANT_DATABASE].equals(this.getChosenDatabase())) {
					String mws_alias = this.getContentPortlets().get(i)[MWS_ALIAS];
					String display_name = this.getContentPortlets().get(i)[DISPLAY_NAME];
					if(display_name.equalsIgnoreCase("Student Payments"))
					{
						display_name="Student Payments & Receipts";
					}
					String[] relevantPortlet = new String[] { mws_alias, display_name };
		
					// This if statement will amend the list of available content portlets
					// if the database record it is querying is a StEPS record
					if (this.getChosenDatabase().equalsIgnoreCase("S")) {
						// This if statement will remove NMSB Placement Expenses depending on the students scheme type 
						if (this.getScheme().equalsIgnoreCase("U") && display_name.equalsIgnoreCase("NMSB Placement Expenses")) {
							// do nothing
						} else if (this.getScheme().equalsIgnoreCase("") && display_name.equalsIgnoreCase("NMSB Placement Expenses")) {
							// do nothing
						} else if (session < 2013 && (display_name.equalsIgnoreCase("Benefactor Income") || display_name.equalsIgnoreCase("Student Income") || display_name.equalsIgnoreCase("Family Students"))) {
							// do nothing
						} else if (session > 2012 && (display_name.equalsIgnoreCase("Income") || display_name.equalsIgnoreCase("Joint Application"))) {
							// do nothing
						} else {
							relevantPortlets.add(relevantPortlet);
						}
					} else {
						relevantPortlets.add(relevantPortlet);
					}
				}				
			}
		}
	
	   resolveDataBinding(RELEVANTPORTLETS_PROPERTY_BINDINGS, relevantPortlets, "relevantPortlets", false, false);
	   return relevantPortlets;
	}

	public void setRelevantPortlets(java.util.ArrayList<String[]> relevantPortlets)  {
		this.relevantPortlets = relevantPortlets;
	}

	public String refreshRelevantPortlets() {
		this.getRelevantPortlets();
	    
		return null;
	};
}