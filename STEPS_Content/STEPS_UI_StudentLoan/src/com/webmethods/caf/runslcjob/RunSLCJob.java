/**
 * 
 */
package com.webmethods.caf.runslcjob;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class RunSLCJob  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_studentloan steps_ui_studentloan = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public RunSLCJob() {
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

	public com.webmethods.caf.Steps_ui_studentloan getSteps_ui_studentloan()  {
		if (steps_ui_studentloan == null) {
		    steps_ui_studentloan = (com.webmethods.caf.Steps_ui_studentloan)resolveExpression("#{Steps_ui_studentloan}");
		}
		return steps_ui_studentloan;
	}
}