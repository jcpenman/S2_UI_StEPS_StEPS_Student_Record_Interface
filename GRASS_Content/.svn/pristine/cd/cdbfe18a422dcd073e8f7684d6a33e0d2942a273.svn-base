/**
 * 
 */
package com.webmethods.caf.jointapplication;

/**
 * @author SAAS02
 *
 */

import javax.portlet.PortletPreferences;

public class JointApplication  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Grass_ui_jointapplication grass_ui_jointapplication = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_session_id"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public JointApplication() {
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

	public com.webmethods.caf.Grass_ui_jointapplication getGrass_ui_jointapplication()  {
		if (grass_ui_jointapplication == null) {
		    grass_ui_jointapplication = (com.webmethods.caf.Grass_ui_jointapplication)resolveExpression("#{Grass_ui_jointapplication}");
		}
		return grass_ui_jointapplication;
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