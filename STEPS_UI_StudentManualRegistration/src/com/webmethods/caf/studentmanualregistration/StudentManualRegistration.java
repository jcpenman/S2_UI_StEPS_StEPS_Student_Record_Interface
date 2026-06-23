/**
 * 
 */
package com.webmethods.caf.studentmanualregistration;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class StudentManualRegistration  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentmanualregistration steps_ui_studentmanualregistration = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"finishURL"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentManualRegistration() {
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

	public com.webmethods.caf.Steps_ui_studentmanualregistration getSteps_ui_studentmanualregistration()  {
		if (steps_ui_studentmanualregistration == null) {
		    steps_ui_studentmanualregistration = (com.webmethods.caf.Steps_ui_studentmanualregistration)resolveExpression("#{Steps_ui_studentmanualregistration}");
		}
		return steps_ui_studentmanualregistration;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getFinishURL() throws Exception {
		return (String) getPreferenceValue("finishURL", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setFinishURL(String finishURL) throws Exception {
		setPreferenceValue("finishURL", finishURL);
	}
}