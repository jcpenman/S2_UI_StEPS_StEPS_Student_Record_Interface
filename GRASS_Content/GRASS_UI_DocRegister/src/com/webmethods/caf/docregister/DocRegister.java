/**
 * 
 */
package com.webmethods.caf.docregister;

/**
 * @author SAAS02
 *
 */

import javax.portlet.PortletPreferences;

public class DocRegister  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Grass_ui_docregister grass_ui_docregister = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public DocRegister() {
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

	public com.webmethods.caf.Grass_ui_docregister getGrass_ui_docregister()  {
		if (grass_ui_docregister == null) {
		    grass_ui_docregister = (com.webmethods.caf.Grass_ui_docregister)resolveExpression("#{Grass_ui_docregister}");
		}
		return grass_ui_docregister;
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