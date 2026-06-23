/**
 * 
 */
package com.webmethods.caf.portletnavigation;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class PortletNavigation  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentnavigation steps_ui_studentnavigation = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_crse_year_id", "portletProvide", "inactiveTime", "sessionCode", "db", "showDebug", "bus_console"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public PortletNavigation() {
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
	public String getDb() throws Exception {
		return (String) getPreferenceValue("db", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setDb(String db) throws Exception {
		setPreferenceValue("db", db);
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
	public String getSessionCode() throws Exception {
		return (String) getPreferenceValue("sessionCode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setSessionCode(String sessionCode) throws Exception {
		setPreferenceValue("sessionCode", sessionCode);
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
	public String getInactiveTime() throws Exception {
		return (String) getPreferenceValue("inactiveTime", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setInactiveTime(String inactiveTime) throws Exception {
		setPreferenceValue("inactiveTime", inactiveTime);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getPortletProvide() throws Exception {
		return (String) getPreferenceValue("portletProvide", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setPortletProvide(String portletProvide) throws Exception {
		setPreferenceValue("portletProvide", portletProvide);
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