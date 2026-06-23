package com.webmethods.caf.studenthistory;

/**
 * @author Paddy
 *
 */

public class StudentHistoryDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studenthistory.StudentHistory studentHistory = null;
	private java.lang.String stud_ref_no;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider historyEntriesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availableSessionsProvider = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.GetHistory_WSC getHistory = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{availableSessionsProvider.rowVariable}", "result" },
			{ "#{availableSessionsProvider.valueBinding}", "#{result.value}" }, { "#{availableSessionsProvider.labelBinding}", "#{result.label}" },
			{ "#{availableSessionsProvider.array}", "#{StudentHistoryDefaultviewView.getAvailableSessions.output.result}" }, };
	private static final String[][] HISTORYENTRIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{historyEntriesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.HistoryEntry" },
			{ "#{historyEntriesProvider.rowVariable}", "historyEntrie" },
			{ "#{historyEntriesProvider.array}", "#{StudentHistoryDefaultviewView.getHistory.result.historyEntries}" }, };
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getAvailableSessions = null;
	private static final String[][] GETAVAILABLESESSIONS_PROPERTY_BINDINGS = new String[][] { { "#{getAvailableSessions.authCredentials.requiresAuth}", "true" },
			{ "#{getAvailableSessions.autoRefresh}", "false" },
			{ "#{getAvailableSessions.parameters.getAvailableSessions.stud_ref_no_in}", "#{StudentHistoryDefaultviewView.stud_ref_no}" },
			{ "#{getAvailableSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getAvailableSessions_WSD" },
			{ "#{getAvailableSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAvailableSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETHISTORY_PROPERTY_BINDINGS = new String[][] { { "#{getHistory.authCredentials.requiresAuth}", "true" },
			{ "#{getHistory.autoRefresh}", "false" }, { "#{getHistory.parameters.getHistory.stud_ref_no_in}", "#{StudentHistoryDefaultviewView.stud_ref_no}" },
			{ "#{getHistory.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.History.WSD:getHistory_WSD" },
			{ "#{getHistory.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getHistory.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.studenthistory.StudentHistory getStudentHistory() {
		if (studentHistory == null) {
			studentHistory = (com.webmethods.caf.studenthistory.StudentHistory) resolveExpression("#{StudentHistory}");
		}
		return studentHistory;
	}

	public java.lang.String getStud_ref_no() {

		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.GetHistory_WSC getGetHistory() {
		if (getHistory == null) {
			getHistory = (com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.GetHistory_WSC) resolveExpression("#{GetHistory}");
		}

		resolveDataBinding(GETHISTORY_PROPERTY_BINDINGS, getHistory, "getHistory", false, false);
		return getHistory;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailableSessionsProvider() {
		if (availableSessionsProvider == null) {
			availableSessionsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{AvailableSessionsProvider}");
		}

		resolveDataBinding(AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS, availableSessionsProvider, "availableSessionsProvider", false, false);
		return availableSessionsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getHistoryEntriesProvider() {
		if (historyEntriesProvider == null) {
			historyEntriesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{HistoryEntriesProvider}");
		}

		resolveDataBinding(HISTORYENTRIESPROVIDER_PROPERTY_BINDINGS, historyEntriesProvider, "historyEntriesProvider", false, false);
		return historyEntriesProvider;
	}

	public String invokeGetHistory() {
		if (this.getGetHistory().getParameters().getGetHistory().getDate_in() == null) {
			this.getGetHistory().getParameters().getGetHistory().setDate_in("");
		}
		if(this.getGetHistory().getParameters().getGetHistory().getDate_to_in()==null){
			this.getGetHistory().getParameters().getGetHistory().setDate_to_in("");
		}
		
		//This is required only if session code is enabled in UI again at a later date.
		if(this.getGetHistory().getParameters().getGetHistory().getSession_code_in()==null){
			this.getGetHistory().getParameters().getGetHistory().setSession_code_in("");
		}
		
		
		
		this.getGetHistory().refresh();
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			this.setStud_ref_no(this.getStudentHistory().getStud_ref_no());
		} catch (Exception e) {
			log(e);
		}
		
		this.getGetHistory().refresh();
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getGetAvailableSessions() {
		if (getAvailableSessions == null) {
			getAvailableSessions = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC) resolveExpression(
					"#{GetAvailableSessions}");
		}

		resolveDataBinding(GETAVAILABLESESSIONS_PROPERTY_BINDINGS, getAvailableSessions, "getAvailableSessions", false, false);
		return getAvailableSessions;
	}

}