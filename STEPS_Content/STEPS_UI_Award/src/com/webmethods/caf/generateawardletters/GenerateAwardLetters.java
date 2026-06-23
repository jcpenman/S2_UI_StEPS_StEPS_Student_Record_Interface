/**
 * 
 */
package com.webmethods.caf.generateawardletters;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class GenerateAwardLetters  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_award steps_ui_award = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public GenerateAwardLetters() {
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

	public com.webmethods.caf.Steps_ui_award getSteps_ui_award()  {
		if (steps_ui_award == null) {
		    steps_ui_award = (com.webmethods.caf.Steps_ui_award)resolveExpression("#{Steps_ui_award}");
		}
		return steps_ui_award;
	}
}