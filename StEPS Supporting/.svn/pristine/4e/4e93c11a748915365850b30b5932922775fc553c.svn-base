/**
 * 
 */
package com.webmethods.caf.dropalllockslogout;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class DropAllLocksLogout  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_studentrecordlock steps_ui_studentrecordlock = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public DropAllLocksLogout() {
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

	public com.webmethods.caf.Steps_ui_studentrecordlock getSteps_ui_studentrecordlock()  {
		if (steps_ui_studentrecordlock == null) {
		    steps_ui_studentrecordlock = (com.webmethods.caf.Steps_ui_studentrecordlock)resolveExpression("#{Steps_ui_studentrecordlock}");
		}
		return steps_ui_studentrecordlock;
	}
}