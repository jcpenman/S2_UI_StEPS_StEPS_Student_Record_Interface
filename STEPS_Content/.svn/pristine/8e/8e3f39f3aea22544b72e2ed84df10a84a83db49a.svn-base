/**
 * 
 */
package com.webmethods.caf.supplementarygrants;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class SupplementaryGrants  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_supplementarygrants steps_ui_supplementarygrants = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_session_id", "editMode", "stud_ref_no"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public SupplementaryGrants() {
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

	public com.webmethods.caf.Steps_ui_supplementarygrants getSteps_ui_supplementarygrants()  {
		if (steps_ui_supplementarygrants == null) {
		    steps_ui_supplementarygrants = (com.webmethods.caf.Steps_ui_supplementarygrants)resolveExpression("#{Steps_ui_supplementarygrants}");
		}
		return steps_ui_supplementarygrants;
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