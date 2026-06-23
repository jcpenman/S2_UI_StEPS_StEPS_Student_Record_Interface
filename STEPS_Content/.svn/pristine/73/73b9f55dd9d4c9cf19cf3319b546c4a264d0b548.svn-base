package com.webmethods.caf.coursedetails;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 * 
 */

@ManagedBean(name = "CourseDetailsDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "CourseDetails/default", beanType = BeanType.PAGE)
public class CourseDetailsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version
	 * .html> details. </a>
	 * 
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.coursedetails.CourseDetails courseDetails = null;
	private java.lang.String stud_crse_year_id;
	private java.lang.String originalWithdrawalDate;
	private java.lang.String originalAwardEndReason;
	private java.lang.Boolean originalLeaveOfAbsenceCheckboxValue = false;
	private java.lang.String originalLeaveOfAbsenceReturnDate;
	private com.webmethods.caf.coursedetails.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.coursedetails.Validation validation = null;
	private com.webmethods.caf.coursedetails.Transaction transaction = null;
	private com.webmethods.caf.coursedetails.SkillsDevelopmentScotland skillsDevelopmentScotland = null;
	private com.webmethods.caf.coursedetails.StudentType studentType = null;
	private com.webmethods.caf.coursedetails.Suspend suspend = null;
	private com.webmethods.caf.coursedetails.Course course = null;
	private com.webmethods.caf.coursedetails.TermDates termDates = null;
	private com.webmethods.caf.coursedetails.Refusal refusal = null;
	private com.webmethods.caf.coursedetails.BursaryDeductions bursaryDeductions = null;
	private com.webmethods.caf.coursedetails.SlcData slcData = null;
	private com.webmethods.caf.coursedetails.CourseChangeDetails courseChangeDetails = null;
	private com.webmethods.caf.coursedetails.CourseDetailsPrimaryKeys courseDetailsPrimaryKeys = null;
	private com.webmethods.caf.coursedetails.CourseDetailsFlags courseDetailsFlags = null;
	private transient com.webmethods.caf.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.GetStudyAbroadInfo1_WSC getStudyAbroadInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getAvailableSessions = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.StudType_WSC determineStudTypeWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursedetailsmenuinfo_wsd.Menu_WSC getCourseDetailsMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.ValidateCourse_WSC validateCourseDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.InsertCourseDets_WSC insertCourseDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.GetCCInstDD_WSC getCourseChangeInstDD = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.GetCCCrseDD_WSC getCourseChangeCrseDD = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider casestatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider institutionDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider zrefusalDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dearingDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availableSessionsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseChangeInstDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseChangeCrseDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider paymentRouteDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider awardEndReasonDDProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider termDatesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] TRANSACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] VALIDATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] COURSEDETAILSPRIMARYKEYS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] COURSEDETAILSFLAGS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SKILLSDEVELOPMENTSCOTLAND_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTTYPE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SUSPEND_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] COURSE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] TERMDATES_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] REFUSAL_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SLCDATA_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] BURSARYDEDUCTIONS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] COURSECHANGEDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{availableSessionsProvider.rowVariable}", "availableSession" },
			{ "#{availableSessionsProvider.valueBinding}", "#{availableSession.value}" }, { "#{availableSessionsProvider.labelBinding}", "#{availableSession.label}" },
			{ "#{availableSessionsProvider.array}", "#{CourseDetailsDefaultviewView.getAvailableSessions.result.availableSessions}" }, };
	private static final String[][] TERMDATESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{TermDatesProvider.rowType}", "com.webmethods.caf.coursedetails.Term" },
			{ "#{TermDatesProvider.rowVariable}", "term" }, { "#{TermDatesProvider.list}", "#{CourseDetailsDefaultviewView.termDates.terms}" }, };
	private static final String[][] CASESTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{casestatusDDProvider.rowVariable}", "casestatusDD" },
			{ "#{casestatusDDProvider.valueBinding}", "#{casestatusDD.value}" }, { "#{casestatusDDProvider.labelBinding}", "#{casestatusDD.label}" },
			{ "#{casestatusDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.casestatusDD}" }, };
	private static final String[][] COURSEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{courseDDProvider.rowVariable}", "courseDD" },
			{ "#{courseDDProvider.valueBinding}", "#{courseDD.value}" }, { "#{courseDDProvider.labelBinding}", "#{courseDD.label}" },
			{ "#{courseDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.courseDD}" }, };
	private static final String[][] INSTITUTIONDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{institutionDDProvider.rowVariable}", "institutionDD" },
			{ "#{institutionDDProvider.valueBinding}", "#{institutionDD.value}" }, { "#{institutionDDProvider.labelBinding}", "#{institutionDD.label}" },
			{ "#{institutionDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.institutionDD}" }, };
			
	private static final String[][] ZREFUSALDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{zrefusalDDProvider.rowVariable}", "zrefusalDD" },
			{ "#{zrefusalDDProvider.valueBinding}", "#{zrefusalDD.value}" }, { "#{zrefusalDDProvider.labelBinding}", "#{zrefusalDD.label}" },
			{ "#{zrefusalDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.zrefusalDD}" }, };

			
			
	private static final String[][] DEARINGDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dearingDDProvider.rowVariable}", "dearingDD" },
			{ "#{dearingDDProvider.valueBinding}", "#{dearingDD.value}" }, { "#{dearingDDProvider.labelBinding}", "#{dearingDD.label}" },
			{ "#{dearingDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.dearingDD}" }, };
			
	private static final String[][] PAYMENTROUTEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{paymentRouteDDProvider.rowVariable}", "paymentRouteDD" },
			{ "#{paymentRouteDDProvider.valueBinding}", "#{paymentRouteDD.value}" }, { "#{paymentRouteDDProvider.labelBinding}", "#{paymentRouteDD.label}" },
			{ "#{paymentRouteDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.paymentRouteDD}" }, };
			
			
	private static final String[][] COURSECHANGEINSTDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{courseChangeInstDDProvider.rowVariable}", "institutionDD" },
			{ "#{courseChangeInstDDProvider.valueBinding}", "#{institutionDD.value}" }, { "#{courseChangeInstDDProvider.labelBinding}", "#{institutionDD.label}" },
			{ "#{courseChangeInstDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseChangeInstDD.result.institutionDD}" }, };
	private static final String[][] COURSECHANGECRSEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{courseChangeCrseDDProvider.rowVariable}", "courseDD" },
			{ "#{courseChangeCrseDDProvider.valueBinding}", "#{courseDD.value}" }, { "#{courseChangeCrseDDProvider.labelBinding}", "#{courseDD.label}" },
			{ "#{courseChangeCrseDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseChangeCrseDD.result.courseDD}" }, };
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.list}", "#{CourseDetailsDefaultviewView.validation.validationMessages}" }, };
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.GetCmCrseDets_WSC getCompleteCourseDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setcoursedetails_wsd.SetCourseDetails_WSC setCourseDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.GetBenefactorIncomeInfo_WSC getBenefactorIncomeInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.GetStudentProvStatus3_WSC getStudentProvStatus3 = null;
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] DETERMINESTUDTYPEWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{determineStudTypeWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{determineStudTypeWrapper.parameters.determineStudTypeWrapper.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{determineStudTypeWrapper.autoRefresh}", "false" },
			{ "#{determineStudTypeWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:determineStudTypeWrapper_WSD" },
			{ "#{determineStudTypeWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{determineStudTypeWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETAVAILABLESESSIONS_PROPERTY_BINDINGS = new String[][] { { "#{getAvailableSessions.authCredentials.requiresAuth}", "true" },
			{ "#{getAvailableSessions.autoRefresh}", "false" },
			{ "#{getAvailableSessions.parameters.getAvailableSessions.stud_ref_no_in}", "#{CourseDetailsDefaultviewView.courseDetailsPrimaryKeys.stud_ref_no}" },
			{ "#{getAvailableSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getAvailableSessions_WSD" },
			{ "#{getAvailableSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAvailableSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETBENEFACTORINCOMEINFO_PROPERTY_BINDINGS = new String[][] { { "#{getBenefactorIncomeInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getBenefactorIncomeInfo.parameters.getBenefactorIncomeInfo.studSessionId}", "#{CourseDetailsDefaultviewView.courseDetailsPrimaryKeys.stud_session_id}" },
			{ "#{getBenefactorIncomeInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getBenefactorIncomeInfo_WSD" },
			{ "#{getBenefactorIncomeInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getBenefactorIncomeInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETCOMPLETECOURSEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getCompleteCourseDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getCompleteCourseDetails.parameters.getCompleteCourseDetails.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{getCompleteCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getCompleteCourseDetails_WSD" },
			{ "#{getCompleteCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCompleteCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETCOURSECHANGECRSEDD_PROPERTY_BINDINGS = new String[][] { { "#{getCourseChangeCrseDD.authCredentials.requiresAuth}", "true" },
			{ "#{getCourseChangeCrseDD.parameters.getCourseChangeCrseDD.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{getCourseChangeCrseDD.parameters.getCourseChangeCrseDD.new_inst_code_in}", "#{CourseDetailsDefaultviewView.courseChangeDetails.institutionCode}" },
			{ "#{getCourseChangeCrseDD.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getCourseChangeCrseDD_WSD" },
			{ "#{getCourseChangeCrseDD.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCourseChangeCrseDD.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETCOURSECHANGEINSTDD_PROPERTY_BINDINGS = new String[][] { { "#{getCourseChangeInstDD.authCredentials.requiresAuth}", "true" },
			{ "#{getCourseChangeInstDD.parameters.getCourseChangeInstDD.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{getCourseChangeInstDD.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getCourseChangeInstDD_WSD" },
			{ "#{getCourseChangeInstDD.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCourseChangeInstDD.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETCOURSEDETAILSMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getCourseDetailsMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getCourseDetailsMenuInfo.parameters.getCourseDetailsMenuInfo.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{getCourseDetailsMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getCourseDetailsMenuInfo_WSD" },
			{ "#{getCourseDetailsMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCourseDetailsMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{getStudCrseYearPkeys.autoRefresh}", "false" },
			{ "#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD" },
			{ "#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDENTPROVSTATUS3_PROPERTY_BINDINGS = new String[][] { { "#{getStudentProvStatus3.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentProvStatus3.parameters.getStudentProvStatus.stud_crse_year_id}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{getStudentProvStatus3.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getStudentProvStatus_WSD" },
			{ "#{getStudentProvStatus3.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentProvStatus3.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] INSERTCOURSEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{insertCourseDetails.authCredentials.requiresAuth}", "true" },
			{ "#{insertCourseDetails.parameters.insertCourseDetails.current_stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{insertCourseDetails.parameters.insertCourseDetails.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:insertCourseDetails_WSD" },
			{ "#{insertCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] SETCOURSEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setCourseDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setCourseDetails.parameters.setCourseDetails.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setCourseDetails.parameters.setCourseDetails.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{setCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:setCourseDetails_WSD" },
			{ "#{setCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATECOURSEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{validateCourseDetails.authCredentials.requiresAuth}", "true" },
			{ "#{validateCourseDetails.parameters.validateCourseDetails.studCrseYearId}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" },
			{ "#{validateCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:validateCourseDetails_WSD" },
			{ "#{validateCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDYABROADINFO_PROPERTY_BINDINGS = new String[][] { { "#{getStudyAbroadInfo.authCredentials.authenticationMethod}", "1" },
			{ "#{getStudyAbroadInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getStudyAbroadInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudyAbroad.WSD:getStudyAbroadInfo_WSD" },
			{ "#{getStudyAbroadInfo.parameters.getStudyAbroadInfo.stud_crse_year_id_in}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}" }, };
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.GetRWAMLOA_WSC getRWAMLOA = null;
	private static final String[][] GETRWAMLOA_PROPERTY_BINDINGS = new String[][] {
		{"#{getRWAMLOA.authCredentials.authenticationMethod}", "1"},
		{"#{getRWAMLOA.authCredentials.requiresAuth}", "true"},
		{"#{getRWAMLOA.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getRWAMLOA_WSD"},
		{"#{getRWAMLOA.autoRefresh}", "false"},
		{"#{getRWAMLOA.parameters.getRWAMLOA.stud_crse_year_id}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}"},
		{"#{getRWAMLOA.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getRWAMLOA.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setrwamloa_wsd.SetRWAMLOA_WSC setRWAMLOA = null;
	private static final String[][] SETRWAMLOA_PROPERTY_BINDINGS = new String[][] {
		{"#{setRWAMLOA.authCredentials.authenticationMethod}", "1"},
		{"#{setRWAMLOA.authCredentials.requiresAuth}", "true"},
		{"#{setRWAMLOA.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:setRWAMLOA_WSD"},
		{"#{setRWAMLOA.autoRefresh}", "false"},
		{"#{setRWAMLOA.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setRWAMLOA.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setRWAMLOA.parameters.setRWAMLOA.stud_crse_year_id}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}"},
	};
	private transient caf.war.STEPS_UI_CourseDetails.RwaMloa rwaMloa = null;
	private static final String[][] RWAMLOA_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.GetInterruptionToStudy getInterruptionToStudy = null;
	private java.lang.Boolean isInterruptionToStudy = false;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getshortfallanddate_wsd.GetShortfallFlagAndDate getShortfallFlagAndDate = null;
	private static final String[][] GETSHORTFALLFLAGANDDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{getShortfallFlagAndDate.authCredentials.authenticationMethod}", "1"},
		{"#{getShortfallFlagAndDate.authCredentials.requiresAuth}", "true"},
		{"#{getShortfallFlagAndDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getShortfallAndDate_WSD"},
		{"#{getShortfallFlagAndDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getShortfallFlagAndDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getShortfallFlagAndDate.parameters.getShortfallFlagAndDate.getShortfallFlagAndDate.studRefNo}", "#{CourseDetailsDefaultviewView.courseDetailsPrimaryKeys.stud_ref_no}"},
	};
	private java.lang.String shortfallDate; 	
	private java.lang.Boolean shortfallIndicator = false;
	private java.lang.String schemeType;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setinterruptiontostudy_wsd.SetInterruptionToStudy setInterruptionToStudy = null;
	private java.lang.String sessionCodeStr;
	private static final String[][] SETINTERRUPTIONTOSTUDY_PROPERTY_BINDINGS = new String[][] {
		{"#{setInterruptionToStudy.authCredentials.authenticationMethod}", "1"},
		{"#{setInterruptionToStudy.authCredentials.requiresAuth}", "true"},
		{"#{setInterruptionToStudy.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:setInterruptionToStudy_WSD"},
		{"#{setInterruptionToStudy.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setInterruptionToStudy.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setInterruptionToStudy.parameters.setInterruptionToStudy.setInterruptionToStudy.studRefNo}", "#{CourseDetailsDefaultviewView.courseDetailsPrimaryKeys.stud_ref_no}"},
		{"#{setInterruptionToStudy.parameters.setInterruptionToStudy.setInterruptionToStudy.interruptionToStudy}", "#{CourseDetailsDefaultviewView.isInterruptionToStudy}"},
		{"#{setInterruptionToStudy.parameters.setInterruptionToStudy.setInterruptionToStudy.sessionCode}", "#{CourseDetailsDefaultviewView.sessionCodeStr}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setshortfallanddate_wsd.SetShortfallAndDate setShortfallAndDate = null;
	private static final String[][] GETINTERRUPTIONTOSTUDY_PROPERTY_BINDINGS = new String[][] {
		{"#{getInterruptionToStudy.authCredentials.authenticationMethod}", "1"},
		{"#{getInterruptionToStudy.authCredentials.requiresAuth}", "true"},
		{"#{getInterruptionToStudy.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInterruptionToStudy.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getInterruptionToStudy.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getInterruptionToStudy_WSD"},
		{"#{getInterruptionToStudy.parameters.getInterruptionToStudy.getInterruptionToStudy.studRefNo}", "#{CourseDetailsDefaultviewView.courseDetailsPrimaryKeys.stud_ref_no}"},
	};
	private static final String[][] SETSHORTFALLANDDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{setShortfallAndDate.authCredentials.authenticationMethod}", "1"},
		{"#{setShortfallAndDate.authCredentials.requiresAuth}", "true"},
		{"#{setShortfallAndDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:setShortfallAndDate_WSD"},
		{"#{setShortfallAndDate.parameters.setShortfallAndDate.setShortfallAndDate.studRefNo}", "#{CourseDetailsDefaultviewView.courseDetailsPrimaryKeys.stud_ref_no}"},
		{"#{setShortfallAndDate.parameters.setShortfallAndDate.setShortfallAndDate.shortfallDate}", "#{CourseDetailsDefaultviewView.shortfallDate}"},
		{"#{setShortfallAndDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setShortfallAndDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setShortfallAndDate.parameters.setShortfallAndDate.setShortfallAndDate.shortfallIndicator}", "#{CourseDetailsDefaultviewView.shortfallIndicator}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider awardEndDDProvider = null;
	private static final String[][] AWARDENDDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{awardEndDDProvider.rowVariable}", "awardEndDD"},
		{"#{awardEndDDProvider.valueBinding}", "#{awardEndDD.value}"},
		{"#{awardEndDDProvider.labelBinding}", "#{awardEndDD.label}"},
		{"#{awardEndDDProvider.array}", "#{CourseDetailsDefaultviewView.getCourseDetailsMenuInfo.result.awardEndDD}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.resetSharedMessaging();
			this.resetManagedBeans();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.coursedetails.CourseDetails getCourseDetails() {
		if (courseDetails == null) {
			courseDetails = (com.webmethods.caf.coursedetails.CourseDetails) resolveExpression("#{CourseDetails}");
		}
		return courseDetails;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public com.webmethods.caf.coursedetails.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.coursedetails.ClientSideError) resolveExpression("#{clientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.coursedetails.Validation getValidation() {
		if (validation == null) {
			validation = new com.webmethods.caf.coursedetails.Validation();
		}

		resolveDataBinding(VALIDATION_PROPERTY_BINDINGS, validation, "validation", false, false);
		return validation;
	}

	public com.webmethods.caf.coursedetails.Transaction getTransaction() {
		if (transaction == null) {
			transaction = new com.webmethods.caf.coursedetails.Transaction();
		}

		resolveDataBinding(TRANSACTION_PROPERTY_BINDINGS, transaction, "transaction", false, false);
		return transaction;
	}

	public com.webmethods.caf.coursedetails.CourseDetailsPrimaryKeys getCourseDetailsPrimaryKeys() {
		if (courseDetailsPrimaryKeys == null) {
			courseDetailsPrimaryKeys = (com.webmethods.caf.coursedetails.CourseDetailsPrimaryKeys) resolveExpression("#{CourseDetailsPrimaryKeys}");
		}

		resolveDataBinding(COURSEDETAILSPRIMARYKEYS_PROPERTY_BINDINGS, courseDetailsPrimaryKeys, "courseDetailsPrimaryKeys", false, false);
		return courseDetailsPrimaryKeys;
	}

	public com.webmethods.caf.coursedetails.CourseDetailsFlags getCourseDetailsFlags() {
		if (courseDetailsFlags == null) {
			courseDetailsFlags = (com.webmethods.caf.coursedetails.CourseDetailsFlags) resolveExpression("#{CourseDetailsFlags}");
		}

		resolveDataBinding(COURSEDETAILSFLAGS_PROPERTY_BINDINGS, courseDetailsFlags, "courseDetailsFlags", false, false);
		return courseDetailsFlags;
	}

	public com.webmethods.caf.coursedetails.SkillsDevelopmentScotland getSkillsDevelopmentScotland() {
		if (skillsDevelopmentScotland == null) {
			skillsDevelopmentScotland = (com.webmethods.caf.coursedetails.SkillsDevelopmentScotland) resolveExpression("#{SkillsDevelopmentScotland}");
		}

		resolveDataBinding(SKILLSDEVELOPMENTSCOTLAND_PROPERTY_BINDINGS, skillsDevelopmentScotland, "skillsDevelopmentScotland", false, false);
		return skillsDevelopmentScotland;
	}

	public com.webmethods.caf.coursedetails.StudentType getStudentType() {
		if (studentType == null) {
			studentType = (com.webmethods.caf.coursedetails.StudentType) resolveExpression("#{StudentType}");
		}

		resolveDataBinding(STUDENTTYPE_PROPERTY_BINDINGS, studentType, "studentType", false, false);
		return studentType;
	}

	public com.webmethods.caf.coursedetails.Suspend getSuspend() {
		if (suspend == null) {
			suspend = (com.webmethods.caf.coursedetails.Suspend) resolveExpression("#{Suspend}");
		}

		resolveDataBinding(SUSPEND_PROPERTY_BINDINGS, suspend, "suspend", false, false);
		return suspend;
	}

	public com.webmethods.caf.coursedetails.Course getCourse() {
		if (course == null) {
			course = (com.webmethods.caf.coursedetails.Course) resolveExpression("#{Course}");
		}

		resolveDataBinding(COURSE_PROPERTY_BINDINGS, course, "course", false, false);
		return course;
	}

	public com.webmethods.caf.coursedetails.TermDates getTermDates() {
		if (termDates == null) {
			termDates = (com.webmethods.caf.coursedetails.TermDates) resolveExpression("#{TermDates}");
		}

		resolveDataBinding(TERMDATES_PROPERTY_BINDINGS, termDates, "termDates", false, false);
		return termDates;
	}

	public com.webmethods.caf.coursedetails.Refusal getRefusal() {
		if (refusal == null) {
			refusal = (com.webmethods.caf.coursedetails.Refusal) resolveExpression("#{Refusal}");
		}

		resolveDataBinding(REFUSAL_PROPERTY_BINDINGS, refusal, "refusal", false, false);
		return refusal;
	}

	public com.webmethods.caf.coursedetails.SlcData getSlcData() {
		if (slcData == null) {
			slcData = (com.webmethods.caf.coursedetails.SlcData) resolveExpression("#{SlcData}");
		}

		resolveDataBinding(SLCDATA_PROPERTY_BINDINGS, slcData, "slcData", false, false);
		return slcData;
	}

	public com.webmethods.caf.coursedetails.BursaryDeductions getBursaryDeductions() {
		if (bursaryDeductions == null) {
			bursaryDeductions = (com.webmethods.caf.coursedetails.BursaryDeductions) resolveExpression("#{BursaryDeductions}");
		}

		resolveDataBinding(BURSARYDEDUCTIONS_PROPERTY_BINDINGS, bursaryDeductions, "bursaryDeductions", false, false);
		return bursaryDeductions;
	}

	public java.lang.String getOriginalLeaveOfAbsenceReturnDate() {

		return originalLeaveOfAbsenceReturnDate;
	}

	public void setOriginalLeaveOfAbsenceReturnDate(java.lang.String originalLeaveOfAbsenceReturnDate) {
		this.originalLeaveOfAbsenceReturnDate = originalLeaveOfAbsenceReturnDate;
	}
	
	public java.lang.Boolean getOriginalLeaveOfAbsenceCheckboxValue() {

		return originalLeaveOfAbsenceCheckboxValue;
	}

	public void setOriginalLeaveOfAbsenceCheckboxValue(java.lang.Boolean originalLeaveOfAbsenceCheckboxValue) {
		this.originalLeaveOfAbsenceCheckboxValue = originalLeaveOfAbsenceCheckboxValue;
	}
	
	public java.lang.String getOriginalWithdrawalDate() {

		return originalWithdrawalDate;
	}

	public void setOriginalWithdrawalDate(java.lang.String originalWithdrawalDate) {
		this.originalWithdrawalDate = originalWithdrawalDate;
	}	
	
	public java.lang.String getOriginalAwardEndReason() {
		return originalAwardEndReason;
	}

	public void setOriginalAwardEndReason(java.lang.String originalAwardEndReason) {
		this.originalAwardEndReason = originalAwardEndReason;
	}

	public com.webmethods.caf.coursedetails.CourseChangeDetails getCourseChangeDetails() {
		if (courseChangeDetails == null) {
			courseChangeDetails = (com.webmethods.caf.coursedetails.CourseChangeDetails) resolveExpression("#{CourseChangeDetails}");
		}

		resolveDataBinding(COURSECHANGEDETAILS_PROPERTY_BINDINGS, courseChangeDetails, "courseChangeDetails", false, false);
		return courseChangeDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getGetAvailableSessions() {
		if (getAvailableSessions == null) {
			getAvailableSessions = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC) resolveExpression(
					"#{GetAvailableSessions}");
		}

		resolveDataBinding(GETAVAILABLESESSIONS_PROPERTY_BINDINGS, getAvailableSessions, "getAvailableSessions", false, false);
		return getAvailableSessions;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getGetStudCrseYearPkeys() {
		if (getStudCrseYearPkeys == null) {
			getStudCrseYearPkeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC) resolveExpression(
					"#{GetStudCrseYearPkeys}");
		}

		resolveDataBinding(GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS, getStudCrseYearPkeys, "getStudCrseYearPkeys", false, false);
		return getStudCrseYearPkeys;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.StudType_WSC getDetermineStudTypeWrapper() {
		if (determineStudTypeWrapper == null) {
			determineStudTypeWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.StudType_WSC) resolveExpression(
					"#{DetermineStudTypeWrapper}");
		}

		resolveDataBinding(DETERMINESTUDTYPEWRAPPER_PROPERTY_BINDINGS, determineStudTypeWrapper, "determineStudTypeWrapper", false, false);
		return determineStudTypeWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursedetailsmenuinfo_wsd.Menu_WSC getGetCourseDetailsMenuInfo() {
		if (getCourseDetailsMenuInfo == null) {
			getCourseDetailsMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursedetailsmenuinfo_wsd.Menu_WSC) resolveExpression(
					"#{GetCourseDetailsMenuInfo}");
		}

		resolveDataBinding(GETCOURSEDETAILSMENUINFO_PROPERTY_BINDINGS, getCourseDetailsMenuInfo, "getCourseDetailsMenuInfo", false, false);
		return getCourseDetailsMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.ValidateCourse_WSC getValidateCourseDetails() {
		if (validateCourseDetails == null) {
			validateCourseDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.ValidateCourse_WSC) resolveExpression(
					"#{ValidateCourseDetails}");
		}

		resolveDataBinding(VALIDATECOURSEDETAILS_PROPERTY_BINDINGS, validateCourseDetails, "validateCourseDetails", false, false);
		return validateCourseDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.InsertCourseDets_WSC getInsertCourseDetails() {
		if (insertCourseDetails == null) {
			insertCourseDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.InsertCourseDets_WSC) resolveExpression(
					"#{InsertCourseDetails}");
		}

		resolveDataBinding(INSERTCOURSEDETAILS_PROPERTY_BINDINGS, insertCourseDetails, "insertCourseDetails", false, false);
		return insertCourseDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.GetCCInstDD_WSC getGetCourseChangeInstDD() {
		if (getCourseChangeInstDD == null) {
			getCourseChangeInstDD = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.GetCCInstDD_WSC) resolveExpression(
					"#{GetCourseChangeInstDD}");
		}

		resolveDataBinding(GETCOURSECHANGEINSTDD_PROPERTY_BINDINGS, getCourseChangeInstDD, "getCourseChangeInstDD", false, false);
		return getCourseChangeInstDD;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.GetCCCrseDD_WSC getGetCourseChangeCrseDD() {
		if (getCourseChangeCrseDD == null) {
			getCourseChangeCrseDD = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.GetCCCrseDD_WSC) resolveExpression(
					"#{GetCourseChangeCrseDD}");
		}

		resolveDataBinding(GETCOURSECHANGECRSEDD_PROPERTY_BINDINGS, getCourseChangeCrseDD, "getCourseChangeCrseDD", false, false);
		return getCourseChangeCrseDD;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.GetCmCrseDets_WSC getGetCompleteCourseDetails() {
		if (getCompleteCourseDetails == null) {
			getCompleteCourseDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.GetCmCrseDets_WSC) resolveExpression(
					"#{GetCompleteCourseDetails}");
		}

		resolveDataBinding(GETCOMPLETECOURSEDETAILS_PROPERTY_BINDINGS, getCompleteCourseDetails, "getCompleteCourseDetails", false, false);
		return getCompleteCourseDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setcoursedetails_wsd.SetCourseDetails_WSC getSetCourseDetails() {
		if (setCourseDetails == null) {
			setCourseDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setcoursedetails_wsd.SetCourseDetails_WSC) resolveExpression(
					"#{SetCourseDetails}");
		}

		resolveDataBinding(SETCOURSEDETAILS_PROPERTY_BINDINGS, setCourseDetails, "setCourseDetails", false, false);
		return setCourseDetails;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTermDatesProvider() {
		if (termDatesProvider == null) {
			termDatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TermDatesProvider}");
		}

		resolveDataBinding(TERMDATESPROVIDER_PROPERTY_BINDINGS, termDatesProvider, "termDatesProvider", false, false);
		return termDatesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailableSessionsProvider() {
		if (availableSessionsProvider == null) {
			availableSessionsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{AvailableSessionsProvider}");
		}

		resolveDataBinding(AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS, availableSessionsProvider, "availableSessionsProvider", false, false);
		return availableSessionsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDearingDDProvider() {
		if (dearingDDProvider == null) {
			dearingDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DearingDDProvider}");
		}

		resolveDataBinding(DEARINGDDPROVIDER_PROPERTY_BINDINGS, dearingDDProvider, "dearingDDProvider", false, false);
		return dearingDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCasestatusDDProvider() {
		if (casestatusDDProvider == null) {
			casestatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CasestatusDDProvider}");
		}

		resolveDataBinding(CASESTATUSDDPROVIDER_PROPERTY_BINDINGS, casestatusDDProvider, "casestatusDDProvider", false, false);
		return casestatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getInstitutionDDProvider() {
		if (institutionDDProvider == null) {
			institutionDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{InstitutionDDProvider}");
		}

		resolveDataBinding(INSTITUTIONDDPROVIDER_PROPERTY_BINDINGS, institutionDDProvider, "institutionDDProvider", false, false);
		return institutionDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseDDProvider() {
		if (courseDDProvider == null) {
			courseDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CourseDDProvider}");
		}

		resolveDataBinding(COURSEDDPROVIDER_PROPERTY_BINDINGS, courseDDProvider, "courseDDProvider", false, false);
		return courseDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getZrefusalDDProvider() {
		if (zrefusalDDProvider == null) {
			zrefusalDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ZrefusalDDProvider}");
		}

		resolveDataBinding(ZREFUSALDDPROVIDER_PROPERTY_BINDINGS, zrefusalDDProvider, "zrefusalDDProvider", false, false);
		return zrefusalDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getPaymentRouteDDProvider() {
		if (paymentRouteDDProvider == null) {
			paymentRouteDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{PaymentRouteDDProvider}");
		}

		resolveDataBinding(PAYMENTROUTEDDPROVIDER_PROPERTY_BINDINGS, paymentRouteDDProvider, "paymentRouteDDProvider", false, false);
		return paymentRouteDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseChangeInstDDProvider() {
		if (courseChangeInstDDProvider == null) {
			courseChangeInstDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CourseChangeInstDDProvider}");
		}

		resolveDataBinding(COURSECHANGEINSTDDPROVIDER_PROPERTY_BINDINGS, courseChangeInstDDProvider, "courseChangeInstDDProvider", false, false);
		return courseChangeInstDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseChangeCrseDDProvider() {
		if (courseChangeCrseDDProvider == null) {
			courseChangeCrseDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CourseChangeCrseDDProvider}");
		}

		resolveDataBinding(COURSECHANGECRSEDDPROVIDER_PROPERTY_BINDINGS, courseChangeCrseDDProvider, "courseChangeCrseDDProvider", false, false);
		return courseChangeCrseDDProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.GetBenefactorIncomeInfo_WSC getGetBenefactorIncomeInfo() {
		if (getBenefactorIncomeInfo == null) {
			getBenefactorIncomeInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.GetBenefactorIncomeInfo_WSC) resolveExpression(
					"#{GetBenefactorIncomeInfo}");
		}

		resolveDataBinding(GETBENEFACTORINCOMEINFO_PROPERTY_BINDINGS, getBenefactorIncomeInfo, "getBenefactorIncomeInfo", false, false);
		return getBenefactorIncomeInfo;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.GetStudentProvStatus3_WSC getGetStudentProvStatus3() {
		if (getStudentProvStatus3 == null) {
			getStudentProvStatus3 = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.GetStudentProvStatus3_WSC) resolveExpression(
					"#{GetStudentProvStatus3}");
		}

		resolveDataBinding(GETSTUDENTPROVSTATUS3_PROPERTY_BINDINGS, getStudentProvStatus3, "getStudentProvStatus3", false, false);
		return getStudentProvStatus3;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.GetStudyAbroadInfo1_WSC getGetStudyAbroadInfo() {
		if (getStudyAbroadInfo == null) {
			getStudyAbroadInfo = (com.webmethods.caf.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.GetStudyAbroadInfo1_WSC) resolveExpression(
					"#{GetStudyAbroadInfo}");
		}

		resolveDataBinding(GETSTUDYABROADINFO_PROPERTY_BINDINGS, getStudyAbroadInfo, "getStudyAbroadInfo", false, false);
		return getStudyAbroadInfo;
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
	 * Action Method This method allows the user to change a Students course
	 * once they have had an award paid on an existing course
	 * 
	 * @return null
	 */
	public String courseChange() {
		if (this.getSetCourseDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.validateCourseChangeDetails()) {
				if (this.getCourse().getApplicationStatus().equalsIgnoreCase("C") || this.getCourse().getApplicationStatus().equalsIgnoreCase("A")) {
					this.updateInsertCourseDetailsParameters();
					this.invokeInsertCourseDetails();
				} else {
					this.createMessage("Course Details", "warning", "A course change is not required because the case has not been calculated");
				}
			} else {
				this.createMessage("Course Details", "warning", "Some details were not completed for course change");
			}
		}

		return null;
	}

	/**
	 * Action method This methods allows a user to update the data held on the
	 * currently viewed Course record
	 * 
	 * @return null
	 */
	public String updateCourseDetails() {
		this.getGetCompleteCourseDetails().refresh();
		this.resetValidation();
		this.prepareTransactionManagedBeans();
		boolean failedValidation = this.preUpdateChecks();
		if (failedValidation) {
			log("Course Details were not saved due to validation errors");
		}
		else {
			this.performCourseDetailsTransaction();
			this.refreshDetermineStudTypeWrapper();
			this.getGetCourseDetailsMenuInfo().refresh();
			this.updateNmsbShortfallAndIOS();
		}
		return null;
	}

	
	//Method to only perform NMSB updates for Interruption Of Study and Shortfall indicator and Date
	private void updateNmsbShortfallAndIOS() {
		if (this.getSchemeType() != null && this.getSchemeType().equalsIgnoreCase("B")){
			this.getSetInterruptionToStudy().refresh();
			this.getSetShortfallAndDate().refresh();
		} 
	}
	
	/**
	 * Action Method This method updates the Refusal status for a Student
	 * 
	 * @return null
	 */
	public String updateRefusal() {
		this.getRefusal().setRefusalDate(this.determineTodaysDate());
		this.updateCourseDetails();

		return null;
	}

	/**
	 * Action Method This method clears the Refusal status for a Student
	 * 
	 * @return null
	 */
	public String clearRefusal() {
		this.getRefusal().setRefusalDate("");
		this.getRefusal().setRefusalCancelledDate(this.determineTodaysDate());
		this.updateCourseDetails();

		return null;
	}

	/**
	 * Action method. This method resets the validation bean
	 * 
	 * @return null
	 */
	public String resetValidation() {
		this.getValidation().release();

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
		this.updateVariables();
		if (this.isNotAsyncCall()) {
			this.synchronisePrimaryKeysBean();
			this.getGetAvailableSessions().refresh();
			this.getGetCompleteCourseDetails().refresh();
			this.setSessionCodeStr();
			this.setSchemeType();
			this.getGetBenefactorIncomeInfo().refresh();
			this.synchroniseCourseDetails();
			this.getGetCourseDetailsMenuInfo().refresh();
			this.getGetStudentProvStatus3().refresh();
			this.getGetStudyAbroadInfo().refresh();
			this.refreshRWAMLOA();
			this.refreshIOSFlag();
			this.refreshShortfallAndDate();
		}
		this.performChecks();
		if (this.getCourseDetailsFlags().getIsCalculated()) {
			this.getGetCourseChangeInstDD().refresh();
		}
	}

	
	private void refreshRWAMLOA(){
		this.getGetRWAMLOA().refresh();
		this.getRwaMloa().setRwa(this.getGetRWAMLOA().getResult().getRWA());
		this.getRwaMloa().setMloa(this.getGetRWAMLOA().getResult().getMLOA());
	}
	
	
	/**
	 * This method performs get of the Shortfall flag
	 */
	private void refreshShortfallAndDate(){
		this.getGetShortfallFlagAndDate().refresh();
		this.shortfallIndicator = this.getGetShortfallFlagAndDate().getResult().getGetShortfallFlagAndDateResponse().getShortfallIndicator();
		this.shortfallDate = this.getGetShortfallFlagAndDate().getResult().getGetShortfallFlagAndDateResponse().getShortfallDate();
	}
	
	/**
	 * This method performs get of the Interruption to Study flag
	 */
	private void refreshIOSFlag(){
		this.getGetInterruptionToStudy().getParameters().getGetInterruptionToStudy().getGetInterruptionToStudy().setSessionCode(this.getSessionCodeStr());
		this.getGetInterruptionToStudy().refresh();
		if (this.getGetInterruptionToStudy() != null && this.getGetInterruptionToStudy().getResult() != null) {
			this.isInterruptionToStudy = this.getGetInterruptionToStudy().getResult().getGetInterruptionToStudyResponse().getInterruptionToStudy();
		}	
	}
		
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
		this.resetServiceErrors();
		this.getCourseChangeDetails().setRefreshPageCourseChange("");
	}

	/**
	 * This method performs the checks necessary on each refresh
	 */
	private void performChecks() {
		this.checkForStudyStartDate();
		this.checkForWithdrawalDate();
		this.checkCalculated();
		this.checkRenderLearnerJourney();
		this.checkRenderLeaveOfAbsence(); // NMSB Fees
		this.checkIfNMSBLeaveOfAbsenceCheckboxSelected(); // NMSB Fees
		this.checkForNMSBLeaveOfAbsenceReturnDate(); // NMSB Fees
		this.getDetermineStudTypeWrapper().refresh();
	}

	/**
	 * This method performs some checks on the submitted data before executing
	 * the validate/update services.
	 * 
	 * Returns a boolean to indicate if any errors are found that should stop the updating of the course details
	 */
	private boolean preUpdateChecks() {
		boolean failedValidation = false;
		if (this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getSchemeType() != null 
				&&	this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getSchemeType().equalsIgnoreCase("B")){
			this.awardEndChecks();
		}
		this.checkForStudyStartDate();
		this.checkStudyStartDate();
		this.checkForWithdrawalDate();
		this.checkWithdrawalDate(this.getCourse().getApplicationStatus());
		this.checkForNMSBLeaveOfAbsenceReturnDate(); // NMSB Fees
		this.checkIfNMSBLeaveOfAbsenceCheckboxSelected(); // NMSB Fees
		failedValidation = this.checkLeaveOfAbsenceReturnDate(); // NMSB Fees
		this.checkBenIncomeProvisional();
		this.checkIsErasmus();
		if (this.getSchemeType() != null &&	this.getSchemeType().equalsIgnoreCase("B")){
			this.checkShortfallDate();
		}
		if (this.getSlcData().getNonAttendanceActioned()) {
			this.validateNonAttendance(this.getSlcData().getNonAttendanceActioned(), this.getSlcData().getNonAttendanceDate());
		}
		
		return failedValidation;
	}

	/**
	 * This method prepares the CourseDetails children beans for the forthcoming
	 * transaction
	 */
	private void prepareTransactionManagedBeans() {
		this.getTransaction().release();
	}

	/**
	 * This method invokes the validation against the data and will invoke the
	 * update service
	 */
	private void performCourseDetailsTransaction() {
		this.updateValidateCourseDetailsParameters();
		this.getValidateCourseDetails().refresh();
		if (this.getValidateCourseDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateCourseDetails().getResult().getIsValid()
					//this.getValidateCourseDetails().getResult().isIsValid()
					) {
				this.updateSetCourseDetailsParameters();
				this.invokeSetCourseDetails();
				this.invokeSetRwaMloa();
				this.getSetInterruptionToStudy().refresh();
		
			} else {
				this.collectValidationMessages(this.getValidateCourseDetails().getResult().getValidationMessages());
			}
			this.getTransaction().setTransactionComplete(true);
		}
	}

	private void invokeSetRwaMloa(){
		this.getSetRWAMLOA().getParameters().getSetRWAMLOA().setRWA(this.getRwaMloa().getRwa());
		this.getSetRWAMLOA().getParameters().getSetRWAMLOA().setMLOA(this.getRwaMloa().getMloa());
		this.getSetRWAMLOA().refresh();
	}
	
	/**
	 * This method applied the data from the InsertCourseDetails managed bean to
	 * the input parameters of the Course Change service
	 */
	private void updateInsertCourseDetailsParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.CourseChangeDetails ccd = this.getInsertCourseDetails().getParameters()
				.getInsertCourseDetails().getCourseChange();
		ccd.setCrseChange(this.getCourseChangeDetails().getCourseChangeDate());
		ccd.setInstCode(this.getCourseChangeDetails().getInstitutionCode());
		ccd.setCrseCode(this.getCourseChangeDetails().getCourseCode());
		ccd.setCrseYear(this.getCourseChangeDetails().getCourseYear());
		ccd.setStartDate(this.getCourseChangeDetails().getStudyStartDate());
	}

	/**
	 * This method invokes the InsertCourseDetails service and calls the
	 * refreshSession javascript method on the
	 * STEPS_UI_StudentNavigation.SessionNavigation portlet to pick up the new
	 * course year record
	 */
	private void invokeInsertCourseDetails() {
		this.getInsertCourseDetails().refresh();
		String refStr = "window.refreshSession();"; // calls script on Student Navigation portlet
		if (!this.getInsertCourseDetails().getResult().getError_text().contains("dialog_style='error'"))
			this.getCourseChangeDetails().setRefreshPageCourseChange(refStr);
	}

	/**
	 * This method applies the data from the Course managed bean to the input
	 * parameters of the ValidateCourseDetails service
	 * 
	 * Added Is HEI Share consent to validation - JW 14/02/2014
	 * 
	 */
	private void updateValidateCourseDetailsParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.CourseDetails cd = this.getValidateCourseDetails().getParameters()
				.getValidateCourseDetails().getValidateCourseDetails();

		cd.getSDS().setIsSDSShareConsent(this.getSkillsDevelopmentScotland().getIsSDSShareConsent());
		cd.getSDS().setIsHEIShareConsent(this.getSkillsDevelopmentScotland().getIsHEIShareConsent());
		cd.getSDS().setHEIShareConsent(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getSDS().getHEIShareConsent());
		cd.getSDS().setSDSShareConsent(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getSDS().getSDSShareConsent());
		cd.getStudentType().setCommenceSession(this.getStudentType().getCommenceSession());
		cd.getStudentType().setStudentType(this.getStudentType().getStudentType());
		cd.getStudentType().setIsCompletedLearnerJourney(this.getStudentType().getCompletedLearnerJourney());
		cd.getCourseYearSuspend().setIsSuspended(this.getSuspend().getSuspendCourseYear());
		cd.getCourse().setApplicationStatus(this.getCourse().getApplicationStatus());
		cd.getCourse().setCourseChangeDate(this.getCourse().getCourseChangeDate());
		cd.getCourse().setCrseCode(this.getCourse().getCourseCode());
		cd.getCourse().setCrseYear(this.getCourse().getCourseYear());
		cd.getCourse().setEducationLevel(this.getCourse().getEducationLevel());
		cd.getCourse().setFeeOverrideAmount(this.getCourse().getFeeOverrideAmount());
		cd.getCourse().setGradYear(this.getCourse().getGraduationYear());
		cd.getCourse().setInstCode(this.getCourse().getInstitutionCode());
		cd.getCourse().setIsPartTimePG(this.getCourse().getIsPartTimePG());
		cd.getCourse().setIsPGCE(this.getCourse().getIsPGCE());
		cd.getCourse().setIsPSASNonFeeLoan(this.getCourse().getIsPSASNonFeeLoan());
		cd.getCourse().setIsRepeatYear(this.getCourse().getIsRepeatYear());
		cd.getCourse().setIsSandwichPaid(this.getCourse().getIsSandwichPaid());
		cd.getCourse().setIsSandwichUnpaid(this.getCourse().getIsSandwichUnpaid());
		cd.getCourse().setIsSelfFunding(this.getCourse().getIsSelfFunding());
		cd.getCourse().setIsLeaveOfAbsenceNMSB(this.getCourse().getIsLeaveOfAbsenceNMSB()); // NMSB Fees
		//----------------------------------------------------------------------
		//StEPSDefect471
		//----------------------------------------------------------------------		
		cd.getCourse().setIsLatestSCY(this.getCourse().getIsLatestSCY());		
		//----------------------------------------------------------------------				
		cd.getCourse().setMissingInformation(this.getCourse().getMissingInformation());
		cd.getCourse().setNoTrace(this.getCourse().getNoTrace());
		cd.getCourse().setPaymentRoute(this.getCourse().getPaymentRoute());
		cd.getCourse().setStudyStartDate(this.getCourse().getStudyStartDate());
		cd.getCourse().setSubject(this.getCourse().getSubject());
		cd.getCourse().setWithdrawDate(this.getCourse().getWithdrawDate());
		cd.getCourse().setAwardEndReason(this.getCourse().getAwardEndReason());
		cd.getCourse().setLeaveOfAbsenceReturnDate(this.getCourse().getLeaveOfAbsenceReturnDate());	// NMSB Fees
		cd.getCourse().setCrseId(this.getCourse().getCrseId());
		cd.getCourse().setSchemeType(this.getCourse().getSchemeType());
		cd.getCourse().setIsCovidExtension(this.getCourse().getIsCovidExtension());
		cd.getCourse().setPrevStudyReviewed(this.getCourse().getPreStudyReviewed());
		cd.getCourse().setPrevStudyIneligible(this.getCourse().getPreStudyIneligible());
		cd.getCourse().setIsDSAOnly(this.getCourse().getIsDSAOnly());
		cd.getRefusal().setRefusalStatus(this.getRefusal().getRefusalStatus());
		cd.getRefusal().setRefusalDate(this.getRefusal().getRefusalDate());
		cd.getRefusal().setRefusalCancelledDate(this.getRefusal().getRefusalCancelledDate());
		cd.getSLCData().setAttendanceConfirmationRequested(this.getSlcData().getAttendanceConfirmationRequested());
		cd.getSLCData().setAttendanceConfirmationReceived(this.getSlcData().getAttendanceConfirmationReceived());
		cd.getSLCData().setAttendanceDate(this.getSlcData().getAttendanceDate());
		cd.getSLCData().setNonAttendanceActioned(this.getSlcData().getNonAttendanceActioned());
		cd.getSLCData().setNonAttendanceDate(this.getSlcData().getNonAttendanceDate());
		cd.getBursaryDeduction().setBursaryDeduction(this.getBursaryDeductions().getBursaryDeduction());
		
		
	
	}

	/**
	 * This method applies the data from the Course managed bean to the input
	 * parameters of the SetCourseDetails service
	 * 
	 * Added Is HEI Share consent to validation - JW 14/02/2014
	 * 
	 */
	private void updateSetCourseDetailsParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setcoursedetails_wsd.CourseDetails cd = this.getSetCourseDetails().getParameters().getSetCourseDetails()
				.getAmendedCourseDetails();

		cd.getSDS().setIsSDSShareConsent(this.getSkillsDevelopmentScotland().getIsSDSShareConsent());
		cd.getSDS().setIsHEIShareConsent(this.getSkillsDevelopmentScotland().getIsHEIShareConsent());
		cd.getSDS().setHEIShareConsent(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getSDS().getHEIShareConsent());
		cd.getSDS().setSDSShareConsent(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getSDS().getSDSShareConsent());
		cd.getStudentType().setCommenceSession(this.getStudentType().getCommenceSession());
		cd.getStudentType().setStudentType(this.getStudentType().getStudentType());
		cd.getStudentType().setIsCompletedLearnerJourney(this.getStudentType().getCompletedLearnerJourney());
		cd.getCourseYearSuspend().setIsSuspended(this.getSuspend().getSuspendCourseYear());
		cd.getCourse().setApplicationStatus(this.getCourse().getApplicationStatus());
		cd.getCourse().setCourseChangeDate(this.getCourse().getCourseChangeDate());
		cd.getCourse().setCrseCode(this.getCourse().getCourseCode());
		cd.getCourse().setCrseYear(this.getCourse().getCourseYear());
		cd.getCourse().setEducationLevel(this.getCourse().getEducationLevel());
		cd.getCourse().setFeeOverrideAmount(this.getCourse().getFeeOverrideAmount());
		cd.getCourse().setGradYear(this.getCourse().getGraduationYear());
		cd.getCourse().setInstCode(this.getCourse().getInstitutionCode());
		cd.getCourse().setIsPartTimePG(this.getCourse().getIsPartTimePG());
		cd.getCourse().setIsPGCE(this.getCourse().getIsPGCE());
		cd.getCourse().setIsPSASNonFeeLoan(this.getCourse().getIsPSASNonFeeLoan());
		cd.getCourse().setIsRepeatYear(this.getCourse().getIsRepeatYear());
		cd.getCourse().setIsSandwichPaid(this.getCourse().getIsSandwichPaid());
		cd.getCourse().setIsSandwichUnpaid(this.getCourse().getIsSandwichUnpaid());
		cd.getCourse().setIsSelfFunding(this.getCourse().getIsSelfFunding());
		cd.getCourse().setIsLeaveOfAbsenceNMSB(this.getCourse().getIsLeaveOfAbsenceNMSB());	
		cd.getCourse().setIsCovidExtension(this.getCourse().getIsCovidExtension());
		cd.getCourse().setPrevStudyReviewed(this.getCourse().getPreStudyReviewed());
		cd.getCourse().setPrevStudyIneligible(this.getCourse().getPreStudyIneligible());
		cd.getCourse().setIsDSAOnly(this.getCourse().getIsDSAOnly());
		cd.getCourse().setMissingInformation(this.getCourse().getMissingInformation());
		cd.getCourse().setNoTrace(this.getCourse().getNoTrace());
		cd.getCourse().setPaymentRoute(this.getCourse().getPaymentRoute());
		cd.getCourse().setStudyStartDate(this.getCourse().getStudyStartDate());
		cd.getCourse().setSubject(this.getCourse().getSubject());
		cd.getCourse().setWithdrawDate(this.getCourse().getWithdrawDate());
		cd.getCourse().setAwardEndReason(this.getCourse().getAwardEndReason());
		cd.getCourse().setLeaveOfAbsenceReturnDate(this.getCourse().getLeaveOfAbsenceReturnDate()); // NMSB Fees
		cd.getCourse().setSchemeType(this.getCourse().getSchemeType());
		cd.getRefusal().setRefusalStatus(this.getRefusal().getRefusalStatus());
		cd.getRefusal().setRefusalDate(this.getRefusal().getRefusalDate());
		cd.getRefusal().setRefusalCancelledDate(this.getRefusal().getRefusalCancelledDate());
		cd.getSLCData().setAttendanceConfirmationRequested(this.getSlcData().getAttendanceConfirmationRequested());
		cd.getSLCData().setAttendanceConfirmationReceived(this.getSlcData().getAttendanceConfirmationReceived());
		cd.getSLCData().setAttendanceDate(this.getSlcData().getAttendanceDate());
		cd.getSLCData().setNonAttendanceActioned(this.getSlcData().getNonAttendanceActioned());
		cd.getSLCData().setNonAttendanceDate(this.getSlcData().getNonAttendanceDate());
		cd.getBursaryDeduction().setBursaryDeduction(this.getBursaryDeductions().getBursaryDeduction());
	}

	/**
	 * This method invokes the SetCourseDetails service. If executed
	 * successfully, the GetCompleteCourseDetails service is refreshed and the
	 * managed beans are synchronised with the results
	 * 
	 * Added trap to catch error message if update fails - JW 26/02/2014
	 * 
	 */
	private void invokeSetCourseDetails() {
		this.getSetCourseDetails().refresh();
		if (this.getSetCourseDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getGetCompleteCourseDetails().refresh();
			this.synchroniseCourseDetails();
		} else {
			this.createMessage("Course Details", "Error", this.getSetCourseDetails().getResult().getError_text());
		}
	}

	/**
	 * Checks if the Student Type has changed as a result of saved info. This
	 * will not run if the case has been calculated as the institution and
	 * Commencement Session cannot be changed at that stage
	 */
	private void refreshDetermineStudTypeWrapper() {
		if (!this.getCourseDetailsFlags().getIsCalculated()) {
			this.getDetermineStudTypeWrapper().refresh();
		}
	}

	
	/**
	 * NMSB Fees - This method checks session code being viewed to determine if the Leave
	 * of Absence fields should be rendered
	 */
	private void checkRenderLeaveOfAbsence() {		
		Integer sessionCode = Integer.parseInt(this.getSessionCodeStr());
		
		if (sessionCode >= 2021 && this.getCourse().getSchemeType() != null && this.getCourse().getSchemeType().equalsIgnoreCase("B")) {
			this.getCourseDetailsFlags().setRenderNMSBLeaveOfAbsenceFields(true);
		} else {
			this.getCourseDetailsFlags().setRenderNMSBLeaveOfAbsenceFields(false);
		}
	}
	
	
	/**
	 * This method checks session code being viewed to determine if the Learner
	 * Journey should be rendered
	 */
	private void checkRenderLearnerJourney() {		
		Integer sessionCode = Integer.parseInt(this.getSessionCodeStr());
		if (sessionCode <= 2012) {
			this.getCourseDetailsFlags().setRenderLearnerJourney(false);
		} else {
			this.getCourseDetailsFlags().setRenderLearnerJourney(true);
		}
	}

	/**
	 * This method checks if the course being viewed has a currently calculated
	 * award
	 */
	private void checkCalculated() {
		this.getCourseDetailsFlags().setIsCalculated(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getIsCurrentlyCalculated());
	}

	/**
	 * This method checks the Course managed bean to determine if a Study Start
	 * Date exists
	 */
	private void checkForStudyStartDate() {
		if (this.getCourse().getStudyStartDate() != null && this.getCourse().getStudyStartDate().length() != 0) {
			this.getCourseDetailsFlags().setIsStudyStartDateEntered(true);
			this.getCourseDetailsFlags().setIsStudyStartDateNotified(false);
		} else {
			this.getCourseDetailsFlags().setIsStudyStartDateEntered(false);
			this.getCourseDetailsFlags().setIsStudyStartDateNotified(false);
		}
	}

	/**
	 * This method checks if the Study Start Date entered is valid
	 */
	private void checkStudyStartDate() {
		if (this.getCourseDetailsFlags().getIsStudyStartDateEntered()) {
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date studystartDate = null;
			try {
				if (this.getCourse().getStudyStartDate() != null && this.getCourse().getStudyStartDate().length() > 0) {
					studystartDate = formatter.parse(this.getCourse().getStudyStartDate());
				}
			} catch (Exception e) {
				log(e);
			}
			boolean isValidDate = isWithinTermDates((Object) studystartDate);
			if (!isValidDate) {
				this.getCourse().setStudyStartDate(null);
				this.createMessage("Course Details", "warning", "Study Start Date must be within Term Dates");
			} else {
				if (!this.getCourseDetailsFlags().getIsStudyStartDateNotified()) {
					this.createMessage("Course Details", "prompt", "Study Start Date has been entered for " + this.getCourseDetailsPrimaryKeys().getStud_ref_no());
				}
				this.getCourseDetailsFlags().setIsStudyStartDateNotified(true);
			}
		}
	}
	
	/**
	 * This method checks the Course managed bean to determine if the NMSB
	 * LOA Return Date Checkbox has been selected
	 */
	private void checkIfNMSBLeaveOfAbsenceCheckboxSelected() {
		if (this.getCourse().getIsLeaveOfAbsenceNMSB()) {
			this.getCourseDetailsFlags().setIsNMSBLeaveOfAbsenceCheckboxSelected(true);			
		} else {
			this.getCourseDetailsFlags().setIsNMSBLeaveOfAbsenceCheckboxSelected(false);		
		}
	}	
	
	/**
	 * This method checks the Course managed bean to determine if a NMSB
	 * LOA Return Date exists
	 */
	private void checkForNMSBLeaveOfAbsenceReturnDate() {
		if (this.getCourse().getLeaveOfAbsenceReturnDate() != null && this.getCourse().getLeaveOfAbsenceReturnDate().length() != 0) {
			this.getCourseDetailsFlags().setIsNMSBLeaveOfAbsenceDateEntered(true);			
		} else {
			this.getCourseDetailsFlags().setIsNMSBLeaveOfAbsenceDateEntered(false);		
		}
	}

	/**
	 * This method checks the Course managed bean to determine if a Withdrawal
	 * Date exists
	 */
	private void checkForWithdrawalDate() {
		if (this.getCourse().getWithdrawDate() != null && this.getCourse().getWithdrawDate().length() != 0) {
			this.getCourseDetailsFlags().setIsWithdrawalDateEntered(true);
			this.getCourseDetailsFlags().setIsWithdrawalDateNotified(false);
		} else {
			this.getCourseDetailsFlags().setIsWithdrawalDateEntered(false);
			this.getCourseDetailsFlags().setIsWithdrawalDateNotified(false);
		}
	}
	
	/**
	 * This method checks if the LOA Return Date entered is valid
	 */
	private boolean checkLeaveOfAbsenceReturnDate() {
		boolean failedValidation = false;	
		if (this.getCourseDetailsFlags().getIsNMSBLeaveOfAbsenceDateEntered()) {			
			int loaReturnDateLength = this.getCourse().getLeaveOfAbsenceReturnDate().length();
			if (loaReturnDateLength > 0) {
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				Date loaReturnDate = null;
				try {
					loaReturnDate = formatter.parse(this.getCourse().getLeaveOfAbsenceReturnDate());
				} catch (Exception e) {					
					log(e);
				}
				
				boolean isValidDate = isWithinTermDates((Object) loaReturnDate);
				if (!isValidDate) {
					failedValidation = true;
					this.getCourse().setLeaveOfAbsenceReturnDate(this.getOriginalLeaveOfAbsenceReturnDate());					
					createMessage("Course Details", "warning", "LOA Return Date must be within Term Dates");
				}
			}
		}

		if (failedValidation == false) {				
			/*
			if (this.getCourse().getIsLeaveOfAbsenceNMSB() && (this.getCourse().getLeaveOfAbsenceReturnDate() == null || this.getCourse().getLeaveOfAbsenceReturnDate().equalsIgnoreCase(""))) {
				failedValidation = true;
				this.createMessage("Course Details", "warning", "Please enter a LOA Return Date or uncheck the NMSB Leave of Absence checkbox");
				log("Failed Validation - Please enter a LOA Return Date or uncheck the NMSB Leave of Absence checkbox");
			}
			*/
			if ((!this.getCourse().getIsLeaveOfAbsenceNMSB()) && (this.getCourse().getLeaveOfAbsenceReturnDate() != null)) {
				failedValidation = true;
				/*
				log("getOriginalLeaveOfAbsenceReturnDate is: " + getOriginalLeaveOfAbsenceReturnDate());
				log("getOriginalLeaveOfAbsenceCheckboxValue is: " + getOriginalLeaveOfAbsenceCheckboxValue());
				*/
				this.getCourse().setLeaveOfAbsenceReturnDate(this.getOriginalLeaveOfAbsenceReturnDate());
				this.getCourse().setIsLeaveOfAbsenceNMSB(this.getOriginalLeaveOfAbsenceCheckboxValue());
				this.createMessage("Course Details", "warning", "Please check the NMSB Leave of Absence checkbox or remove the LOA Return Date");
				log("Failed Validation - Please check the NMSB Leave of Absence checkbox or remove the LOA Return Date");
			}
		}
	
		if (failedValidation == false) {
			/*
			if (this.getCourse().getIsLeaveOfAbsenceNMSB() && (this.getCourse().getWithdrawDate() != null && !this.getCourse().getWithdrawDate().equalsIgnoreCase(""))) {
				failedValidation = true;
				this.getCourse().setLeaveOfAbsenceReturnDate(this.getOriginalLeaveOfAbsenceReturnDate());
				this.getCourse().setIsLeaveOfAbsenceNMSB(this.getOriginalLeaveOfAbsenceCheckboxValue());
				this.getCourse().setWithdrawDate(this.getOriginalWithdrawalDate());
				this.createMessage("Course Details", "warning", "Leave of Absence and Withdrawal cannot both be set.");
				log("Failed Validation - Leave of Absence and Withdrawal cannot both be set.");
			}	
			*/
			if ((this.getCourse().getLeaveOfAbsenceReturnDate() != null && !this.getCourse().getLeaveOfAbsenceReturnDate().equalsIgnoreCase("")) && 
					(this.getCourse().getWithdrawDate() != null && !this.getCourse().getWithdrawDate().equalsIgnoreCase(""))) {
				failedValidation = true;
				this.getCourse().setLeaveOfAbsenceReturnDate(this.getOriginalLeaveOfAbsenceReturnDate());
				this.getCourse().setIsLeaveOfAbsenceNMSB(this.getOriginalLeaveOfAbsenceCheckboxValue());
				this.getCourse().setWithdrawDate(this.getOriginalWithdrawalDate());
				this.createMessage("Course Details", "warning", "Leave of Absence Return Date and Withdrawal Date cannot both be set.");
				log("Failed Validation - Leave of Absence and Withdrawal cannot both be set.");
			}				
		}
		
		return failedValidation;
	}

	/**
	 * This method checks if the Withdrawal Date entered is valid
	 * 
	 * @param currentAppStatus
	 */
	private void checkWithdrawalDate(String currentAppStatus) {
		if (this.getCourseDetailsFlags().getIsWithdrawalDateEntered()) {
			int withdrawdateLength = this.getCourse().getWithdrawDate().length();
			if (withdrawdateLength > 0) {
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				Date withdrawDate = null;
				try {
					withdrawDate = formatter.parse(this.getCourse().getWithdrawDate());
				} catch (Exception e) {
					log(e);
				}
				
				boolean isValidDate = isWithinTermDates((Object) withdrawDate);
				if (!isValidDate) {
					this.getCourse().setWithdrawDate(null);
					this.getCourse().setAwardEndReason(null);
					createMessage("Course Details", "warning", "Withdraw Date must be within Term Dates");
				} else {
					if (!this.getCourseDetailsFlags().getIsWithdrawalDateNotified()) {
						createMessage("Course Details", "prompt", "A withdrawal date has been entered for " + this.getCourseDetailsPrimaryKeys().getStud_ref_no()
								+ ". You must calculate the case before the application status is updated.");
					}
					this.getCourseDetailsFlags().setIsWithdrawalDateNotified(true);
				}

			}
		}
	}
	//Check that if you enter a award end reason for NMSB you enter both the reason and the date for session 2022 onwards
	private void awardEndChecks()
	{
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date withdrawDate = null;
		Integer sessionCode = Integer.parseInt(this.getSessionCodeStr());

			try 
			{
				withdrawDate = formatter.parse(this.getCourse().getWithdrawDate());
			} catch (Exception e) 
			{
				log(e + " no withdrawal date entered");

			}
		if(sessionCode >= 2022) {
		if (withdrawDate == null 
				&& this.getCourse().getAwardEndReason().isEmpty() 
				&& this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getSchemeType().equalsIgnoreCase("B"))
		{
			return;
		}
		else
		{

			if(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getSchemeType().equalsIgnoreCase("B")
					&& ((this.getCourse().getAwardEndReason().isEmpty() && withdrawDate != null)
					|| (!this.getCourse().getAwardEndReason().isEmpty() && withdrawDate == null))
					&& sessionCode >= 2022) 
			{
				this.getCourse().setWithdrawDate(null);
				this.getCourse().setAwardEndReason(null);
				createMessage("Course Details", "warning", "Award End Date and Award End Reason must both be entered.");
			}
		}
		}
	}

	/**
	 * This method checks if the Withdrawal Date can be entered after checking
	 * the income status of Benefactor.
	 * 
	 * @param
	 */
	private void checkBenIncomeProvisional() {
		if (this.getCourse().getWithdrawDate() != null && this.getCourse().getWithdrawDate().length() != 0) {
			boolean isBenIncomeProv = isBenefactorIncomeProvisional();
			if (isBenIncomeProv) {
				this.getCourse().setWithdrawDate("");
				createMessage("Course Details", "warning", "A withdrawal date cannot be entered as one or more benefactors has income that has not been finalised.");
			}
		}
	}

	/**
	 * This method checks if the Sandwich Paid or Sandwich Unpaid can be ticked after checking the
	 * ERASMUS status of student..
	 * 
	 * @param
	 */
	private void checkIsErasmus() {
		if (this.getCourse().getIsSandwichPaid() || this.getCourse().getIsSandwichUnpaid()) {
			boolean isERASMUS = this.getGetStudyAbroadInfo().getResult().getStudyAbroad().isErasmus_out();
			boolean isNonERASMUS = this.getGetStudyAbroadInfo().getResult().getStudyAbroad().isNon_erasmus_exchange_out();
			boolean isStudyAbroad = this.getGetStudyAbroadInfo().getResult().getStudyAbroad().isStudy_abroad_out();

			if (isStudyAbroad) {
				if (isERASMUS || isNonERASMUS) {
					if (this.getCourse().getIsSandwichPaid()) {					
						this.getCourse().setIsSandwichPaid(false);
						createMessage("Course Details", "warning", "Sandwich Paid cannot be checked if ERASMUS/Non ERASMUS is ticked on Study Abroad");
					}
					//----------------------------------------------------------------------
					//StEPSDefect474
					//----------------------------------------------------------------------					
					if (this.getCourse().getIsSandwichUnpaid()) {					
						this.getCourse().setIsSandwichUnpaid(false);
						createMessage("Course Details", "warning", "Sandwich Unpaid cannot be checked if ERASMUS/Non ERASMUS is ticked on Study Abroad");
					}
					//----------------------------------------------------------------------					
				}
			}
		}
	}	
	
	/**
	 * This method checks if the Shortfall date is present if you select the Shortfall Indicator
	 *
	 */
	private void checkShortfallDate() {
		if (this.shortfallIndicator == true && this.shortfallDate == null){
			this.shortfallIndicator = false;
			createMessage("Course Details", "warning", "Shortfall Date must be entered if Shortfall Indicator is ticked");	
		}
		if (this.shortfallIndicator == false && this.shortfallDate != null && this.shortfallDate != ""){
			this.shortfallDate = null;
			createMessage("Course Details", "warning", "Shortfall Indicator must be ticked if Shortfall date is entered");	
		}	
	}
	
	/**
	 * This method ensures that all necessary fields are completed before
	 * invoking the InsertCourseDetails service
	 * 
	 * @return isDetailsComplete
	 */
	private boolean validateCourseChangeDetails() {
		boolean isDetailsComplete = false;
		if (this.getCourseChangeDetails().getCourseChangeDate() == null || this.getCourseChangeDetails().getCourseChangeDate().length() == 0
				|| this.getCourseChangeDetails().getCourseCode() == null || this.getCourseChangeDetails().getCourseCode().length() == 0
				|| this.getCourseChangeDetails().getCourseYear() == null || this.getCourseChangeDetails().getCourseYear().length() == 0
				|| this.getCourseChangeDetails().getInstitutionCode() == null || this.getCourseChangeDetails().getInstitutionCode().length() == 0
				|| this.getCourseChangeDetails().getStudyStartDate() == null || this.getCourseChangeDetails().getStudyStartDate().length() == 0) {
			isDetailsComplete = false;
		} else {
			isDetailsComplete = true;
		}
		return isDetailsComplete;
	}

	/**
	 * This method will perform validation on the attendance data fields for SLC
	 * Data managed bean. It will create a shared message for any invalid
	 * configuration
	 * 
	 * @param nonAttendanceActioned
	 * @param nonAttendanceDate
	 */
	private void validateNonAttendance(boolean nonAttendanceActioned, String nonAttendanceDate) {
		if (nonAttendanceActioned && (nonAttendanceDate == null || nonAttendanceDate.equalsIgnoreCase(""))) {
			this.createMessage("Course Details", "warning", "Please enter a non-attendance actioned date or uncheck the non-attendance actioned checkbox");
		}
		if ((!nonAttendanceActioned) && (nonAttendanceDate.length() > 0)) {
			this.createMessage("Course Details", "warning", "Please check the non-attendance actioned checkbox or remove the non attendance actioned date");
		}
	}

	/**
	 * This method will check if any of the benefactor income for this session
	 * id provisional.
	 * 
	 * @return isBenIncomeProv
	 */
	private boolean isBenefactorIncomeProvisional() {
		boolean isBenIncomeProv = false;
		if (this.getGetStudentProvStatus3().getResult().getProvisional_case().equalsIgnoreCase("Y")) {
			isBenIncomeProv = true;
		}

		return isBenIncomeProv;
	}

	/**
	 * This method will check if a passed date falls within the term dates for a
	 * course held in the TermDates managed bean
	 * 
	 * @param value
	 * @return isValidDate
	 */
	private boolean isWithinTermDates(java.lang.Object value) {
		boolean isValidDate = false;
		ArrayList<Term> termDates = this.getTermDates().getTerms();
		Date someDate = (Date) value;
		Date startDate = null;
		Date endDate = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		for (Term term : termDates) {
			try {
				startDate = formatter.parse(term.getStartDate());
				long preTermStartDate = startDate.getTime();
				preTermStartDate = preTermStartDate - 1;
				Date preStartDate = new Date(preTermStartDate);
				endDate = formatter.parse(term.getEndDate());
				long postTermEndDate = endDate.getTime();
				postTermEndDate = postTermEndDate + 1;
				Date postEndDate = new Date(postTermEndDate);

				if (someDate != null && (!someDate.equals(""))) {
					if (someDate.after(preStartDate) && someDate.before(postEndDate)) {
						isValidDate = true;
					}
				} else {
					isValidDate = true;
				}
			} catch (ParseException pe) {
				log(pe);
			} catch (NullPointerException npe) {
				log(npe);
			}
		}

		return isValidDate;
	}

	/**
	 * This method copies the validation messages passed to the portlets
	 * Validation bean
	 * 
	 * @param validationMessages
	 */
	private void collectValidationMessages(String[] validationMessages) {
		this.getValidation().release();
		this.getValidation().setIsValid(false);
		for (int i = 0; i < validationMessages.length; i++) {
			this.getValidation().getValidationMessages().add(validationMessages[i]);
		}
	}

	/**
	 * This method calls all 'synchronise' methods, applying the data from the
	 * output of GetCompleteCourssDetails to the appropriate managed beans
	 */
	private void synchroniseCourseDetails() {
		this.synchroniseSkillsDevelopmentScotland();
		this.synchroniseStudentType();
		this.synchroniseSuspend();
		this.synchroniseCourse();
		this.synchroniseTermDates();
		this.synchroniseRefusal();
		this.synchroniseSLCData();
		this.synchroniseBursaryDeductions();
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * SkillsDevelopmentScotland bean
	 */
	private void synchroniseSkillsDevelopmentScotland() {
		this.getSkillsDevelopmentScotland().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.SDS sds = this.getGetCompleteCourseDetails().getResult().getCourseDetails()
				.getSDS();
		this.getSkillsDevelopmentScotland().setIsSDSShareConsent(sds.getIsSDSShareConsent());
		this.getSkillsDevelopmentScotland().setIsHEIShareConsent(sds.getIsHEIShareConsent());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * StudentType bean
	 */
	private void synchroniseStudentType() {
		this.getStudentType().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.StudentType studentType = this.getGetCompleteCourseDetails().getResult()
				.getCourseDetails().getStudentType();
		this.getStudentType().setCommenceSession(studentType.getCommenceSession());
		this.getStudentType().setStudentType(studentType.getStudentType());
		this.getStudentType().setCompletedLearnerJourney(studentType.getIsCompletedLearnerJourney());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * Suspend bean
	 */
	private void synchroniseSuspend() {
		this.getSuspend().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.CourseYearSuspend cys = this.getGetCompleteCourseDetails().getResult()
				.getCourseDetails().getCourseYearSuspend();
		this.getSuspend().setSuspendCourseYear(cys.getIsSuspended());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * Course bean
	 */
	private void synchroniseCourse() {
		this.getCourse().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.Course course = this.getGetCompleteCourseDetails().getResult()
				.getCourseDetails().getCourse();
		this.getCourse().setApplicationStatus(course.getApplicationStatus());
		this.getCourse().setCourseChangeDate(course.getCourseChangeDate());
		this.getCourse().setCourseCode(course.getCrseCode());
		this.getCourse().setCourseName("");
		this.getCourse().setCourseYear(course.getCrseYear());
		this.getCourse().setEducationLevel(course.getEducationLevel());
		this.getCourse().setFeeOverrideAmount(course.getFeeOverrideAmount());
		this.getCourse().setGraduationYear(course.getGradYear());
		this.getCourse().setInstitutionCode(course.getInstCode());
		this.getCourse().setInstitutionName("");
		this.getCourse().setIsPartTimePG(course.getIsPartTimePG());
		this.getCourse().setIsPGCE(course.getIsPGCE());
		this.getCourse().setIsPGCertDIP(course.getIsPGCertDIP());
		this.getCourse().setIsPSASNonFeeLoan(course.getIsPSASNonFeeLoan());
		this.getCourse().setIsRepeatYear(course.getIsRepeatYear());
		this.getCourse().setIsSandwichPaid(course.getIsSandwichPaid());
		this.getCourse().setIsSandwichUnpaid(course.getIsSandwichUnpaid());
		this.getCourse().setIsSelfFunding(course.getIsSelfFunding());
		this.getCourse().setIsLeaveOfAbsenceNMSB(course.getIsLeaveOfAbsenceNMSB()); // NMSB Fees
		this.getCourse().setMissingInformation(course.getMissingInformation());
		this.getCourse().setNoTrace(course.getNoTrace());
		this.getCourse().setPaymentRoute(course.getPaymentRoute());
		this.getCourse().setStudyStartDate(course.getStudyStartDate());
		this.getCourse().setSubject(course.getSubject());
		this.getCourse().setWithdrawDate(course.getWithdrawDate());
		this.getCourse().setAwardEndReason(course.getAwardEndReason());
		this.getCourse().setLeaveOfAbsenceReturnDate(course.getLeaveOfAbsenceReturnDate()); // NMSB Fees
		this.getCourse().setIsCovidExtension(course.getIsCovidExtension());
		this.getCourse().setPreStudyReviewed(course.getPrevStudyReviewed());
		this.getCourse().setPreStudyIneligible(course.getPrevStudyIneligible());
		this.getCourse().setIsDSAOnly(course.getIsDSAOnly());
		this.getCourse().setCrseId(course.getCrseId());
		//----------------------------------------------------------------------
		//StEPSDefect471
		//----------------------------------------------------------------------		
		this.getCourse().setIsLatestSCY(course.getIsLatestSCY());
		//----------------------------------------------------------------------						
		this.getCourse().setSchemeType(course.getSchemeType());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * TermDates bean
	 */
	private void synchroniseTermDates() {
		this.getTermDates().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.TermDates termDates = this.getGetCompleteCourseDetails().getResult()
				.getTermDates();
		this.getTermDates().setDefaultTerms(termDates.getDefaultTerms());
		if (termDates.getTerms() != null && termDates.getTerms().length > 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.Term term : termDates.getTerms()) {
				if (term != null) {
					com.webmethods.caf.coursedetails.Term t = new com.webmethods.caf.coursedetails.Term();
					t.setTermNo(term.getTermNo());
					t.setStartDate(term.getStartDate());
					t.setEndDate(term.getEndDate());
					t.setDays(term.getDays());
					this.getTermDates().getTerms().add(t);

				}
			}
		}
		this.getTermDates().setTotalDays(termDates.getTotalTermDays());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * Refusal bean
	 */
	private void synchroniseRefusal() {
		this.getRefusal().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.Refusal refusal = this.getGetCompleteCourseDetails().getResult()
				.getCourseDetails().getRefusal();
		this.getRefusal().setRefusalStatus(refusal.getRefusalStatus());
		this.getRefusal().setRefusalDate(refusal.getRefusalDate());
		this.getRefusal().setRefusalCancelledDate(refusal.getRefusalCancelledDate());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * SLCData bean
	 */
	private void synchroniseSLCData() {
		this.getSlcData().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.SLCData slcData = this.getGetCompleteCourseDetails().getResult()
				.getCourseDetails().getSLCData();
		this.getSlcData().setAttendanceConfirmationRequested(slcData.getAttendanceConfirmationRequested());
		this.getSlcData().setAttendanceConfirmationReceived(slcData.getAttendanceConfirmationReceived());
		this.getSlcData().setAttendanceDate(slcData.getAttendanceDate());
		this.getSlcData().setNonAttendanceActioned(slcData.getNonAttendanceActioned());
		this.getSlcData().setNonAttendanceDate(slcData.getNonAttendanceDate());
	}

	/**
	 * This method applies data from the GetCompleteCourssDetails service to the
	 * BursaryDeductions bean
	 */
	private void synchroniseBursaryDeductions() {
		this.getBursaryDeductions().release();
		com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.BursaryDeductions bursaryDeductions = this.getGetCompleteCourseDetails()
				.getResult().getCourseDetails().getBursaryDeduction();
		this.getBursaryDeductions().setBursaryDeduction(bursaryDeductions.getBursaryDeduction());
	}

	/**
	 * This is a utility method for returning todays date as a String
	 * 
	 * @return todaysDate
	 */
	private String determineTodaysDate() {
		Date today = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(today);
	}

	/**
	 * This method copies the value of the portlets preferences to the data
	 * items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getCourseDetails().getStud_crse_year_id());
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method synchronises the PrimaryKeysBean bean with the output of
	 * GetStudCrseYearPkeys, for use with other services
	 */
	private void synchronisePrimaryKeysBean() {
		this.getGetStudCrseYearPkeys().refresh();
		this.getCourseDetailsPrimaryKeys().setStud_ref_no(this.getGetStudCrseYearPkeys().getResult().getStud_ref_no());
		this.getCourseDetailsPrimaryKeys().setStud_session_id(this.getGetStudCrseYearPkeys().getResult().getStud_session_id());
		if (this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getWithdrawDate() != null
				&& this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getWithdrawDate().length() != 0) {
			this.setOriginalWithdrawalDate(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getWithdrawDate());
		}
		if (this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getLeaveOfAbsenceReturnDate() != null
				&& this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getLeaveOfAbsenceReturnDate().length() != 0) {
			this.setOriginalLeaveOfAbsenceReturnDate(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getLeaveOfAbsenceReturnDate());			
		}
		else {
			this.setOriginalLeaveOfAbsenceReturnDate(null);
		}
		if (this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getIsLeaveOfAbsenceNMSB() != null) {
			this.setOriginalLeaveOfAbsenceCheckboxValue(this.getGetCompleteCourseDetails().getResult().getCourseDetails().getCourse().getIsLeaveOfAbsenceNMSB());	
		}
		else {
			this.setOriginalLeaveOfAbsenceCheckboxValue(false);
		}
	}

	/**
	 * This method resets the portlets managed beans
	 */
	private void resetManagedBeans() {
		this.getTransaction().release();
		this.getValidation().release();
		this.getCourseDetailsPrimaryKeys().release();
		this.getCourseDetailsFlags().release();
		this.getSkillsDevelopmentScotland().release();
		this.getStudentType().release();
		this.getSuspend().release();
		this.getCourse().release();
		this.getRefusal().release();
		this.getSlcData().release();
		this.getBursaryDeductions().release();
		this.getCourseChangeDetails().release();
	}

	/**
	 * This method resets the error reporting outputs of the portlets web
	 * services
	 */
	private void resetServiceErrors() {
		this.getGetCourseDetailsMenuInfo().getResult().setError_boolean("false");
		this.getGetCourseDetailsMenuInfo().getResult().setError_text("");
		this.getGetCompleteCourseDetails().getResult().setError_boolean("false");
		this.getGetCompleteCourseDetails().getResult().setError_text("");
		this.getSetCourseDetails().getResult().setError_boolean("false");
		this.getSetCourseDetails().getResult().setError_text("");
		this.getInsertCourseDetails().getResult().setError_boolean("false");
		this.getInsertCourseDetails().getResult().setError_text("");
		this.getValidateCourseDetails().getResult().setError_boolean("false");
		this.getValidateCourseDetails().getResult().setError_text("");
		this.getGetStudCrseYearPkeys().getResult().setError_boolean("false");
		this.getGetStudCrseYearPkeys().getResult().setError_text("");
		this.getGetAvailableSessions().getResult().setError_boolean("false");
		this.getGetAvailableSessions().getResult().setError_text("");
		this.getGetCourseChangeInstDD().getResult().setError_boolean("false");
		this.getGetCourseChangeInstDD().getResult().setError_text("");
		this.getGetCourseChangeCrseDD().getResult().setError_boolean("false");
		this.getGetCourseChangeCrseDD().getResult().setError_text("");
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and
	 * sets the portlet flag to false
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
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
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.GetRWAMLOA_WSC getGetRWAMLOA()  {
		if (getRWAMLOA == null) {
		    getRWAMLOA = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.GetRWAMLOA_WSC)resolveExpression("#{GetRWAMLOA}");
		}
	
	    resolveDataBinding(GETRWAMLOA_PROPERTY_BINDINGS, getRWAMLOA, "getRWAMLOA", false, false);
		return getRWAMLOA;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setrwamloa_wsd.SetRWAMLOA_WSC getSetRWAMLOA()  {
		if (setRWAMLOA == null) {
		    setRWAMLOA = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setrwamloa_wsd.SetRWAMLOA_WSC)resolveExpression("#{SetRWAMLOA}");
		}
	
	    resolveDataBinding(SETRWAMLOA_PROPERTY_BINDINGS, setRWAMLOA, "setRWAMLOA", false, false);
		return setRWAMLOA;
	}

	public caf.war.STEPS_UI_CourseDetails.RwaMloa getRwaMloa()  {
		if (rwaMloa == null) {
		    rwaMloa = (caf.war.STEPS_UI_CourseDetails.RwaMloa)resolveExpression("#{RwaMloa}");
		}
	
	    resolveDataBinding(RWAMLOA_PROPERTY_BINDINGS, rwaMloa, "rwaMloa", false, false);
		return rwaMloa;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.GetInterruptionToStudy getGetInterruptionToStudy()  {
		if (getInterruptionToStudy == null) {
		    getInterruptionToStudy = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.GetInterruptionToStudy)resolveExpression("#{GetInterruptionToStudy}");
		}
	
	    resolveDataBinding(GETINTERRUPTIONTOSTUDY_PROPERTY_BINDINGS, getInterruptionToStudy, "getInterruptionToStudy", false, false);
		return getInterruptionToStudy;
	}

	public java.lang.Boolean getIsInterruptionToStudy()  {
		
		return isInterruptionToStudy;
	}
	
	public void setIsInterruptionToStudy(java.lang.Boolean isInterruptionToStudy)  {
		this.isInterruptionToStudy = isInterruptionToStudy;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getshortfallanddate_wsd.GetShortfallFlagAndDate getGetShortfallFlagAndDate()  {
		if (getShortfallFlagAndDate == null) {
		    getShortfallFlagAndDate = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getshortfallanddate_wsd.GetShortfallFlagAndDate)resolveExpression("#{GetShortfallFlagAndDate}");
		}
	
	    resolveDataBinding(GETSHORTFALLFLAGANDDATE_PROPERTY_BINDINGS, getShortfallFlagAndDate, "getShortfallFlagAndDate", false, false);
		return getShortfallFlagAndDate;
	}

	public java.lang.String getShortfallDate()  {
		
		return shortfallDate;
	}

	public void setShortfallDate(java.lang.String shortfallDate)  {
		this.shortfallDate = shortfallDate;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setinterruptiontostudy_wsd.SetInterruptionToStudy getSetInterruptionToStudy()  {
		if (setInterruptionToStudy == null) {
		    setInterruptionToStudy = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setinterruptiontostudy_wsd.SetInterruptionToStudy)resolveExpression("#{SetInterruptionToStudy}");
		}
	
	    resolveDataBinding(SETINTERRUPTIONTOSTUDY_PROPERTY_BINDINGS, setInterruptionToStudy, "setInterruptionToStudy", false, false);
		return setInterruptionToStudy;
	}

	private void setSessionCodeStr() {
		if (this.getGetCompleteCourseDetails() != null && this.getGetCompleteCourseDetails().getResult() != null && this.getGetCompleteCourseDetails().getResult().getCourseDetails() != null) {
			this.sessionCodeStr = this.getGetCompleteCourseDetails().getResult().getCourseDetails().getSessionCode();
		} 
	}
	
	public java.lang.String getSessionCodeStr()  {
		if (this.sessionCodeStr == null) {
			setSessionCodeStr();
		}
		return sessionCodeStr;
	}
	
	private void setSchemeType() {
		if (this.getCourse() != null && this.getCourse().getSchemeType() != null) {
			this.schemeType = this.getCourse().getSchemeType();
		} 		
	}
	
	public java.lang.String getSchemeType()  {
		if (this.schemeType == null || this.schemeType == "") {
			setSchemeType();
		}
		return schemeType;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setshortfallanddate_wsd.SetShortfallAndDate getSetShortfallAndDate()  {
		if (setShortfallAndDate == null) {
		    setShortfallAndDate = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.setshortfallanddate_wsd.SetShortfallAndDate)resolveExpression("#{SetShortfallAndDate}");
		}
	
	    resolveDataBinding(SETSHORTFALLANDDATE_PROPERTY_BINDINGS, setShortfallAndDate, "setShortfallAndDate", false, false);
		return setShortfallAndDate;
	}

	public java.lang.Boolean getShortfallIndicator()  {
		
		return shortfallIndicator;
	}

	public void setShortfallIndicator(java.lang.Boolean shortfallIndicator)  {
		
		this.shortfallIndicator = shortfallIndicator;
	}

	public String displayAttendanceDataWarning() {
		if (isInterruptionToStudy == true){
			createMessage("Course Details", "warning", "Please check the Attendance Override Checkbox in the Attendance Data Page");
		}
		return null;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAwardEndDDProvider()  {
		if (awardEndDDProvider == null) {
		    awardEndDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AwardEndDDProvider}");
		}
	
	    resolveDataBinding(AWARDENDDDPROVIDER_PROPERTY_BINDINGS, awardEndDDProvider, "awardEndDDProvider", false, false);
		return awardEndDDProvider;
	}



	
}