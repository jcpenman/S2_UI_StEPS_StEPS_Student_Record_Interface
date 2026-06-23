/**
 * 
 */
package com.webmethods.caf.sessionnavigation;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;


/**
 * @author Paddy
 *
 */

public class SessionNavigationDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.Boolean showSensitiveWarning;
	private java.lang.String stud_ref_no;
	private java.lang.String prevStudFullFilePath;
	private java.lang.Boolean generatePrevStudyReport = false;
	private com.webmethods.caf.sessionnavigation.SessionNavigation sessionNavigation = null;
	private com.webmethods.caf.sessionnavigation.SuspendButton suspendButton = null;
	private com.webmethods.caf.sessionnavigation.NavigationData navigationData = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.GetProblemCase_WSC getProblemCase = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getsuspendedsessions_wsd.GetSuspendedSess_WSC getSuspendedSess = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.SetSuspendSess_WSC setSuspendSess = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlatestsession_wsd.GetLatestSess_WSC getLatestSess = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlateststudcrseyear_wsd.GetLatestSCY_WSC getLatestSCY = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentsessions_wsd.GetStudentSess_WSC getStudentSess = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentcrseyears_wsd.GetStudentCrseYrs_WSC getStudentCrseYrs = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studSessProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studCrseYearsProvider = null;
	private java.lang.Boolean showDsaWarning;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SUSPENDBUTTON_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] NAVIGATIONDATA_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] STUDCRSEYEARSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{studCrseYearsProvider.rowVariable}", "studcrseyear"},
		{"#{studCrseYearsProvider.valueBinding}", "#{studcrseyear.stud_crse_year_id}"},
		{"#{studCrseYearsProvider.labelBinding}", "#{studcrseyear.inst_name} - #{studcrseyear.crse_name} - #{studcrseyear.crse_year}"},
		{"#{studCrseYearsProvider.array}", "#{SessionNavigationDefaultviewView.getStudentCrseYrs.result.studcrseyears}"},
	};
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkstudmatchescrseyear_wsd.ChkStudMatchesCrseYear_WSC checkStudMatchesCrseYear = null;
	private static final String[][] GETPROBLEMCASE_PROPERTY_BINDINGS = new String[][] {
		{"#{getProblemCase.authCredentials.requiresAuth}", "true"},
		{"#{getProblemCase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProblemCase.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProblemCase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:getProblemCase_WSD"},
	};
	private static final String[][] GETSTUDENTSESS_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentSess.authCredentials.requiresAuth}", "true"},
		{"#{getStudentSess.autoRefresh}", "false"},
		{"#{getStudentSess.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudentSess.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudentSess.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getStudentSessions_WSD"},
	};
	private static final String[][] CHECKSTUDMATCHESCRSEYEAR_PROPERTY_BINDINGS = new String[][] {
		{"#{checkStudMatchesCrseYear.authCredentials.requiresAuth}", "true"},
		{"#{checkStudMatchesCrseYear.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkStudMatchesCrseYear.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{checkStudMatchesCrseYear.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:checkStudMatchesCrseYear_WSD"},
	};
	private static final String[][] GETSUSPENDEDSESS_PROPERTY_BINDINGS = new String[][] {
		{"#{getSuspendedSess.authCredentials.requiresAuth}", "true"},
		{"#{getSuspendedSess.parameters.getSuspendedSessions.stud_ref_no_in}", "#{SessionNavigationDefaultviewView.sessionNavigation.stud_ref_no}"},
		{"#{getSuspendedSess.autoRefresh}", "false"},
		{"#{getSuspendedSess.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getSuspendedSess.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getSuspendedSessions_WSD"},
		{"#{getSuspendedSess.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] SETSUSPENDSESS_PROPERTY_BINDINGS = new String[][] {
		{"#{setSuspendSess.authCredentials.requiresAuth}", "true"},
		{"#{setSuspendSess.parameters.setSuspendSession.STUD_SESSION_ID}", "#{SessionNavigationDefaultviewView.sessionNavigation.stud_session_id}"},
		{"#{setSuspendSess.parameters.setSuspendSession.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setSuspendSess.autoRefresh}", "false"},
		{"#{setSuspendSess.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setSuspendSess.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:setSuspendSession_WSD"},
		{"#{setSuspendSess.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETSTUDENTCRSEYRS_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentCrseYrs.authCredentials.requiresAuth}", "true"},
		{"#{getStudentCrseYrs.parameters.getStudentCrseYears.db_in}", "#{SessionNavigationDefaultviewView.navigationData.chosenDatabase}"},
		{"#{getStudentCrseYrs.autoRefresh}", "false"},
		{"#{getStudentCrseYrs.parameters.getStudentCrseYears.stud_session_id_in}", "#{SessionNavigationDefaultviewView.navigationData.stud_session_id}"},
		{"#{getStudentCrseYrs.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudentCrseYrs.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getStudentCrseYears_WSD"},
		{"#{getStudentCrseYrs.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLATESTSCY_PROPERTY_BINDINGS = new String[][] {
		{"#{getLatestSCY.authCredentials.requiresAuth}", "true"},
		{"#{getLatestSCY.autoRefresh}", "false"},
		{"#{getLatestSCY.parameters.getLatestCrseYear.db_in}", "#{SessionNavigationDefaultviewView.navigationData.chosenDatabase}"},
		{"#{getLatestSCY.parameters.getLatestCrseYear.stud_session_id_in}", "#{SessionNavigationDefaultviewView.navigationData.stud_session_id}"},
		{"#{getLatestSCY.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLatestSCY.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getLatestStudCrseYear_WSD"},
		{"#{getLatestSCY.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] STUDSESSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{studSessProvider.rowVariable}", "studsession"},
		{"#{studSessProvider.valueBinding}", "#{studsession.stud_session_id}-#{studsession.db}-#{studsession.session_code}"},
		{"#{studSessProvider.labelBinding}", "#{studsession.session_code}-#{studsession.db}"},
		{"#{studSessProvider.array}", "#{SessionNavigationDefaultviewView.getStudentSess.result.studsessions}"},
	};
	private static final String[][] GETLATESTSESS_PROPERTY_BINDINGS = new String[][] {
		{"#{getLatestSess.authCredentials.requiresAuth}", "true"},
		{"#{getLatestSess.autoRefresh}", "false"},
		{"#{getLatestSess.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLatestSess.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLatestSess.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getLatestSession_WSD"},
		{"#{getLatestSess.parameters.getLatestSession.stud_ref_no_in}", "#{SessionNavigationDefaultviewView.sessionNavigation.stud_ref_no}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.GetDsaCorrespondence getDsaCorrespondence = null;
	private static final String[][] GETDSACORRESPONDENCE_PROPERTY_BINDINGS = new String[][] {
		{"#{getDsaCorrespondence.authCredentials.authenticationMethod}", "1"},
		{"#{getDsaCorrespondence.authCredentials.requiresAuth}", "true"},
		{"#{getDsaCorrespondence.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:WSD_getDSACorrespondence"},
		{"#{getDsaCorrespondence.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDsaCorrespondence.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.CreatePreviousStudyReport_WSC createPreviousStudyReport = null;
	private static final String[][] CREATEPREVIOUSSTUDYREPORT_PROPERTY_BINDINGS = new String[][] {
		{"#{createPreviousStudyReport.authCredentials.authenticationMethod}", "1"},
		{"#{createPreviousStudyReport.authCredentials.requiresAuth}", "true"},
		{"#{createPreviousStudyReport.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.PreviousStudyReport.WSD:createPreviousStudyReport_WSD"},
		{"#{createPreviousStudyReport.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createPreviousStudyReport.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{createPreviousStudyReport.parameters.createPreviousStudyReportInput.createPreviousStudyReportInput.studRefNo}", "#{SessionNavigationDefaultviewView.sessionNavigation.stud_ref_no}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.resetSensitiveWarningFlag();
		    this.resetDSAWarningFlag();
		    this.getNavigationData().release();
		    this.getSuspendButton().release();
		    this.checkForSensitiveCase();
		    this.checkForDSACorrespondence();
		} catch (Exception e) {
			error(e);
			log(e);
		}
	    return null;
	}

	public java.lang.Boolean getShowSensitiveWarning()  {
		
		return showSensitiveWarning;
	}

	public void setShowSensitiveWarning(java.lang.Boolean showSensitiveWarning)  {
		this.showSensitiveWarning = showSensitiveWarning;
	}

	public com.webmethods.caf.sessionnavigation.SessionNavigation getSessionNavigation()  {
		if (sessionNavigation == null) {
		    sessionNavigation = (com.webmethods.caf.sessionnavigation.SessionNavigation)resolveExpression("#{SessionNavigation}");
		}
		return sessionNavigation;
	}

	public com.webmethods.caf.sessionnavigation.SuspendButton getSuspendButton()  {
		if (suspendButton == null) {
		    suspendButton = (com.webmethods.caf.sessionnavigation.SuspendButton)resolveExpression("#{SuspendButton}");
		}
	
	    resolveDataBinding(SUSPENDBUTTON_PROPERTY_BINDINGS, suspendButton, "suspendButton", false, false);
		return suspendButton;
	}

	public com.webmethods.caf.sessionnavigation.NavigationData getNavigationData()  {
		if (navigationData == null) {
		    navigationData = (com.webmethods.caf.sessionnavigation.NavigationData)resolveExpression("#{NavigationData}");
		}
	
	    resolveDataBinding(NAVIGATIONDATA_PROPERTY_BINDINGS, navigationData, "navigationData", false, false);
		return navigationData;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.GetProblemCase_WSC getGetProblemCase()  {
		if (getProblemCase == null) {
		    getProblemCase = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.GetProblemCase_WSC)resolveExpression("#{GetProblemCase}");
		}
	
	    resolveDataBinding(GETPROBLEMCASE_PROPERTY_BINDINGS, getProblemCase, "getProblemCase", false, false);
		return getProblemCase;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getsuspendedsessions_wsd.GetSuspendedSess_WSC getGetSuspendedSess()  {
		if (getSuspendedSess == null) {
		    getSuspendedSess = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getsuspendedsessions_wsd.GetSuspendedSess_WSC)resolveExpression("#{GetSuspendedSess}");
		}
	
	    resolveDataBinding(GETSUSPENDEDSESS_PROPERTY_BINDINGS, getSuspendedSess, "getSuspendedSess", false, false);
		return getSuspendedSess;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.SetSuspendSess_WSC getSetSuspendSess()  {
		if (setSuspendSess == null) {
		    setSuspendSess = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.SetSuspendSess_WSC)resolveExpression("#{SetSuspendSess}");
		}
	
	    resolveDataBinding(SETSUSPENDSESS_PROPERTY_BINDINGS, setSuspendSess, "setSuspendSess", false, false);
		return setSuspendSess;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentsessions_wsd.GetStudentSess_WSC getGetStudentSess()  {
		if (getStudentSess == null) {
		    getStudentSess = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentsessions_wsd.GetStudentSess_WSC)resolveExpression("#{GetStudentSess}");
		}
	
	    resolveDataBinding(GETSTUDENTSESS_PROPERTY_BINDINGS, getStudentSess, "getStudentSess", false, false);
		return getStudentSess;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlatestsession_wsd.GetLatestSess_WSC getGetLatestSess()  {
		if (getLatestSess == null) {
		    getLatestSess = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlatestsession_wsd.GetLatestSess_WSC)resolveExpression("#{GetLatestSess}");
		}
	
	    resolveDataBinding(GETLATESTSESS_PROPERTY_BINDINGS, getLatestSess, "getLatestSess", false, false);
		return getLatestSess;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentcrseyears_wsd.GetStudentCrseYrs_WSC getGetStudentCrseYrs()  {
		if (getStudentCrseYrs == null) {
		    getStudentCrseYrs = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentcrseyears_wsd.GetStudentCrseYrs_WSC)resolveExpression("#{GetStudentCrseYrs}");
		}
	
	    resolveDataBinding(GETSTUDENTCRSEYRS_PROPERTY_BINDINGS, getStudentCrseYrs, "getStudentCrseYrs", false, false);
		return getStudentCrseYrs;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlateststudcrseyear_wsd.GetLatestSCY_WSC getGetLatestSCY()  {
		if (getLatestSCY == null) {
		    getLatestSCY = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlateststudcrseyear_wsd.GetLatestSCY_WSC)resolveExpression("#{GetLatestSCY}");
		}
	
	    resolveDataBinding(GETLATESTSCY_PROPERTY_BINDINGS, getLatestSCY, "getLatestSCY", false, false);
		return getLatestSCY;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkstudmatchescrseyear_wsd.ChkStudMatchesCrseYear_WSC getCheckStudMatchesCrseYear()  {
		if (checkStudMatchesCrseYear == null) {
		    checkStudMatchesCrseYear = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkstudmatchescrseyear_wsd.ChkStudMatchesCrseYear_WSC)resolveExpression("#{CheckStudMatchesCrseYear}");
		}
	
	    resolveDataBinding(CHECKSTUDMATCHESCRSEYEAR_PROPERTY_BINDINGS, checkStudMatchesCrseYear, "checkStudMatchesCrseYear", false, false);
		return checkStudMatchesCrseYear;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudSessProvider()  {
		if (studSessProvider == null) {
		    studSessProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{StudSessProvider}");
		}
	
	    resolveDataBinding(STUDSESSPROVIDER_PROPERTY_BINDINGS, studSessProvider, "studSessProvider", false, false);
		return studSessProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudCrseYearsProvider()  {
		if (studCrseYearsProvider == null) {
		    studCrseYearsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{StudCrseYearsProvider}");
		}
	
	    resolveDataBinding(STUDCRSEYEARSPROVIDER_PROPERTY_BINDINGS, studCrseYearsProvider, "studCrseYearsProvider", false, false);
		return studCrseYearsProvider;
	}

	public String changeSession() {
		try {
			this.getNavigationData().tokeniseSessionDDValue();						
			this.getGetStudentCrseYrs().refresh();
			this.getGetLatestSCY().refresh();
			this.getNavigationData().setStud_crse_year_id(this.getGetLatestSCY().getResult().getStud_crse_year_id_out());
			this.getNavigationData().setIsPortletNavigationRefreshRequired(true);
		} catch (Exception e) {
			log(e);
		}
		
		return null;
	}

	public String changeCrseYear() {
		this.getNavigationData().setIsPortletNavigationRefreshRequired(true);
	    
		return null;
	}

	public String toggleSuspend() {
		if(this.isCurrentSessionSuspended()) {
	    	this.getSetSuspendSess().getParameters().getSetSuspendSession().setSESSION_SUSPEND("N");
	    } else {
	    	this.getSetSuspendSess().getParameters().getSetSuspendSession().setSESSION_SUSPEND("Y");
	    }
	    this.getSetSuspendSess().refresh();
	    
		return null;
	}

	public String resetSensitiveWarningFlag() {
	    this.setShowSensitiveWarning(false);
	    
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			if(this.checkIsPageEntry()) {
				this.resetPortletData();
			}
			this.refreshResultSets();	
			this.checkSessionDropDownValue();	// This sets the navigation data object values 	
			this.checkStudCrseYearId();			
			this.updatePreferences(); 			// This sets the session navigation object values to navigation object values
			this.checkSuspendedSessions();
			this.updateSuspendButton();
			
		} catch (Exception e) {
			log(e);
		}
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getNavigationData().setIsPortletNavigationRefreshRequired(false);				
	}

	private boolean checkIsPageEntry() throws Exception {
		String source = ""; 
		IContext context = null;
		try {
			context = ContextFactory.acquireContext(false);
			source = (String) context.getAttribute("sourcesn", IContext.SCOPE_SESSION); // Defect 327
			
			// If source is null then check if request originated from business console
			source = (source == null || source.isEmpty() ? this.getSessionNavigation().getBusConsole() : source); 

		} catch (PortalException e) {
			log("Portal Exception: " + e);
		}
		if(source != null || "".equalsIgnoreCase(source)) {
			if(source.length() > 1) {
				context.setAttribute("sourcesn", "", IContext.SCOPE_SESSION);
				this.getSessionNavigation().setBusConsole(""); // Reset the business console preference
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @throws Exception
	 */
	private void resetPortletData() throws Exception {
		this.getNavigationData().release();
		this.updatePreferences();
		this.getGetLatestSess().refresh();
		this.getNavigationData().setSessionDDValue(this.getGetLatestSess().getResult().getStud_session_id_db_out());
		this.getNavigationData().tokeniseSessionDDValue();
	}

	private void refreshResultSets() {
		try {
			this.getGetStudentSess().getParameters().getGetStudentSessions().setStud_ref_no_in(this.getSessionNavigation().getStud_ref_no());
			this.getGetLatestSess().getParameters().getGetLatestSession().setStud_ref_no_in(this.getSessionNavigation().getStud_ref_no());
		} catch (Exception e) {
			log(e);
		}
		
		this.getGetLatestSess().refresh();
		this.getGetStudentSess().refresh();
		this.checkBindingsPopulated();
		this.getGetLatestSCY().refresh();
		this.getGetStudentCrseYrs().refresh();
		try {
			this.getSessionNavigation().setStud_crse_year_id(this.getGetLatestSCY().getResult().getStud_crse_year_id_out());

		} catch (Exception e) {
			log(e);
		}
	}

	private void checkBindingsPopulated() {
		try {
			boolean isRequiredBindingsEmpty = ("".equalsIgnoreCase(this.getNavigationData().getChosenDatabase())
												|| this.getNavigationData().getChosenDatabase() == null
												|| this.getSessionNavigation().getStud_session_id() == null
												|| "".equalsIgnoreCase(this.getSessionNavigation().getStud_session_id())
												|| this.getSessionNavigation().getStud_crse_year_id() == null
												|| "".equalsIgnoreCase(this.getSessionNavigation().getStud_crse_year_id()));
						
			if (isRequiredBindingsEmpty) {
				/* StringTokenizer is legacy code to be replaced with string split - defect 510
				StringTokenizer st = new StringTokenizer(this.getGetLatestSess().getResult().getStud_session_id_db_out(), "-");
				String ss_id = st.nextToken();
				String db = st.nextToken();
				*/
					
				String ss_id = "", db = "";
				String[] result = this.getGetLatestSess().getResult().getStud_session_id_db_out().split("-");
				// Check for correct length of result (should be 3 but we only require 2) to prevent null pointers - see defect 510
				if (result.length > 2){
					ss_id = result[0];
					db = result[1];
					this.getGetLatestSCY().getParameters().getGetLatestCrseYear().setStud_session_id_in(ss_id);
					this.getGetLatestSCY().getParameters().getGetLatestCrseYear().setDb_in(db);
					this.getGetStudentCrseYrs().getParameters().getGetStudentCrseYears().setStud_session_id_in(ss_id);
					this.getGetStudentCrseYrs().getParameters().getGetStudentCrseYears().setDb_in(db);
				}
			}
		} catch (Exception e) {
			log(e);
		}
	}
	
	/*
	 * checkSessionDropDownValue()
	 * 
	 * Checks the session drop down values. Sets up the navigation data. 
	 * Changed to prevent a previous students session details being displayed instead of the current student. 
	 * Defect fix for defect 61 - ghosting issue.
	 * 
	 * J Wynne 28th April 2014
	 * 
	 */
	
	private void checkSessionDropDownValue() {
	
		if(this.getNavigationData().getSessionDDValue() == null || this.getNavigationData().getSessionDDValue().equalsIgnoreCase("")) {
			this.getNavigationData().setSessionDDValue(this.getGetLatestSess().getResult().getStud_session_id_db_out());			
		} else {
			//  Check the wired stud_ref_no matches the stud_crse_year_id. If not update to latest session. Ghosting fix. 
			try {											
				this.getCheckStudMatchesCrseYear().getParameters().getCheckStudMatchesCrseYear().setStud_ref_no_in(this.getSessionNavigation().getStud_ref_no());
				this.getCheckStudMatchesCrseYear().getParameters().getCheckStudMatchesCrseYear().setStud_crse_year_id_in(this.getSessionNavigation().getStud_crse_year_id());
				this.getCheckStudMatchesCrseYear().refresh();
								
				if (this.getCheckStudMatchesCrseYear().getResult().getStud_correct_out().equalsIgnoreCase("false")){
			 		this.getNavigationData().setSessionDDValue(this.getGetLatestSess().getResult().getStud_session_id_db_out());					
				}  				
			} catch (Exception e) {
				log(e);				
			}
		}			
		this.getNavigationData().tokeniseSessionDDValue();	
	}

	private void checkStudCrseYearId() throws Exception {
		com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentcrseyears_wsd.getStudentCrseYears p_scys = this.getGetStudentCrseYrs().getParameters().getGetStudentCrseYears();
		com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlateststudcrseyear_wsd.getLatestCrseYear p_lscy = this.getGetLatestSCY().getParameters().getGetLatestCrseYear(); 
		com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getlateststudcrseyear_wsd.getLatestCrseYearResponse r_lscy = this.getGetLatestSCY().getResult(); 
		if(this.getNavigationData().getStud_crse_year_id() == null || this.getNavigationData().getStud_crse_year_id().equalsIgnoreCase("")) {
			
			p_scys.setStud_session_id_in(this.getNavigationData().getStud_session_id());
			p_scys.setDb_in(this.getNavigationData().getChosenDatabase());
			p_lscy.setStud_session_id_in(this.getNavigationData().getStud_session_id());
			p_lscy.setDb_in(this.getNavigationData().getChosenDatabase());
			this.getNavigationData().setStud_crse_year_id(r_lscy.getStud_crse_year_id_out());
			this.refreshResultSets();
		} else {
			this.refreshResultSets();
		}
	}

	private void checkSuspendedSessions() {
		if(this.isCurrentSessionSuspended()) {
			this.getSuspendButton().suspended();
		} else {
			this.getSuspendButton().unsuspended();
		}
	}

	/**
	 * @throws Exception
	 */
	private void checkForSensitiveCase() throws Exception {
		this.getGetProblemCase().getParameters().getGetProblemCase().setStud_ref_no_in(this.getSessionNavigation().getStud_ref_no());
		this.getGetProblemCase().refresh();
		if(this.getGetProblemCase().getResult().isProblem_case_out()) {
			this.setShowSensitiveWarning(true);
		}
	}

	private void updatePreferences() throws Exception {
		
		this.getSessionNavigation().setChosenDB(this.getNavigationData().getChosenDatabase());
		this.getSessionNavigation().setStud_session_id(this.getNavigationData().getStud_session_id());
		this.getSessionNavigation().setStud_crse_year_id(this.getNavigationData().getStud_crse_year_id());
		this.getSessionNavigation().setChosenSession(this.getNavigationData().getSessionCode());
		
		IContext iContext = null;
		try {
			iContext = com.webmethods.portal.bizPolicy.impl.ContextFactory.acquireContext(true);
			iContext.setAttribute("studSessionID",this.getSessionNavigation().getStud_session_id(), IContext.SCOPE_SESSION);
		} catch (PortalException e) {
			log(e);
		}
	}

	private void updateSuspendButton() throws Exception {
		if(this.getSessionNavigation().getChosenDB().equalsIgnoreCase("S")) {
			if (this.getSessionNavigation().getEditMode().equalsIgnoreCase("true")) {
				this.getSuspendButton().setIsRendered(true);
			} else {
				this.getSuspendButton().setIsRendered(false);
			}
		} else {
			this.getSuspendButton().setIsRendered(false);
		}
	}

	private boolean isCurrentSessionSuspended() {
		boolean isSuspended = false;
		try {
			this.getGetSuspendedSess().refresh();
			com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getsuspendedsessions_wsd.SuspendedSession[] ss = this.getGetSuspendedSess().getResult().getSuspendedSessions();
			if (ss != null && ss.length>0) {
				for (int i = 0; i < ss.length; i++) {
					
					//log("SESSION DATA______"+ss[i].toString());
					if (ss[i]!=null && this.getNavigationData().getChosenDatabase() != null
							&& this.getNavigationData().getChosenDatabase().equalsIgnoreCase("S")
							&& this.getSessionNavigation().getStud_session_id() != null
							&& this.getSessionNavigation().getStud_session_id().equalsIgnoreCase(ss[i].getSTUD_SESSION_ID())) {
						isSuspended = true;
					}
				}
			}
		} catch (Exception e) {
			log(e);
		}
		return isSuspended;
	}
	
	//added for DSA EDOCs change COS 2024

	public java.lang.Boolean getShowDsaWarning()  {
		
		return showDsaWarning;
	}

	public void setShowDsaWarning(java.lang.Boolean showDsaWarning)  {
		this.showDsaWarning = showDsaWarning;
	}
	

	private void checkForDSACorrespondence() throws Exception {
		this.getGetDsaCorrespondence().getParameters().getFs_getdsacorrespondanceinput().setStudRefNo(this.getSessionNavigation().getStud_ref_no());
		this.getDsaCorrespondence.refresh();
		if(this.getGetDsaCorrespondence().getResult().getShowDSACorrespondenceWarning().equalsIgnoreCase("true")) {
			this.setShowDsaWarning(true);
		}
	}

	public void resetDSAWarningFlag() {
		this.setShowDsaWarning(false);
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.GetDsaCorrespondence getGetDsaCorrespondence()  {
		if (getDsaCorrespondence == null) {
		    getDsaCorrespondence = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.GetDsaCorrespondence)resolveExpression("#{getDsaCorrespondence}");
		}
	
	    resolveDataBinding(GETDSACORRESPONDENCE_PROPERTY_BINDINGS, getDsaCorrespondence, "getDsaCorrespondence", false, false);
		return getDsaCorrespondence;
	}

	public java.lang.String getPrevStudFullFilePath() {
		return prevStudFullFilePath;
	}

	public void setPrevStudFullFilePath(java.lang.String prevStudFullFilePath) {
		this.prevStudFullFilePath = prevStudFullFilePath;
	}

	/**
	 * Action Event Handler for the control with id='createPreviousStudyReportButton'
	 */
	public String createPreviousStudyReportButton_action() {
		this.setGeneratePrevStudyReport(true);
		this.getCreatePreviousStudyReport().refresh();
		this.setPrevStudFullFilePath(this.getCreatePreviousStudyReport().getResult().getCreatePreviousStudyReportOutput().getPrevStudyReportLocation());
	    return null;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.CreatePreviousStudyReport_WSC getCreatePreviousStudyReport()  {
		if (createPreviousStudyReport == null) {
		    createPreviousStudyReport = (com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.CreatePreviousStudyReport_WSC)resolveExpression("#{CreatePreviousStudyReport}");
		}
	
	    resolveDataBinding(CREATEPREVIOUSSTUDYREPORT_PROPERTY_BINDINGS, createPreviousStudyReport, "createPreviousStudyReport", false, false);
		return createPreviousStudyReport;
	}

	public java.lang.Boolean getGeneratePrevStudyReport() {
		return generatePrevStudyReport;
	}

	public void setGeneratePrevStudyReport(java.lang.Boolean generatePrevStudyReport) {
		this.generatePrevStudyReport = generatePrevStudyReport;
	}
	
	
}