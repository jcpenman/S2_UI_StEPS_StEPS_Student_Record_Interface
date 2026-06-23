/**
 * 
 */
package com.webmethods.caf.studentdetails;

/**
 * @author SAAS02
 *
 */

import javax.portlet.PortletPreferences;

public class StudentDetails  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Grass_ui_studentdetails grass_ui_studentdetails = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentDetails() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.Grass_ui_studentdetails getGrass_ui_studentdetails()  {
		if (grass_ui_studentdetails == null) {
		    grass_ui_studentdetails = (com.webmethods.caf.Grass_ui_studentdetails)resolveExpression("#{Grass_ui_studentdetails}");
		}
		return grass_ui_studentdetails;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_ref_no() throws Exception {
		return (String) getPreferenceValue("stud_ref_no", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_ref_no(String stud_ref_no) throws Exception {
		setPreferenceValue("stud_ref_no", stud_ref_no);
	}
}