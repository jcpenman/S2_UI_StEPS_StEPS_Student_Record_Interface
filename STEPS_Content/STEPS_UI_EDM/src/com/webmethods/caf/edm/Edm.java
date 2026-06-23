/**
 * 
 */
package com.webmethods.caf.edm;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class Edm  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_edm steps_ui_edm = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_crse_year_id", "editMode", "resetEDM"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Edm() {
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

	public com.webmethods.caf.Steps_ui_edm getSteps_ui_edm()  {
		if (steps_ui_edm == null) {
		    steps_ui_edm = (com.webmethods.caf.Steps_ui_edm)resolveExpression("#{Steps_ui_edm}");
		}
		return steps_ui_edm;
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

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getEditMode() throws Exception {
		return (String) getPreferenceValue("editMode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(String editMode) throws Exception {
		setPreferenceValue("editMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getResetEDM() throws Exception {
		return (String) getPreferenceValue("resetEDM", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setResetEDM(String resetEDM) throws Exception {
		setPreferenceValue("resetEDM", resetEDM);
	}
}