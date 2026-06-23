/**
 * 
 */
package com.webmethods.caf.recordlock;

import java.util.Map;

import javax.faces.context.PartialViewContext;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 * 
 */

public class RecordLockDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http:/ /java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.recordlock.RecordLock recordLock = null;
	private com.webmethods.caf.recordlock.RecordLockInfo recordLockInfo = null;
	private java.lang.String reference_id;
	private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC requestLock = null;
	private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.islocked_wsd.IsLocked_WSC isLocked = null;
	private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.droplock_wsd.DropLock_WSC dropLock = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] RECORDLOCKINFO_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] { { "#{requestLock.authCredentials.requiresAuth}", "true" },
			{ "#{requestLock.autoRefresh}", "false" }, { "#{requestLock.parameters.requestLock.reference_id_in}", "#{RecordLockDefaultviewView.reference_id}" },
			{ "#{requestLock.parameters.requestLock.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{requestLock.parameters.requestLock.reference_id_type}", "#{RecordLockDefaultviewView.recordLock.referenceIDType}" },
			{ "#{requestLock.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:requestLock_WSD" },
			{ "#{requestLock.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{requestLock.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] DROPLOCK_PROPERTY_BINDINGS = new String[][] { { "#{dropLock.authCredentials.requiresAuth}", "true" },
			{ "#{dropLock.parameters.dropLock.employee_id_in}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{dropLock.autoRefresh}", "false" },
			{ "#{dropLock.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:dropLock_WSD" },
			{ "#{dropLock.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{dropLock.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] ISLOCKED_PROPERTY_BINDINGS = new String[][] { { "#{isLocked.authCredentials.requiresAuth}", "true" }, { "#{isLocked.autoRefresh}", "false" },
			{ "#{isLocked.parameters.isLocked.reference_id}", "#{RecordLockDefaultviewView.reference_id}" },
			{ "#{isLocked.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{isLocked.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{isLocked.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:isLocked_WSD" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC getDeceasedFlag = null;
	private static final String[][] GETDECEASEDFLAG_PROPERTY_BINDINGS = new String[][] { { "#{getDeceasedFlag.authCredentials.authenticationMethod}", "1" },
			{ "#{getDeceasedFlag.authCredentials.requiresAuth}", "true" }, { "#{getDeceasedFlag.autoRefresh}", "false" },
			{ "#{getDeceasedFlag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getDeceasedFlag_WSD" },
			{ "#{getDeceasedFlag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDeceasedFlag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDeceasedFlag.parameters.getDeceasedFlag.stud_ref_no}", "#{RecordLockDefaultviewView.reference_id}" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getRecordLockInfo().release();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.recordlock.RecordLock getRecordLock() {
		if (recordLock == null) {
			recordLock = (com.webmethods.caf.recordlock.RecordLock) resolveExpression("#{RecordLock}");
		}
		return recordLock;
	}

	public java.lang.String getReference_id() {

		return reference_id;
	}

	public com.webmethods.caf.recordlock.RecordLockInfo getRecordLockInfo() {
		if (recordLockInfo == null) {
			recordLockInfo = (com.webmethods.caf.recordlock.RecordLockInfo) resolveExpression("#{RecordLockInfo}");
		}

		resolveDataBinding(RECORDLOCKINFO_PROPERTY_BINDINGS, recordLockInfo, "recordLockInfo", false, false);
		return recordLockInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC getRequestLock() {
		if (requestLock == null) {
			requestLock = (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC) resolveExpression("#{RequestLock}");
		}

		resolveDataBinding(REQUESTLOCK_PROPERTY_BINDINGS, requestLock, "requestLock", false, false);
		return requestLock;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.droplock_wsd.DropLock_WSC getDropLock() {
		if (dropLock == null) {
			dropLock = (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.droplock_wsd.DropLock_WSC) resolveExpression("#{DropLock}");
		}

		resolveDataBinding(DROPLOCK_PROPERTY_BINDINGS, dropLock, "dropLock", false, false);
		return dropLock;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.islocked_wsd.IsLocked_WSC getIsLocked() {
		if (isLocked == null) {
			isLocked = (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.islocked_wsd.IsLocked_WSC) resolveExpression("#{IsLocked}");
		}

		resolveDataBinding(ISLOCKED_PROPERTY_BINDINGS, isLocked, "isLocked", false, false);
		return isLocked;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC getGetDeceasedFlag() {
		if (getDeceasedFlag == null) {
			getDeceasedFlag = (com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC) resolveExpression("#{GetDeceasedFlag}");
		}

		resolveDataBinding(GETDECEASEDFLAG_PROPERTY_BINDINGS, getDeceasedFlag, "getDeceasedFlag", false, false);
		return getDeceasedFlag;
	}

	/**
	 * action method This method sets ExecuteRequestLockOnLoad to true
	 * 
	 * @return
	 */
	public String setExecuteRequestLockOnLoadToTrue() {
		// Set this flag to indicate that this request originated from an
		// on-load event
		this.getRecordLockInfo().setExecuteRequestLockOnLoad(true);
		log("******************setExecuteRequestLockONLoadToTrue()");
		return null;
	}

	/**
	 * Action method This method sets ExecuteRequestUnlockOnLoad to true
	 * 
	 * @return
	 */
	public String setExecuteDropLockOnUnloadToTrue() {
		// Set this flag to indicate that this request originated from an
		// on-unload event
		this.getRecordLockInfo().setExecuteDropLockOnUnload(true);
		this.executeDropLock();
		log("******************setExecuteDropLockOnUNloadToTrue()");
		return null;
	}

	/**
	 * Action method this method resets the preference values
	 * 
	 * @return
	 */
	public String resetPortletPreferences() {
		try {
			this.getRecordLock().setEditMode(false);
			this.getRecordLock().setExecuteLock(false);
			this.getRecordLock().setShowUpdateButton(false);
			this.getRecordLock().setDisplayPortletAlias("");
		} catch (Exception e) {
			log(e);
		}

		return null;
	}

	/*
	 * The main body of request locking functionality is held in the beforeRenderResponse method (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetDeceasedFlag().refresh();
		if (!this.isAsyncCall()) {
			// The executeLock variable has been added to the session as the value was getting lost when handled via preferences
			String executeLock = (String) PortalServlet.getCurrentRequest().getSession().getAttribute("executeLock");
			this.getRecordLockInfo().setExecuteRecordLockSessionData(executeLock);
			this.isExecuteLockSet();
			this.determineLockingActions();
			// this.updateRefreshInterval(); // Defect 68 - RecordLocking EJW
			// removed to stop the refresh causing multiple modal dialogs on log-out
		} else {
			this.updateEditMode();
		}
	}

	/**
	 * This method creates the record locking javascript
	 * 
	 * @return
	 */
	private String createRecordLockingRefreshScript() {

		String taskViewPortletAlias = null;
		String displayPortletAlias = null;
		String scriptString = "";

		// Get the alias of the search results portlet from the preference
		try {
			taskViewPortletAlias = this.getRecordLock().getTaskViewPortletAlias();
			displayPortletAlias = this.getRecordLock().getDisplayPortletAlias();
		} catch (Exception e) {
			log(e);
		}

		// If the task view portlet alias preference exists construct the script
		// string
		if (taskViewPortletAlias != null && taskViewPortletAlias.length() > 0) {
			scriptString = "var taskViewPortletPortletPanel = CAF.model(\"" + this.getClientIds().getValue((taskViewPortletAlias) + "#taskViewFormName:recordLockPanel").toString()
					+ "\");" + "if(taskViewPortletPortletPanel!=null){taskViewPortletPortletPanel.refresh();}";
		}

		// If the display portlet alias preference exists append to the script
		// string
		if (displayPortletAlias != null && displayPortletAlias.length() > 0) {
			scriptString = scriptString + "var displayPortletPanel = CAF.model(\"" + this.getClientIds().getValue((displayPortletAlias) + "#displayBlockPanel").toString() + "\");"
					+ "if(displayPortletPanel!=null){displayPortletPanel.refresh();}";
		}

		// Set the recordLockingRefreshScript property to the scriptString
		this.getRecordLockInfo().setRecordLockingRefreshScript(scriptString);

		return null;
	}

	/**
	 * This method checks if the Execute Lock variable is set
	 * 
	 * @param editMode
	 */
	private void isExecuteLockSet() {

		// Firstly if executeLock hasn't been set then set it to false by
		// default
		try {
			if (this.getRecordLock().getExecuteLock() == null) {
				if (this.getRecordLockInfo().getExecuteRecordLockSessionData() == null) {
					this.getRecordLock().setExecuteLock(new Boolean(false));
				} else {
					this.getRecordLock().setExecuteLock(Boolean.parseBoolean((String) this.getRecordLockInfo().getExecuteRecordLockSessionData()));
				}
			}
			// If the lock is not to be executed we must overwrite the
			// RecordLockDefaultviewView.requestLockWSC.result.lockInfo.locked_by_requester
			// value so that the locking message is not displayed and the 'Update Record' button is enabled
			if (!this.getRecordLock().getExecuteLock()) {
				this.getRequestLock().getResult().getLockInfo().setLocked_by_requester("");
				this.getRequestLock().getResult().getLockInfo().setOwner("");
			}

		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method determines the correct locking action to take
	 */
	private void determineLockingActions() {
		// WTF - these bools are never updated, always false????
		boolean executeRequestLockOnLoad = false;
		boolean executeDropLockOnUnload = false;

		// Request the lock if page is refreshed from the Refresh Interval
		// component or on synchronous load of the page
		if (this.getExecuteLock() && !executeRequestLockOnLoad && !executeDropLockOnUnload) {
			this.executeRequestLock();
			// If the editMode preference has changed in this request we need to
			// refresh the task view and display portlets
			if (this.getRecordLockInfo().getRefreshOtherPortlets()) {
				this.createRecordLockingRefreshScript();
			} else { // Otherwise do nothing on the client side
				this.getRecordLockInfo().setRecordLockingRefreshScript("");
			}
		}
		// NEVER CALLED AS BOOLS NOT UPDATED ANYWHERE!!
		// Request Lock should be called if the on-load event has been fired
		if (this.getExecuteLock() && executeRequestLockOnLoad) {
			this.executeRequestLock();
			this.getRecordLockInfo().setExecuteRequestLockOnLoad(false);
		}
	}

	/**
	 * This method determines the interval that the portlet should refresh the request lock
	 */
	/*
	 * private void updateRefreshInterval() { // Set the refresh interval for the RequestLock portlet try { // Set the
	 * refreshInterval to the preference value String refreshIntervalPref = this.getRecordLock().getRefreshInterval();
	 * int refreshInterval = Integer.parseInt(refreshIntervalPref); if (refreshInterval > 0) {
	 * this.getRecordLockInfo().setRefreshIntervalProperty(new Integer(refreshInterval)); } else { // Or if
	 * refreshInterval <= 0 set it to 300 this.getRecordLockInfo().setRefreshIntervalProperty(300); }
	 * 
	 * } catch (Exception e) { // If there were any problems set the refreshInterval to 300
	 * this.getRecordLockInfo().setRefreshIntervalProperty(300); log(e); } }
	 */
	/**
	 * This method executes the request lock Flow service on the IS
	 */
	private void executeRequestLock() {
		// Execute the record locking service on the IS
		this.getRequestLock().refresh();

		// Find out if the record lock is held by this client
		String lockedByRequester = this.getRequestLock().getResult().getLockInfo().getLocked_by_requester();

		try {
			boolean oldEditMode;
			if (this.getRecordLock().getEditMode() != null) {
				oldEditMode = this.getRecordLock().getEditMode();
			} else {
				oldEditMode = new Boolean((String) PortalServlet.getCurrentRequest().getSession().getAttribute("editMode"));
			}
			// Update the editMode preference appropriately
			if (lockedByRequester != null && lockedByRequester.equalsIgnoreCase("true")) {
				this.getRecordLock().setEditMode(true);
				if (oldEditMode == this.getRecordLock().getEditMode()) {
					this.getRecordLockInfo().setRefreshOtherPortlets(false);
				} else {
					this.getRecordLockInfo().setRefreshOtherPortlets(true);
				}
			} else {
				this.getRecordLock().setEditMode(false);
				this.getRecordLockInfo().setRefreshOtherPortlets(false);
			}
		} catch (Exception e) {
			log(e);
		}

	}

	/**
	 * This method executes the drop lock Flow service on the IS
	 */
	private void executeDropLock() {
		this.getDropLock().refresh();
	}

	/**
	 * This method updates the Edit Mode preference
	 */
	private void updateEditMode() {
		try {
			this.getRecordLock().setEditMode(Boolean.parseBoolean(this.getRequestLock().getResult().getLockInfo().getLocked_by_requester()));
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method updates the views variable from the preference
	 */
	private void updateVariables() {
		try {
			this.reference_id = this.getRecordLock().getReferenceID();
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method establishes whether the request lock is to be executed
	 * 
	 * @return
	 */
	private Boolean getExecuteLock() {
		try {
			if (this.getRecordLock().getExecuteLock() != null && this.getRecordLock().getExecuteLock()) {
				return new Boolean(true);
			} else {
				return new Boolean(false);
			}
		} catch (Exception e) {
			log(e);
			return new Boolean(false);
		}
	}

	/**
	 * This utility method returns if the current request is an asynchronous request.
	 * Works for both <f:ajax> and <p:ajax>
	 * 
	 * @return boolean
	 */
	private boolean isAsyncCall() {
		PartialViewContext pvc = getFacesContext().getPartialViewContext();
		return pvc.isAjaxRequest();		
	}

}