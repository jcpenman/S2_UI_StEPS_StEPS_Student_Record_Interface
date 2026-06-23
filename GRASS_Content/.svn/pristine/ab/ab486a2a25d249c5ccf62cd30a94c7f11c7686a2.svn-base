/**
 * 
 */
package com.webmethods.caf.availablecourses;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class AvailableCourses  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Grass_ui_availablecourses grass_ui_availablecourses = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public AvailableCourses() {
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

	public com.webmethods.caf.Grass_ui_availablecourses getGrass_ui_availablecourses()  {
		if (grass_ui_availablecourses == null) {
		    grass_ui_availablecourses = (com.webmethods.caf.Grass_ui_availablecourses)resolveExpression("#{Grass_ui_availablecourses}");
		}
		return grass_ui_availablecourses;
	}
}