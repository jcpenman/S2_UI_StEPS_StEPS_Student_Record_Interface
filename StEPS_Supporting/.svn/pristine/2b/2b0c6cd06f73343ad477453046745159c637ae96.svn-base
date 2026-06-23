package com.webmethods.caf.sessionnavigation;

import java.util.StringTokenizer;

public class NavigationData extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String sessionDDValue;
	private java.lang.String chosenDatabase;
	private java.lang.String stud_session_id;
	private java.lang.String stud_crse_year_id;
	private java.lang.Boolean isPortletNavigationRefreshRequired;
	private java.lang.String sessionCode;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setSessionDDValue("");
    	this.setStud_session_id("");
    	this.setStud_crse_year_id("");
    	this.setSessionCode("");
    	this.setIsPortletNavigationRefreshRequired(true);
    	this.tokeniseSessionDDValue();
    }

	public java.lang.String getSessionDDValue()  {
		
		return sessionDDValue;
	}

	public void setSessionDDValue(java.lang.String sessionDDValue)  {
		this.sessionDDValue = sessionDDValue;
	}

	public java.lang.String getChosenDatabase()  {
		
		return chosenDatabase;
	}

	/**
	 * @param chosenDatabase the chosenDatabase to set
	 */
	public void setChosenDatabase(java.lang.String chosenDatabase) {
		this.chosenDatabase = chosenDatabase;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	/**
	 * @param stud_session_id the stud_session_id to set
	 */
	public void setStud_session_id(java.lang.String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public java.lang.String getStud_crse_year_id()  {
		
		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id)  {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}

	public java.lang.Boolean getIsPortletNavigationRefreshRequired()  {
		
		return isPortletNavigationRefreshRequired;
	}

	public void setIsPortletNavigationRefreshRequired(java.lang.Boolean isPortletNavigationRefreshRequired)  {
		this.isPortletNavigationRefreshRequired = isPortletNavigationRefreshRequired;
	}

	public String tokeniseSessionDDValue() {
		if (!this.getSessionDDValue().equalsIgnoreCase("")) {
			try {
				String s = this.getSessionDDValue();
				if (s != null) {
					StringTokenizer st = new StringTokenizer(s, "-");
					this.stud_session_id = st.nextToken();
					this.chosenDatabase = st.nextToken();
					this.sessionCode = st.nextToken();
				}
			} catch (Exception e) {
				log(e);
			}
		} else {
			this.stud_session_id = "";
			this.chosenDatabase = "";
			this.sessionCode = "";
		}
		return OUTCOME_OK;
	};
}