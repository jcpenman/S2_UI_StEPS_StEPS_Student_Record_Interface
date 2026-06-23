/**
 * 
 */
package com.webmethods.caf.benefactor;

/**
 * @author SAAS02
 *
 */

import javax.portlet.PortletPreferences;

public class Benefactor  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Grass_ui_benefactor grass_ui_benefactor = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_session_id"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Benefactor() {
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

	public com.webmethods.caf.Grass_ui_benefactor getGrass_ui_benefactor()  {
		if (grass_ui_benefactor == null) {
		    grass_ui_benefactor = (com.webmethods.caf.Grass_ui_benefactor)resolveExpression("#{Grass_ui_benefactor}");
		}
		return grass_ui_benefactor;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_session_id() throws Exception {
		return (String) getPreferenceValue("stud_session_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_session_id(String stud_session_id) throws Exception {
		setPreferenceValue("stud_session_id", stud_session_id);
	}
}