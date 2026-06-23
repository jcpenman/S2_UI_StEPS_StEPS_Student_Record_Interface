/**
 * 
 */
package com.webmethods.caf.studenttaskstart;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class StudentTaskStart  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentapplicationtask steps_ui_studentapplicationtask = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"returnUrl"
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentTaskStart() {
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

	public com.webmethods.caf.Steps_ui_studentapplicationtask getSteps_ui_studentapplicationtask()  {
		if (steps_ui_studentapplicationtask == null) {
		    steps_ui_studentapplicationtask = (com.webmethods.caf.Steps_ui_studentapplicationtask)resolveExpression("#{Steps_ui_studentapplicationtask}");
		}
		return steps_ui_studentapplicationtask;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReturnUrl() throws Exception {
		return (String) getPreferenceValue("returnUrl", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReturnUrl(String returnUrl) throws Exception {
		setPreferenceValue("returnUrl", returnUrl);
	}
}