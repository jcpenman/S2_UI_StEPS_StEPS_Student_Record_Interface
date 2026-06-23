/**
 * 
 */
package com.webmethods.caf.recordlock;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class RecordLock  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentrecordlock steps_ui_studentrecordlock = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"executeLock", "referenceID", "referenceIDType", "editMode", "showDebug", "showUpdateButton", "refreshInterval", "taskViewPortletAlias", "displayPortletAlias"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public RecordLock() {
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

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReferenceID() throws Exception {
		return (String) getPreferenceValue("referenceID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceID(String referenceID) throws Exception {
		setPreferenceValue("referenceID", referenceID);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getShowDebug() throws Exception {
		return (Boolean) getPreferenceValue("showDebug", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(Boolean showDebug) throws Exception {
		setPreferenceValue("showDebug", showDebug);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getExecuteLock() throws Exception {
		return (Boolean) getPreferenceValue("executeLock", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setExecuteLock(Boolean executeLock) throws Exception {
		setPreferenceValue("executeLock", executeLock);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getEditMode() throws Exception {
		return (Boolean) getPreferenceValue("editMode", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(Boolean editMode) throws Exception {
		setPreferenceValue("editMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getShowUpdateButton() throws Exception {
		return (Boolean) getPreferenceValue("showUpdateButton", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowUpdateButton(Boolean showUpdateButton) throws Exception {
		setPreferenceValue("showUpdateButton", showUpdateButton);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReferenceIDType() throws Exception {
		return (String) getPreferenceValue("referenceIDType", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceIDType(String referenceIDType) throws Exception {
		setPreferenceValue("referenceIDType", referenceIDType);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getRefreshInterval() throws Exception {
		return (String) getPreferenceValue("refreshInterval", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setRefreshInterval(String refreshInterval) throws Exception {
		setPreferenceValue("refreshInterval", refreshInterval);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getTaskViewPortletAlias() throws Exception {
		return (String) getPreferenceValue("taskViewPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTaskViewPortletAlias(String taskViewPortletAlias) throws Exception {
		setPreferenceValue("taskViewPortletAlias", taskViewPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("displayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setDisplayPortletAlias(String displayPortletAlias) throws Exception {
		setPreferenceValue("displayPortletAlias", displayPortletAlias);
	}
}