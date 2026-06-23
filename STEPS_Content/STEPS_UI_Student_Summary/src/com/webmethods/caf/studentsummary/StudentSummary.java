/**
 * 
 */
package com.webmethods.caf.studentsummary;

/**
 * @author Mike
 *
 */

import javax.portlet.PortletPreferences;

public class StudentSummary  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_student_summary steps_ui_student_summary = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"StudRefNo", "StudSessionId", "StudCrseYearId"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentSummary() {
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

	public com.webmethods.caf.Steps_ui_student_summary getSteps_ui_student_summary()  {
		if (steps_ui_student_summary == null) {
		    steps_ui_student_summary = (com.webmethods.caf.Steps_ui_student_summary)resolveExpression("#{Steps_ui_student_summary}");
		}
		return steps_ui_student_summary;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStudSessionId() throws Exception {
		return (String) getPreferenceValue("StudSessionId", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStudSessionId(String studSessionId) throws Exception {
		setPreferenceValue("StudSessionId", studSessionId);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStudRefNo() throws Exception {
		return (String) getPreferenceValue("StudRefNo", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStudRefNo(String studRefNo) throws Exception {
		setPreferenceValue("StudRefNo", studRefNo);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStudCrseYearId() throws Exception {
		return (String) getPreferenceValue("StudCrseYearId", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStudCrseYearId(String studCrseYearId) throws Exception {
		setPreferenceValue("StudCrseYearId", studCrseYearId);
	}
}