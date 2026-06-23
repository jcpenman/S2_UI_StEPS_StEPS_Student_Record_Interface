/**
 * 
 */
package com.webmethods.caf.casenotes;

/**
 * @author SAAS02
 *
 */

import javax.portlet.PortletPreferences;

public class CaseNotes  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Grass_ui_casenotes grass_ui_casenotes = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no_in"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public CaseNotes() {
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

	public com.webmethods.caf.Grass_ui_casenotes getGrass_ui_casenotes()  {
		if (grass_ui_casenotes == null) {
		    grass_ui_casenotes = (com.webmethods.caf.Grass_ui_casenotes)resolveExpression("#{Grass_ui_casenotes}");
		}
		return grass_ui_casenotes;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_ref_no_in() throws Exception {
		return (String) getPreferenceValue("stud_ref_no_in", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_ref_no_in(String stud_ref_no_in) throws Exception {
		setPreferenceValue("stud_ref_no_in", stud_ref_no_in);
	}
}