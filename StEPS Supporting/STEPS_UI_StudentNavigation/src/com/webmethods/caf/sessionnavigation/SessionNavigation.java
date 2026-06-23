/**
 * 
 */
package com.webmethods.caf.sessionnavigation;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class SessionNavigation  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentnavigation steps_ui_studentnavigation = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no", "stud_session_id", "stud_crse_year_id", "chosenSession", "chosenDB", "editMode", "showDebug", "resetEDM", "bus_console"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public SessionNavigation() {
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

	public com.webmethods.caf.Steps_ui_studentnavigation getSteps_ui_studentnavigation()  {
		if (steps_ui_studentnavigation == null) {
		    steps_ui_studentnavigation = (com.webmethods.caf.Steps_ui_studentnavigation)resolveExpression("#{Steps_ui_studentnavigation}");
		}
		return steps_ui_studentnavigation;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getChosenDB() throws Exception {
		return (String) getPreferenceValue("chosenDB", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setChosenDB(String chosenDB) throws Exception {
		setPreferenceValue("chosenDB", chosenDB);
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
	public String getChosenSession() throws Exception {
		return (String) getPreferenceValue("chosenSession", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setChosenSession(String chosenSession) throws Exception {
		setPreferenceValue("chosenSession", chosenSession);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getShowDebug() throws Exception {
		return (String) getPreferenceValue("showDebug", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(String showDebug) throws Exception {
		setPreferenceValue("showDebug", showDebug);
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
	
	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getBusConsole() throws Exception {
		return (String) getPreferenceValue("bus_console", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setBusConsole(String bus_console) throws Exception {
		setPreferenceValue("bus_console", bus_console);
	}

	

}