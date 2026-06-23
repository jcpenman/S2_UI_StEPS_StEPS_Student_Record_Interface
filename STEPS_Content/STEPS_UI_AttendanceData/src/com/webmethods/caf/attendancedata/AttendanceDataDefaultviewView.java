/**
 * 
 */
package com.webmethods.caf.attendancedata;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.webmethods.caf.faces.convert.ConvertUtils;
import com.webmethods.caf.faces.view.BaseViewHandler;

/**
 * @author Francis Lam
 * 
 */

public class AttendanceDataDefaultviewView extends	com.webmethods.caf.faces.bean.BasePageBean {
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http:/
	 * /java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.attendancedata.AttendanceData attendanceData = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider attendanceReceivedProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider attendanceMsgProvider = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTa createErrorTag = null;
	private String reloadPageScript;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider processedAttendanceReceivedProvider = null;
	private boolean showProcessedList;
	@SuppressWarnings("unused")
	private boolean enrolRecDatePresent;
	@SuppressWarnings("unused")
	private boolean ongoingRecDatePresent;
	@SuppressWarnings("unused")
	private java.lang.Boolean isClientSideMessageRequested;

	private com.webmethods.caf.attendancedata.ClientSideError clientSideError = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.updateattendancedata_wsd.UpdateAttData_WSC updateAttendanceData = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getattendancedatainfo_wsd.GetAttInfo_WSC getAttendanceDataInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getprocattdatarec_wsd.ProcAttendDataRec_WSC getProcessedAttendanceDataRec = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.overrideattendancedata_wsd.Override_WSC overrideAttendanceData = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ATTENDANCEMSGPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{attendanceMsgProvider.rowType}","com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getattendancedatainfo_wsd.attendanceMsg" },
			{ "#{attendanceMsgProvider.rowVariable}", "attendanceMsg" }, 
			{ "#{attendanceMsgProvider.array}",	"#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendanceMsg}" }, 
	};
	private static final String[][] ATTENDANCERECEIVEDPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{attendanceReceivedProvider.rowType}","com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getattendancedatainfo_wsd.attendanceReceived" },
			{ "#{attendanceReceivedProvider.rowVariable}", "attendanceReceived" },
			{ "#{attendanceReceivedProvider.array}","#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendanceReceived}" }, 
	};
	private static final String[][] PROCESSEDATTENDANCERECEIVEDPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{processedAttendanceReceivedProvider.rowType}","com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getprocattdatarec_wsd.attendanceReceived" },
			{ "#{processedAttendanceReceivedProvider.rowVariable}", "attendanceReceived" },
			{ "#{processedAttendanceReceivedProvider.array}","#{AttendanceDataDefaultviewView.getProcessedAttendanceDataRec.result.attendanceReceived}" }, 
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETATTENDANCEDATAINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getAttendanceDataInfo.authCredentials.requiresAuth}", "true"},
		{"#{getAttendanceDataInfo.parameters.getAttendanceDataInfo.studCrseYearID}", "#{AttendanceDataDefaultviewView.attendanceData.stud_crse_year_id}"},
		{"#{getAttendanceDataInfo.parameters.getAttendanceDataInfo.studRefNo}", "#{AttendanceDataDefaultviewView.attendanceData.stud_ref_num}"},
		{"#{getAttendanceDataInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AttendanceData.WSD:getAttendanceDataInfo_WSD"},
		{"#{getAttendanceDataInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAttendanceDataInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETPROCESSEDATTENDANCEDATAREC_PROPERTY_BINDINGS = new String[][] {
		{"#{getProcessedAttendanceDataRec.authCredentials.requiresAuth}", "true"},
		{"#{getProcessedAttendanceDataRec.parameters.getProcessedAttendanceDataRec.studRefNo}", "#{AttendanceDataDefaultviewView.attendanceData.stud_ref_num}"},
		{"#{getProcessedAttendanceDataRec.parameters.getProcessedAttendanceDataRec.studCrseYearID}", "#{AttendanceDataDefaultviewView.attendanceData.stud_crse_year_id}"},
		{"#{getProcessedAttendanceDataRec.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProcessedAttendanceDataRec.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProcessedAttendanceDataRec.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AttendanceData.WSD:getProcAttDataRec_WSD"},
	};
	private static final String[][] UPDATEATTENDANCEDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{updateAttendanceData.authCredentials.requiresAuth}", "true"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ENROL_RECEIVED_DATE}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ENROL_RECEIVED_DATE}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ENROL_UPDATED_BY}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ENROL_UPDATED_BY}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ENROL_CONFIRMED}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ENROL_CONFIRMED}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ONGOING_ATTENDANCE_CONFIRMED}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ONGOING_ATTENDANCE_CONFIRMED}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ATTEND_RECEIVED_DATE}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ATTEND_RECEIVED_DATE}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ATTEND_UPDATED_BY}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ATTEND_UPDATED_BY}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.LAST_UPDATED_BY}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ENROL_APPLIED_DATE}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ENROL_APPLIED_DATE}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ATTEND_APPLIED_DATE}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ATTEND_APPLIED_DATE}"},
		{"#{updateAttendanceData.parameters.updateAttendanceData.updateAttendance.ATTENDANCE_DATA_ID}", "#{AttendanceDataDefaultviewView.getAttendanceDataInfo.result.attendance.ATTENDANCE_DATA_ID}"},
		{"#{updateAttendanceData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateAttendanceData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateAttendanceData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AttendanceData.WSD:updateAttendanceData_WSD"},
	};
	private static final String[][] OVERRIDEATTENDANCEDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{overrideAttendanceData.authCredentials.requiresAuth}", "true"},
		{"#{overrideAttendanceData.autoRefresh}", "false"},
		{"#{overrideAttendanceData.parameters.overrideAttendanceData.studCrseYearId}", "#{AttendanceDataDefaultviewView.attendanceData.stud_crse_year_id}"},
		{"#{overrideAttendanceData.parameters.overrideAttendanceData.userId}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{overrideAttendanceData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{overrideAttendanceData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{overrideAttendanceData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AttendanceData.WSD:overrideAttendanceData_WSD"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null,
					"initialize", true, false);
			this.setReloadPageScript("");
			
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.attendancedata.AttendanceData getAttendanceData() {
		if (attendanceData == null) {
			attendanceData = (com.webmethods.caf.attendancedata.AttendanceData) resolveExpression("#{AttendanceData}");
		}
		return attendanceData;
	}

	public com.webmethods.caf.attendancedata.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.attendancedata.ClientSideError) resolveExpression("#{clientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError,"clientSideError", false, false);
		return clientSideError;
	}

	public String getReloadPageScript() {
		return reloadPageScript;
	}

	public void setReloadPageScript(String reloadPageScript) {
		this.reloadPageScript = reloadPageScript;
	}

	public boolean isShowProcessedList() {
		return showProcessedList;
	}

	public void setShowProcessedList(boolean showProcessedList) {
		this.showProcessedList = showProcessedList;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public boolean isEnrolRecDatePresent() {
		if (getGetAttendanceDataInfo().getResult().getAttendance().getENROL_RECEIVED_DATE() != null) {
			return enrolRecDatePresent = true;
		} else
			return enrolRecDatePresent = false;

	}

	public boolean isOngoingRecDatePresent() {
		if (getGetAttendanceDataInfo().getResult().getAttendance().getATTEND_RECEIVED_DATE() != null) {
			return ongoingRecDatePresent = true;
		} else {
			return ongoingRecDatePresent = false;
		}

	}

	public String getSysdate() {
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Date date = new Date();
		String s = dateFormat.format(date);
		return s;

	}

	public boolean disableEnrolFiles() {
		com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getattendancedatainfo_wsd.attendance att = 
				this.getGetAttendanceDataInfo().getResult().getAttendance();

		if (att.isENROL_REQUIRED() && !att.isENROL_CONFIRMED()) {
			return false;
		}
		return true;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTa getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTa) resolveExpression(
					"#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getattendancedatainfo_wsd.GetAttInfo_WSC getGetAttendanceDataInfo() {
		if (getAttendanceDataInfo == null) {
			getAttendanceDataInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getattendancedatainfo_wsd.GetAttInfo_WSC) resolveExpression(
					"#{GetAttendanceDataInfo}");
		}

		resolveDataBinding(GETATTENDANCEDATAINFO_PROPERTY_BINDINGS, getAttendanceDataInfo, "getAttendanceDataInfo",	false, false);
		return getAttendanceDataInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getprocattdatarec_wsd.ProcAttendDataRec_WSC getGetProcessedAttendanceDataRec() {
		if (getProcessedAttendanceDataRec == null) {
			getProcessedAttendanceDataRec = (com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.getprocattdatarec_wsd.ProcAttendDataRec_WSC) resolveExpression(
					"#{GetProcessedAttendanceDataRec}");
		}

		resolveDataBinding(GETPROCESSEDATTENDANCEDATAREC_PROPERTY_BINDINGS, getProcessedAttendanceDataRec, "getProcessedAttendanceDataRec", false, false);
		return getProcessedAttendanceDataRec;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.updateattendancedata_wsd.UpdateAttData_WSC getUpdateAttendanceData() {
		if (updateAttendanceData == null) {
			updateAttendanceData = (com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.updateattendancedata_wsd.UpdateAttData_WSC) resolveExpression(
					"#{UpdateAttendanceData}");
		}

		resolveDataBinding(UPDATEATTENDANCEDATA_PROPERTY_BINDINGS, updateAttendanceData, "updateAttendanceData", false,	false);
		return updateAttendanceData;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.overrideattendancedata_wsd.Override_WSC getOverrideAttendanceData() {
		if (overrideAttendanceData == null) {
			overrideAttendanceData = (com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.overrideattendancedata_wsd.Override_WSC) resolveExpression(
					"#{OverrideAttendanceData}");
		}

		resolveDataBinding(OVERRIDEATTENDANCEDATA_PROPERTY_BINDINGS, overrideAttendanceData, "overrideAttendanceData",false, false);
		return overrideAttendanceData;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAttendanceMsgProvider() {
		if (attendanceMsgProvider == null) {
			attendanceMsgProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AttendanceMsgProvider}");
		}

		resolveDataBinding(ATTENDANCEMSGPROVIDER_PROPERTY_BINDINGS, attendanceMsgProvider, "attendanceMsgProvider",	false, false);
		return attendanceMsgProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAttendanceReceivedProvider() {
		if (attendanceReceivedProvider == null) {
			attendanceReceivedProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AttendanceReceivedProvider}");
		}

		resolveDataBinding(ATTENDANCERECEIVEDPROVIDER_PROPERTY_BINDINGS, attendanceReceivedProvider,"attendanceReceivedProvider", false, false);
		return attendanceReceivedProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getProcessedAttendanceReceivedProvider() {
		if (processedAttendanceReceivedProvider == null) {
			processedAttendanceReceivedProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ProcessedAttendanceReceivedProvider}");
		}

		resolveDataBinding(PROCESSEDATTENDANCERECEIVEDPROVIDER_PROPERTY_BINDINGS, processedAttendanceReceivedProvider,"processedAttendanceReceivedProvider", false, false);
		return processedAttendanceReceivedProvider;
	}

	/**
	 * Action method This method creates a client side error with data in the
	 * ClientSideError managed bean
	 * 
	 * @return null
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;
	}

	/**
	 * Action method This method gets and displays the processed attendance data
	 * records
	 * 
	 * @return null
	 */
	public String viewProcessedRecordsAction() {
		getGetProcessedAttendanceDataRec().refresh();
		setShowProcessedList(true);
		return null;
	}

	/**
	 * Action method This method updates the attendance data
	 * 
	 * @return null
	 */
	public String updateAction() {
		com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.updateattendancedata_wsd.updateAttendance adu = 
				this.getUpdateAttendanceData().getParameters().getUpdateAttendanceData().getUpdateAttendance();
		if (validateEnrolmentData(adu) && validateOngoingtData(adu)) {
			if (adu.getENROL_APPLIED_DATE() == null && adu.isENROL_CONFIRMED()) {
				adu.setENROL_APPLIED_DATE(getSysdate());
			}
			if ((adu.getENROL_UPDATED_BY() == null || adu.getENROL_UPDATED_BY().length() < 1)
					&& adu.isENROL_CONFIRMED()) {
				adu.setENROL_UPDATED_BY(getFacesContext().getExternalContext().getUserPrincipal().getName());
			}
			if (adu.getATTEND_APPLIED_DATE() == null && adu.isONGOING_ATTENDANCE_CONFIRMED()) {
				adu.setATTEND_APPLIED_DATE(getSysdate());
			}
			if ((adu.getATTEND_UPDATED_BY() == null || adu.getATTEND_UPDATED_BY().length() < 1)
					&& adu.isONGOING_ATTENDANCE_CONFIRMED()) {
				adu.setATTEND_UPDATED_BY(getFacesContext().getExternalContext().getUserPrincipal().getName());
			}
			getUpdateAttendanceData().refresh();
			getGetAttendanceDataInfo().refresh();
		}

		return null;
	}

	/**
	 * Action method This method hides the Processed List
	 * 
	 * @return null
	 */
	public String backAction() {
		setShowProcessedList(false);

		return null;
	}

	/**
	 * Action method This method invokes the override on attendance data
	 * 
	 * @return null
	 */
	public String override() {
		this.getOverrideAttendanceData().refresh();
		this.getGetAttendanceDataInfo().refresh();
		this.setReloadPageScript("");

		return null;
	}

	/**
	 * This method is responsible for updating the portlets data items from the
	 * preferences, running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		if (this.isNotAsyncCall()) {
			getGetAttendanceDataInfo().refresh();
			this.setReloadPageScript("");
		}
	}

	/**
	 * This method is responsible for resetting the shared messaging data and
	 * clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		resetClientSideMessaging();
		resetServiceErrors();
		super.afterRenderResponse();
	}

	/**
	 * @param attendanceDataUpdate
	 * @return true
	 */
	private boolean validateEnrolmentData(
			com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.updateattendancedata_wsd.updateAttendance attendanceDataUpdate) {
		if ((attendanceDataUpdate.isENROL_CONFIRMED()) && (attendanceDataUpdate.getENROL_RECEIVED_DATE() == null 
				|| attendanceDataUpdate.getENROL_RECEIVED_DATE().equalsIgnoreCase(""))) {
			this.createMessage("Attendance Data", "warning",
							"Please enter an enrolment attendance confirmation received date or uncheck the enrolment attendance confirmation received checkbox");
			return false;
		}
		if (!attendanceDataUpdate.isENROL_CONFIRMED() && attendanceDataUpdate.getENROL_RECEIVED_DATE() != null) {
			this.createMessage("Attendance Data", "warning",
							"Please check the enrolment attendance confirmation received checkbox or remove the enrolment attendance confirmation received date");
			return false;
		}

		return true;
	}

	/**
	 * @param attendanceDataUpdate
	 * @return true
	 */
	private boolean validateOngoingtData(
			com.webmethods.caf.is.wsclient.steps_ui_student.attendancedata.wsd.updateattendancedata_wsd.updateAttendance attendanceDataUpdate) {
		if ((attendanceDataUpdate.isONGOING_ATTENDANCE_CONFIRMED())	&& (attendanceDataUpdate.getATTEND_RECEIVED_DATE() == null 
				|| attendanceDataUpdate.getATTEND_RECEIVED_DATE().equalsIgnoreCase(""))) {
			this.createMessage("Attendance Data", "warning", 
					"Please enter ongoing attendance confirmation received data or uncheck the ongoing attendance confirmation received checkbox");
			return false;
		}
		if (!attendanceDataUpdate.isONGOING_ATTENDANCE_CONFIRMED() && attendanceDataUpdate.getATTEND_RECEIVED_DATE() != null) {
			this.createMessage("Attendance Data", "warning",
							"Please check the ongoing attendance confirmation received checkbox or remove the ongoing attendance confirmation received date");
			return false;
		}
		return true;
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
	 * 
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and
	 * sets the portlet flag to false
	 */
	private void resetClientSideMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * This method resets the error reporting outputs of the portlets web
	 * services
	 */
	private void resetServiceErrors() {
		this.getGetAttendanceDataInfo().getResult().setError_boolean("false");
		this.getGetAttendanceDataInfo().getResult().setError_text("");
		this.getUpdateAttendanceData().getResult().setError_boolean("false");
		this.getUpdateAttendanceData().getResult().setError_text("");
		this.getGetProcessedAttendanceDataRec().getResult().setError_boolean("false");
		this.getGetProcessedAttendanceDataRec().getResult().setError_text("");
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * This utility method returns if the current request is an asynchronous
	 * request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}
}