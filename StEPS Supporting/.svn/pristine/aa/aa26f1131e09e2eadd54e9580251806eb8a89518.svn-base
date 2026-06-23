/**
 * 
 */
package com.webmethods.caf.studentquery;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class StudentQuery  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_studentquery steps_ui_studentquery = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentQuery() {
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

	public com.webmethods.caf.Steps_ui_studentquery getSteps_ui_studentquery()  {
		if (steps_ui_studentquery == null) {
		    steps_ui_studentquery = (com.webmethods.caf.Steps_ui_studentquery)resolveExpression("#{Steps_ui_studentquery}");
		}
		return steps_ui_studentquery;
	}
}