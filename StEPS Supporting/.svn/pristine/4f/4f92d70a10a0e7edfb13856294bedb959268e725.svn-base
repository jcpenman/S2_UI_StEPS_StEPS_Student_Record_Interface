/**
 * 
 */
package com.webmethods.caf.employeeactivity;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class EmployeeActivity  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_employeeactivity steps_ui_employeeactivity = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no", "editMode", "renderPortlet", "cancelURL", "finishURL", "taskConfirmed", "showDebug", "recordLockAlias", "myAlias", "navigationBarAlias", "inactiveTime"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public EmployeeActivity() {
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

	public com.webmethods.caf.Steps_ui_employeeactivity getSteps_ui_employeeactivity()  {
		if (steps_ui_employeeactivity == null) {
		    steps_ui_employeeactivity = (com.webmethods.caf.Steps_ui_employeeactivity)resolveExpression("#{Steps_ui_employeeactivity}");
		}
		return steps_ui_employeeactivity;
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
	public String getRenderPortlet() throws Exception {
		return (String) getPreferenceValue("renderPortlet", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setRenderPortlet(String renderPortlet) throws Exception {
		setPreferenceValue("renderPortlet", renderPortlet);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getRecordLockAlias() throws Exception {
		return (String) getPreferenceValue("recordLockAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setRecordLockAlias(String recordLockAlias) throws Exception {
		setPreferenceValue("recordLockAlias", recordLockAlias);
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
	public Boolean getTaskConfirmed() throws Exception {
		return (Boolean) getPreferenceValue("taskConfirmed", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTaskConfirmed(Boolean taskConfirmed) throws Exception {
		setPreferenceValue("taskConfirmed", taskConfirmed);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getMyAlias() throws Exception {
		return (String) getPreferenceValue("myAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setMyAlias(String myAlias) throws Exception {
		setPreferenceValue("myAlias", myAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getNavigationBarAlias() throws Exception {
		return (String) getPreferenceValue("navigationBarAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setNavigationBarAlias(String navigationBarAlias) throws Exception {
		setPreferenceValue("navigationBarAlias", navigationBarAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getCancelURL() throws Exception {
		return (String) getPreferenceValue("cancelURL", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setCancelURL(String cancelURL) throws Exception {
		setPreferenceValue("cancelURL", cancelURL);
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
}