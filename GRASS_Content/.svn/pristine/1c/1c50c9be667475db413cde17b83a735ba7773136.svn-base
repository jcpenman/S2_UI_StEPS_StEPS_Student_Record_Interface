/**
 * 
 */
package com.webmethods.caf.grassinstalments;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class GrassInstalments  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Grass_ui_instalments grass_ui_instalments = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_crse_year_id"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public GrassInstalments() {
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

	public com.webmethods.caf.Grass_ui_instalments getGrass_ui_instalments()  {
		if (grass_ui_instalments == null) {
		    grass_ui_instalments = (com.webmethods.caf.Grass_ui_instalments)resolveExpression("#{Grass_ui_instalments}");
		}
		return grass_ui_instalments;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_crse_year_id() throws Exception {
		return (String) getPreferenceValue("stud_crse_year_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_crse_year_id(String stud_crse_year_id) throws Exception {
		setPreferenceValue("stud_crse_year_id", stud_crse_year_id);
	}
}