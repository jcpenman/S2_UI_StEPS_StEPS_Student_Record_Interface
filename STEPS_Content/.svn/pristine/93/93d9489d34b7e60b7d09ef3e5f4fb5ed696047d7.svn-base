package com.webmethods.caf.studentincome;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.GenericDD;
import com.webmethods.portal.framework.impl.PortalServlet;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */



@ManagedBean(name = "StudentIncomeDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentIncome/default", beanType = BeanType.PAGE)
public class StudentIncomeDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studentincome.StudentIncome studentIncome = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.studentincome.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.studentincome.Validation validation = null;
	private com.webmethods.caf.studentincome.StudentIncomeFlags studentIncomeFlags = null;
	private com.webmethods.caf.studentincome.StudentIncomeDetails studentIncomeDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.GetMenuInfo_WSC getStudentIncomeMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.ValidateIncomeFlags_WSC validateIncomeFlags = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatestudentincome_wsd.ValidateStudentIncome_WSC validateStudentIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setstudentincome_wsd.SetStudentIncome_WSC setStudentIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.InsertStudentIncome_WSC insertStudentIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.DeleteStudentIncome_WSC deleteStudentIncome = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studIncomeDDProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider incomeTypesProvider = null;
	private static final String STUD_INCOME_TYPE_NONE = "0";

	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] VALIDATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTINCOMEFLAGS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTINCOMEDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] INCOMETYPESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{IncomeTypesProvider.rowType}", "com.webmethods.caf.studentincome.IncomeType" },
			{ "#{IncomeTypesProvider.rowVariable}", "incomeType" }, { "#{IncomeTypesProvider.list}", "#{StudentIncomeDefaultviewView.studentIncomeDetails.incomeTypes}" }, };
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.list}", "#{StudentIncomeDefaultviewView.validation.validationMessages}" }, };
	private static final String[][] STUDINCOMEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{studIncomeDDProvider.rowVariable}", "studIncomeDD" },
			{ "#{studIncomeDDProvider.valueBinding}", "#{studIncomeDD.value}" }, { "#{studIncomeDDProvider.labelBinding}", "#{studIncomeDD.label}" },
			{ "#{studIncomeDDProvider.array}", "#{StudentIncomeDefaultviewView.getStudentIncomeMenuInfo.result.studIncomeDD}" }, };

	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" }, };
	private static final String[][] GETSTUDENTINCOMEMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getStudentIncomeMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentIncomeMenuInfo.autoRefresh}", "false" }, { "#{getStudentIncomeMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentIncomeMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentIncomeMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getStudentIncomeMenuInfo_WSD" }, };
	private static final String[][] VALIDATEINCOMEFLAGS_PROPERTY_BINDINGS = new String[][] { { "#{validateIncomeFlags.authCredentials.requiresAuth}", "true" },
			{ "#{validateIncomeFlags.autoRefresh}", "false" },
			{ "#{validateIncomeFlags.parameters.validateIncomeFlags.studSessionId}", "#{StudentIncomeDefaultviewView.stud_session_id}" },
			{ "#{validateIncomeFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateIncomeFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateIncomeFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:validateIncomeFlags_WSD" }, };
	private static final String[][] VALIDATESTUDENTINCOME_PROPERTY_BINDINGS = new String[][] { { "#{validateStudentIncome.authCredentials.requiresAuth}", "true" },
			{ "#{validateStudentIncome.autoRefresh}", "false" }, { "#{validateStudentIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateStudentIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateStudentIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:validateStudentIncome_WSD" }, };
	private static final String[][] SETSTUDENTINCOME_PROPERTY_BINDINGS = new String[][] { { "#{setStudentIncome.authCredentials.requiresAuth}", "true" },
			{ "#{setStudentIncome.autoRefresh}", "false" }, { "#{setStudentIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setStudentIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setStudentIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setStudentIncome_WSD" }, };
	private static final String[][] INSERTSTUDENTINCOME_PROPERTY_BINDINGS = new String[][] { { "#{insertStudentIncome.authCredentials.requiresAuth}", "true" },
			{ "#{insertStudentIncome.autoRefresh}", "false" }, { "#{insertStudentIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertStudentIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertStudentIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:insertStudentIncome_WSD" }, };
	private static final String[][] DELETESTUDENTINCOME_PROPERTY_BINDINGS = new String[][] { { "#{deleteStudentIncome.authCredentials.requiresAuth}", "true" },
			{ "#{deleteStudentIncome.autoRefresh}", "false" },
			{ "#{deleteStudentIncome.parameters.deleteStudentIncome.userIn}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{deleteStudentIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{deleteStudentIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{deleteStudentIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:deleteStudentIncome_WSD" }, };
	private java.lang.String stud_Ref_No;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.GetCESBFlags_WSC getCESBFlags = null;
	private static final String[][] GETCESBFLAGS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCESBFlags.authCredentials.authenticationMethod}", "1"},
		{"#{getCESBFlags.authCredentials.requiresAuth}", "true"},
		{"#{getCESBFlags.autoRefresh}", "false"},
		{"#{getCESBFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getCESBFlags_WSD"},
		{"#{getCESBFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCESBFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCESBFlags.parameters.getCESBFlags.stud_ref_no_in}", "#{StudentIncomeDefaultviewView.stud_Ref_No}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.SetCESBFlags_WSC setCESBFlags = null;
	private static final String[][] SETCESBFLAGS_PROPERTY_BINDINGS = new String[][] {
		{"#{setCESBFlags.authCredentials.authenticationMethod}", "1"},
		{"#{setCESBFlags.authCredentials.requiresAuth}", "true"},
		{"#{setCESBFlags.autoRefresh}", "false"},
		{"#{setCESBFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setCESBFlags_WSD"},
		{"#{setCESBFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setCESBFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setCESBFlags.parameters.setCESBFlags.stud_ref_no_in}", "#{StudentIncomeDefaultviewView.stud_Ref_No}"},
		{"#{setCESBFlags.parameters.setCESBFlags.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private transient caf.war.STEPS_UI_StudentIncome.CesbInfo cesbInfo = null;
	private static final String[][] CESBINFO_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatecesbflags_wsd.ValidateCESBFlags_WSC validateCESBFlags = null;
	private static final String[][] VALIDATECESBFLAGS_PROPERTY_BINDINGS = new String[][] {
		{"#{validateCESBFlags.authCredentials.authenticationMethod}", "1"},
		{"#{validateCESBFlags.authCredentials.requiresAuth}", "true"},
		{"#{validateCESBFlags.autoRefresh}", "false"},
		{"#{validateCESBFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:validateCESBFlags_WSD"},
		{"#{validateCESBFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateCESBFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{validateCESBFlags.parameters.validateCESBFlags.stud_ref_no}", "#{StudentIncomeDefaultviewView.stud_Ref_No}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincomeflags_wsd.SetIncomeFlags_WSC setIncomeFlags = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.GetStudentIncomeInfo_WSC getStudentIncomeInfo = null;
	private static final String[][] SETINCOMEFLAGS_PROPERTY_BINDINGS = new String[][] {
		{"#{setIncomeFlags.authCredentials.authenticationMethod}", "1"},
		{"#{setIncomeFlags.authCredentials.requiresAuth}", "true"},
		{"#{setIncomeFlags.autoRefresh}", "false"},
		{"#{setIncomeFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setIncomeFlags_WSD"},
		{"#{setIncomeFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setIncomeFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setIncomeFlags.parameters.setIncomeFlags.studSessionId}", "#{StudentIncomeDefaultviewView.stud_session_id}"},
		{"#{setIncomeFlags.parameters.setIncomeFlags.userIn}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setIncomeFlags.parameters.setIncomeFlags.studRefNo}", "#{StudentIncomeDefaultviewView.stud_Ref_No}"},
	};
	private static final String[][] GETSTUDENTINCOMEINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentIncomeInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getStudentIncomeInfo.authCredentials.requiresAuth}", "true"},
		{"#{getStudentIncomeInfo.autoRefresh}", "false"},
		{"#{getStudentIncomeInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getStudentIncomeInfo_WSD"},
		{"#{getStudentIncomeInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudentIncomeInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudentIncomeInfo.parameters.getStudentIncomeInfo.studSessionId}", "#{StudentIncomeDefaultviewView.stud_session_id}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.GetBenIdsFromStudSession_WSC getBenIdsFromStudSession = null;
	private static final String[][] GETBENIDSFROMSTUDSESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenIdsFromStudSession.authCredentials.authenticationMethod}", "1"},
		{"#{getBenIdsFromStudSession.authCredentials.requiresAuth}", "true"},
		{"#{getBenIdsFromStudSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getBenIdsFromStudSession_WSD"},
		{"#{getBenIdsFromStudSession.parameters.getBenIdsFromStudSession.studSessionId}", "#{StudentIncomeDefaultviewView.stud_session_id}"},
		{"#{getBenIdsFromStudSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenIdsFromStudSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/*************************************************************************************************************************************************************
	private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] UPDATESTUDENTINCOMEFLAGS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTUPDATESTUDENTINCOMETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTINSERTSTUDENTINCOMETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTDELETESTUDENTINCOMETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PERFORMSTUDENTINCOMETYPETRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RESETVALIDATION_PROPERTY_BINDINGS = new String[][] {
	};

	 ***************************************************************************************************************************************************************/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.resetManagedBeans();
			this.getGetStudentIncomeMenuInfo().refresh();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.studentincome.StudentIncome getStudentIncome() {
		if (studentIncome == null) {
			studentIncome = (com.webmethods.caf.studentincome.StudentIncome) resolveExpression("#{StudentIncome}");
		}
		return studentIncome;
	}

	public java.lang.String getStud_session_id() {

		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public com.webmethods.caf.studentincome.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.studentincome.ClientSideError) resolveExpression("#{ClientSideError}");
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

	public com.webmethods.caf.studentincome.Validation getValidation() {
		if (validation == null) {
			validation = (com.webmethods.caf.studentincome.Validation) resolveExpression("#{Validation}");
		}

		resolveDataBinding(VALIDATION_PROPERTY_BINDINGS, validation, "validation", false, false);
		return validation;
	}

	public com.webmethods.caf.studentincome.StudentIncomeFlags getStudentIncomeFlags() {
		if (studentIncomeFlags == null) {
			studentIncomeFlags = (com.webmethods.caf.studentincome.StudentIncomeFlags) resolveExpression("#{StudentIncomeFlags}");
		}

		resolveDataBinding(STUDENTINCOMEFLAGS_PROPERTY_BINDINGS, studentIncomeFlags, "studentIncomeFlags", false, false);
		return studentIncomeFlags;
	}

	public com.webmethods.caf.studentincome.StudentIncomeDetails getStudentIncomeDetails() {
		if (studentIncomeDetails == null) {
			studentIncomeDetails = (com.webmethods.caf.studentincome.StudentIncomeDetails) resolveExpression("#{StudentIncomeDetails}");
		}

		resolveDataBinding(STUDENTINCOMEDETAILS_PROPERTY_BINDINGS, studentIncomeDetails, "studentIncomeDetails", false, false);
		return studentIncomeDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.GetMenuInfo_WSC getGetStudentIncomeMenuInfo() {
		if (getStudentIncomeMenuInfo == null) {
			getStudentIncomeMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.GetMenuInfo_WSC) resolveExpression(
					"#{GetStudentIncomeMenuInfo}");
		}

		resolveDataBinding(GETSTUDENTINCOMEMENUINFO_PROPERTY_BINDINGS, getStudentIncomeMenuInfo, "getStudentIncomeMenuInfo", false, false);
		return getStudentIncomeMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.ValidateIncomeFlags_WSC getValidateIncomeFlags() {
		if (validateIncomeFlags == null) {
			validateIncomeFlags = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.ValidateIncomeFlags_WSC) resolveExpression(
					"#{ValidateIncomeFlags}");
		}

		resolveDataBinding(VALIDATEINCOMEFLAGS_PROPERTY_BINDINGS, validateIncomeFlags, "validateIncomeFlags", false, false);
		return validateIncomeFlags;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatestudentincome_wsd.ValidateStudentIncome_WSC getValidateStudentIncome() {
		if (validateStudentIncome == null) {
			validateStudentIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatestudentincome_wsd.ValidateStudentIncome_WSC) resolveExpression(
					"#{ValidateStudentIncome}");
		}

		resolveDataBinding(VALIDATESTUDENTINCOME_PROPERTY_BINDINGS, validateStudentIncome, "validateStudentIncome", false, false);
		return validateStudentIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setstudentincome_wsd.SetStudentIncome_WSC getSetStudentIncome() {
		if (setStudentIncome == null) {
			setStudentIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setstudentincome_wsd.SetStudentIncome_WSC) resolveExpression("#{SetStudentIncome}");
		}

		resolveDataBinding(SETSTUDENTINCOME_PROPERTY_BINDINGS, setStudentIncome, "setStudentIncome", false, false);
		return setStudentIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.InsertStudentIncome_WSC getInsertStudentIncome() {
		if (insertStudentIncome == null) {
			insertStudentIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.InsertStudentIncome_WSC) resolveExpression(
					"#{InsertStudentIncome}");
		}

		resolveDataBinding(INSERTSTUDENTINCOME_PROPERTY_BINDINGS, insertStudentIncome, "insertStudentIncome", false, false);
		return insertStudentIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.DeleteStudentIncome_WSC getDeleteStudentIncome() {
		if (deleteStudentIncome == null) {
			deleteStudentIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.DeleteStudentIncome_WSC) resolveExpression(
					"#{DeleteStudentIncome}");
		}

		resolveDataBinding(DELETESTUDENTINCOME_PROPERTY_BINDINGS, deleteStudentIncome, "deleteStudentIncome", false, false);
		return deleteStudentIncome;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudIncomeDDProvider() {
		if (studIncomeDDProvider == null) {
			studIncomeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{StudIncomeDDProvider}");
		}

		resolveDataBinding(STUDINCOMEDDPROVIDER_PROPERTY_BINDINGS, studIncomeDDProvider, "studIncomeDDProvider", false, false);
		return studIncomeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getIncomeTypesProvider() {
		if (incomeTypesProvider == null) {
			incomeTypesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{IncomeTypesProvider}");
		}

		resolveDataBinding(INCOMETYPESPROVIDER_PROPERTY_BINDINGS, incomeTypesProvider, "incomeTypesProvider", false, false);
		return incomeTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	/**
	 * Action method This method creates a client side error with data in the ClientSideError managed bean
	 * 
	 * @return null
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	/**
	 * Action method This method validates and updates the Income Flags where appropriate. Any error messages are
	 * collected for presenting to the user
	 * 
	 * @return null
	 */
	public String updateStudentIncomeFlags() {
		
		this.resetValidation();
		this.updateValidateStudentIncomeFlagsParameters();
		this.getValidateIncomeFlags().refresh();
		if (this.getValidateIncomeFlags().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateIncomeFlags().getResult().getIsValid()) {
				this.updateSetStudentIncomeFlagsParameters();
				this.invokeSetIncomeFlags();
			} else {
				this.collectValidationMessages(this.getValidateIncomeFlags().getResult().getValidationMessages());
			}
		}
		return null;
	}

	/**
	 * Action method This method prepares the managed bean with data for editing by the user
	 * 
	 * @return null
	 */
	public String requestUpdateStudentIncomeType() {
		this.populateSelectedIncomeTypeManagedBean();

		return null;
	}

	/**
	 * Action method This method prepares the managed bean with data to be inserted by the user
	 * 
	 * @return null
	 */
	public String requestInsertStudentIncomeType() {
		this.createNewIncomeType();

		return null;
	}

	/**
	 * Action method This method prepares the managed bean for deleting a Income Type
	 * 
	 * @return null
	 */
	public String requestDeleteStudentIncomeType() {
		this.populateSelectedIncomeTypeManagedBean();

		return null;
	}

	/**
	 * This method resets the validation bean and performs the desired operation on the Student Income Type
	 * 
	 * @return null
	 */
	public String performStudentIncomeTypeTransaction() {
		this.resetValidation();
		this.performStudIncomeTypeTransaction();

		return null;
	}

	/**
	 * Action method This method resets the validation bean
	 * 
	 * @return null
	 */
	public String resetValidation() {
		this.getValidation().release();

		return null;
	}

	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the main student
	 * information getters service if the last request was synchronise and synchronising the student beans where
	 * appropriate.
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetBenIdsFromStudSession().refresh();
				
		//log("************************before render :"+ this.getStud_Ref_No() );
		//log("Student Session found " +this.getStud_session_id());

		if (this.isNotAsyncCall()) {
			this.getGetStudentIncomeInfo().refresh();
			this.syncIncomeFlags();
			this.syncIncomeTypes();
			this.getGetCESBFlags().refresh();
			this.syncCESBFlags();
			//log("Result foster " + this.getGetCESBFlags().getResult().getGetCESBFlagsOutput().getCARE_EXP_FOSTER());
			//log("REsult care leaver "+ this.getStudentIncomeFlags().getCareLeaver());
		}
		//log("YSB " + this.getStudentIncomeFlags().getYsbOverride());
		//log("ISB " + this.getStudentIncomeFlags().getIsbOverride());
		//log("Care Leaver " + this.getStudentIncomeFlags().getCareLeaver());
	}

	/**
	 * This method is responsible for resetting the shared messaging data and clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
		this.resetServiceErrors();

	}

	/**
	 * This method copies data from the managed bean to the parameters of ValidateStudentIncomeFlags
	 */
	private void updateValidateStudentIncomeFlagsParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.ComplexStudentIncomeFlags csif = this.getValidateIncomeFlags().getParameters()
				.getValidateIncomeFlags().getValidateStudentIncomeFlags();
		csif.setStudentHEIBursaryConsent(this.getStudentIncomeFlags().getStudentHEIBursaryConsent());
		csif.setBenefactorExempt(this.getStudentIncomeFlags().getBenefactorExempt());
		csif.setYSBOverride(this.getStudentIncomeFlags().getYsbOverride());
		csif.setISBOverride(this.getStudentIncomeFlags().getIsbOverride());
		csif.setCareLeaver(this.getStudentIncomeFlags().getCareLeaver());
		csif.setEstranged(this.getStudentIncomeFlags().getEstranged());
		csif.setEstrangedEvidence(this.getStudentIncomeFlags().getEstrangedEvidence());

		
		
	}

	/**
	 * This method copies data from the managed bean to the parameters of SetStudentIncomeFlags
	 */
	private void updateSetStudentIncomeFlagsParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincomeflags_wsd.ComplexStudentIncomeFlags csif = this.getSetIncomeFlags().getParameters().getSetIncomeFlags()
				.getAmendedStudentIncomeFlags();
		csif.setStudentHEIBursaryConsent(this.getStudentIncomeFlags().getStudentHEIBursaryConsent());
		csif.setBenefactorExempt(this.getStudentIncomeFlags().getBenefactorExempt());
		csif.setYSBOverride(this.getStudentIncomeFlags().getYsbOverride());
		csif.setISBOverride(this.getStudentIncomeFlags().getIsbOverride());
		csif.setCareLeaver(this.getStudentIncomeFlags().getCareLeaver());
		csif.setEstranged(this.getStudentIncomeFlags().getEstranged());
		csif.setEstrangedEvidence(this.getStudentIncomeFlags().getEstrangedEvidence());
	}

	
	private boolean checkCESB(){
		//if(str != null && !str.isEmpty())
		
		if(this.getCesbInfo().getFoster_care()==false && this.getCesbInfo().getRes_care()==false 
				&& this.getCesbInfo().getHome_care()==false && this.getCesbInfo().getKinship_care_la()==false
				&& this.getCesbInfo().getKinship_care_no_la()==false && this.getCesbInfo().getOther_care()==false
				&& this.getCesbInfo().getOther_details().isEmpty()
				&& this.getCesbInfo().getCare_start_age().isEmpty()
				&& this.getCesbInfo().getCare_end_age().isEmpty()){
			return false;
		}
		else
		{
		return true;
		}
	}
	
	
	/**
	 * This method invokes SetIncomeFlags and if no errors returned, synchronises the data with the managed bean
	 */
	private void invokeSetIncomeFlags() {
		//This part of the method is to check if CE - Eligible for bursary is updated and un-ticked but CSEB data exist.  
		boolean CESBexist=false;
				
		if(this.getGetStudentIncomeInfo().getResult().getStudentIncomeFlags().getCareLeaver()==true &&
				this.getSetIncomeFlags().getParameters().getSetIncomeFlags().getAmendedStudentIncomeFlags().getCareLeaver()==false
				&& this.checkCESB()){
			CESBexist= true;
			//log("****************CSEBexist value is " + CESBexist);
		}
		
		//log("CAre leaver old value " + this.getGetStudentIncomeInfo().getResult().getStudentIncomeFlags().isCareLeaver());
		//log("CAre leaver new value " + this.getSetIncomeFlags().getParameters().getSetIncomeFlags().getAmendedStudentIncomeFlags().getCareLeaver());
		// 
		//
		
		
		
		this.getSetIncomeFlags().refresh();
		if (this.getSetIncomeFlags().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getGetStudentIncomeInfo().refresh();
			this.syncIncomeFlags();
			if(!CESBexist){
			this.createMessage("Student Income", "success", "Income flags and/or amounts updated, you should now recalculate the award");
			}
			else{
			this.createMessage("Student Income", "success", "Unchecking the 'Care Experienced-Eligible for Bursary' box will change this student's entitlement. Please Check.");
			}
		}
	}

	/**
	 * This method synchronises the data between the output of the getter service and the managed bean
	 */
	private void syncIncomeFlags() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.ComplexStudentIncomeFlags csif = this.getGetStudentIncomeInfo().getResult()
				.getStudentIncomeFlags();
		this.getStudentIncomeFlags().setStudentHEIBursaryConsent(csif.getStudentHEIBursaryConsent());
		this.getStudentIncomeFlags().setBenefactorExempt(csif.getBenefactorExempt());
		this.getStudentIncomeFlags().setYsbOverride(csif.getYSBOverride());
		this.getStudentIncomeFlags().setIsbOverride(csif.getISBOverride());
		this.getStudentIncomeFlags().setCareLeaver(csif.getCareLeaver());
		this.getStudentIncomeFlags().setEstranged(csif.getEstranged());
		this.getStudentIncomeFlags().setEstrangedEvidence(csif.getEstrangedEvidence());
	}

	/**
	 * This method prepares the StudentIncomeDetails children beans for the forthcoming transaction
	 */
	private void prepareTransactionsManagedBeans() {
		this.getStudentIncomeDetails().getSelectedIncomeType().release();
		this.getStudentIncomeDetails().getTransaction().release();
		this.getStudentIncomeDetails().getTransaction().setTransactionType(this.getTransactionType());
	}

	/**
	 * This method clears and populates the Selected Income Type managed bean
	 */
	private void populateSelectedIncomeTypeManagedBean() {
		String studIncomeId = this.getStudIncomeId();
		this.prepareTransactionsManagedBeans();
		this.retrieveExistingIncomeType(studIncomeId);
	}

	/**
	 * This method creates a blank Student income type record in the managed bean for amending
	 */
	private void createNewIncomeType() {
		this.prepareTransactionsManagedBeans();
		this.getStudentIncomeDetails().getSelectedIncomeType().setStudSessionId(this.getStud_session_id());
		this.getStudentIncomeDetails().getSelectedIncomeType().setLastUpdatedBy(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
		this.getStudentIncomeDetails().getSelectedIncomeType().setLastUpdatedOn(this.determineTodaysDate());
	}

	/**
	 * This method copies the Income Type record associated with the passed studIncomeId to the managed bean
	 * 
	 * @param studIncomeId
	 */
	private void retrieveExistingIncomeType(String studIncomeId) {
		for (IncomeType it : this.getStudentIncomeDetails().getIncomeTypes()) {
			if (it.getStudIncomeId().equalsIgnoreCase(studIncomeId)) {
				this.getStudentIncomeDetails().getSelectedIncomeType().setStudIncomeId(studIncomeId);
				this.getStudentIncomeDetails().getSelectedIncomeType().setStudSessionId(this.getStud_session_id());
				this.getStudentIncomeDetails().getSelectedIncomeType().setIncomeType(it.getIncomeType());
				this.getStudentIncomeDetails().getSelectedIncomeType().setIncomeTypeDescription(this.convertIncomeTypeToDescription(it.getIncomeType()));
				this.getStudentIncomeDetails().getSelectedIncomeType().setAmount(this.formatCurrency(it.getAmount()));
				this.getStudentIncomeDetails().getSelectedIncomeType().setLastUpdatedBy(it.getLastUpdatedBy());
				this.getStudentIncomeDetails().getSelectedIncomeType().setLastUpdatedOn(it.getLastUpdatedOn());
				break;
			}
		}
	}

	/**
	 * This method validates and updates/inserts an Income Type where appropriate. Any error messages are collected for
	 * presenting to the user
	 * 
	 * @param transactionType
	 */
	private void performStudIncomeTypeTransaction() {
		this.updateValidateStudentIncomeParameters();
		this.getValidateStudentIncome().refresh();

		if (this.isStudentIncomeTypeValidationSuccessful()) {
			if (this.isCurrentStudentIncomeTypeTransactionValid()) {
				if (this.getStudentIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("UPDATE")
						&& this.getStudentIncomeDetails().getSelectedIncomeType().getStudIncomeId().length() > 1) {
					this.updateSetStudentIncomeParameters();
					this.invokeSetStudentIncome();
				} else if (this.getStudentIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("INSERT") || this.isFirstInsert()) {
					this.updateInsertStudentIncomeParameters();
					this.invokeInsertStudentIncome();

					// Ranj Benning - Defect 151 - delete any income types that were just placeholders to indicate
					// 'NONE' (no student income records)
					ArrayList<IncomeType> incomeTypes = this.getStudentIncomeDetails().getIncomeTypes();
					if (incomeTypes != null && incomeTypes.size() > 0) {
						for (int i = 0; i < incomeTypes.size(); i++) {
							IncomeType tmpIncomeType = incomeTypes.get(i);
							if (tmpIncomeType.getIncomeType().equalsIgnoreCase(STUD_INCOME_TYPE_NONE)) {
								this.getDeleteStudentIncome().getParameters().getDeleteStudentIncome().setStudIncomeId(tmpIncomeType.getStudIncomeId());
								this.invokeDeleteStudentIncome();
								break;
							}
						}
					}

				} else { // if(this.getStudentIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("DELETE"))
					this.updateDeleteStudentIncomeParameters();
					this.invokeDeleteStudentIncome();
				}
			} else {
				this.collectValidationMessages(this.getValidateStudentIncome().getResult().getValidationMessages());
			}
			this.getStudentIncomeDetails().getTransaction().setTransactionComplete(true);
		}
	}

	/**
	 * This method copies data from the managed bean to the parameters of ValidateStudentIncome
	 */
	private void updateValidateStudentIncomeParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatestudentincome_wsd.ComplexStudentIncome csi = this.getValidateStudentIncome().getParameters()
				.getValidateStudentIncome().getValidateStudentIncome();
		csi.setStudIncomeId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudIncomeId());
		csi.setStudSessionId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudSessionId());
		csi.setIncomeType(this.getStudentIncomeDetails().getSelectedIncomeType().getIncomeType());
		csi.setAmount(this.getStudentIncomeDetails().getSelectedIncomeType().getAmount());
		csi.setLastUpdatedBy(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
	}

	/**
	 * This method copies data from the managed bean to the parameters of SetStudentIncome
	 */
	private void updateSetStudentIncomeParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setstudentincome_wsd.ComplexStudentIncome csi = this.getSetStudentIncome().getParameters().getSetStudentIncome()
				.getAmendedStudentIncome();
		csi.setStudIncomeId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudIncomeId());
		csi.setStudSessionId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudSessionId());
		csi.setIncomeType(this.getStudentIncomeDetails().getSelectedIncomeType().getIncomeType());
		csi.setAmount(this.getStudentIncomeDetails().getSelectedIncomeType().getAmount());
		csi.setLastUpdatedBy(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
	}

	/**
	 * This method invokes SetStudentIncome and if no errors returned, synchronises the data with the managed bean
	 */
	private void invokeSetStudentIncome() {
		this.getSetStudentIncome().refresh();
		if (this.getSetStudentIncome().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getGetStudentIncomeInfo().refresh();
			this.syncIncomeTypes();
		}
	}

	/**
	 * This method copies data from the managed bean to the parameters of InsertStudentIncome
	 */
	private void updateInsertStudentIncomeParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.ComplexStudentIncome csi = this.getInsertStudentIncome().getParameters()
				.getInsertStudentIncome().getNewStudentIncome();
		csi.setStudIncomeId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudIncomeId());
		csi.setStudSessionId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudSessionId());
		csi.setIncomeType(this.getStudentIncomeDetails().getSelectedIncomeType().getIncomeType());
		csi.setAmount(this.getStudentIncomeDetails().getSelectedIncomeType().getAmount());
		csi.setLastUpdatedBy(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
	}

	/**
	 * This method invokes InsertStudentIncome and if no errors returned, synchronises the data with the managed bean
	 */
	private void invokeInsertStudentIncome() {
		this.getInsertStudentIncome().refresh();
		if (this.getInsertStudentIncome().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getGetStudentIncomeInfo().refresh();
			this.syncIncomeTypes();
		}
	}

	/**
	 * This method copies data from the managed bean to the parameters of DeleteStudentIncome
	 */
	private void updateDeleteStudentIncomeParameters() {
		this.getDeleteStudentIncome().getParameters().getDeleteStudentIncome().setStudIncomeId(this.getStudentIncomeDetails().getSelectedIncomeType().getStudIncomeId());
	}

	/**
	 * This method invokes DeleteStudentIncome and if no errors returned, synchronises the data with the managed bean
	 */
	private void invokeDeleteStudentIncome() {
		this.getDeleteStudentIncome().refresh();
		if (this.getDeleteStudentIncome().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getGetStudentIncomeInfo().refresh();
			this.syncIncomeTypes();
		}
	}

	/**
	 * This service synchronises the data between the output of the getter service and the managed bean
	 */
	private void syncIncomeTypes() {
		if (this.getGetStudentIncomeInfo().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getStudentIncomeDetails().release();
			com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.ComplexStudentIncome[] studentIncomeTypes = this.getGetStudentIncomeInfo()
					.getResult().getStudentIncome();
			for (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.ComplexStudentIncome csi : studentIncomeTypes) {
				com.webmethods.caf.studentincome.IncomeType it = new com.webmethods.caf.studentincome.IncomeType();
				it.setStudIncomeId(csi.getStudIncomeId());
				it.setStudSessionId(csi.getStudSessionId());
				it.setIncomeType(csi.getIncomeType());
				it.setIncomeTypeDescription(this.convertIncomeTypeToDescription(csi.getIncomeType()));
				it.setAmount(csi.getAmount());
				it.setLastUpdatedBy(csi.getLastUpdatedBy());
				it.setLastUpdatedOn(csi.getLastUpdatedOn());
				this.getStudentIncomeDetails().getIncomeTypes().add(it);
			}
			this.getStudentIncomeDetails().updateTotal();
		}
	}

	/**
	 * Get passed studIncomeId control parameter
	 */
	private String getStudIncomeId() {
		return PortalServlet.getCurrentRequest().getParameter("studIncomeId");
	}

	/**
	 * Get passed transactionType control parameter
	 */
	private String getTransactionType() {
		return PortalServlet.getCurrentRequest().getParameter("transactionType");
	}

	/**
	 * @return
	 */
	private boolean isFirstInsert() {
		return this.getStudentIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("UPDATE")
				&& this.getStudentIncomeDetails().getSelectedIncomeType().getStudIncomeId().length() == 0;
	}

	/**
	 * Returns the value of the error reporting output of ValidateStudentIncome or true, if the transaction isn't
	 * validated
	 * 
	 * @return boolean
	 */
	private boolean isStudentIncomeTypeValidationSuccessful() {
		return this.getValidateStudentIncome().getResult().getError_boolean().equalsIgnoreCase("false")
				|| this.getStudentIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("DELETE");
	}

	/**
	 * Returns the value of the validation output of ValidateStudentIncome or true, if the transaction isn't validated
	 * 
	 * @return boolean
	 */
	private boolean isCurrentStudentIncomeTypeTransactionValid() {
		return this.getValidateStudentIncome().getResult().isIsValid() || this.getStudentIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("DELETE");
	}

	/**
	 * This method converts the Income Type Id to the appropriate description
	 */
	private String convertIncomeTypeToDescription(String studIncomeTypeId) {
		String description = "";
		for (GenericDD incomeType : this.getGetStudentIncomeMenuInfo().getResult().getStudIncomeDD()) {
			if (incomeType.getValue().equalsIgnoreCase(studIncomeTypeId))
				description = incomeType.getLabel();
		}
		return description;
	}

	/**
	 * This method copies the validation messages passed to the portlets Validation bean
	 * 
	 * @param validationMessages
	 */
	private void collectValidationMessages(String[] validationMessages) {
		this.resetValidation();
		this.getValidation().setIsValid(false);
		for (int i = 0; i < validationMessages.length; i++) {
			this.getValidation().getValidationMessages().add(validationMessages[i]);
		}
	}

	/**
	 * This method copies the validation messages passed to the portlets Validation bean
	 * 
	 * @param validationMessages
	 */
	private void collectValidationCSEBMessages(String[] validationMessages) {
		this.resetValidation();
		this.getValidation().setIsCESBValid(false);
		for (int i = 0; i < validationMessages.length; i++) {
			this.getValidation().getValidationMessages().add(validationMessages[i]);
		}
	}

	
	/**
	 * This method copies the value of the portlets preferences to the data items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.setStud_session_id(this.getStudentIncome().getStud_session_id());
			this.setStud_Ref_No(this.getStudentIncome().getStud_ref_no());
			//log("From instance value "+ this.getStudentIncome().getStud_ref_no());
		} catch (Exception e) {
			log(e);
		}

	}

	/**
	 * This method resets the portlets managed beans
	 */
	private void resetManagedBeans() {
		this.getValidation().release();
		this.getStudentIncomeFlags().release();
		this.getStudentIncomeDetails().release();
	}

	/**
	 * This method resets the error reporting outputs of the portlets web services
	 */
	private void resetServiceErrors() {
		this.getGetStudentIncomeMenuInfo().getResult().setError_boolean("false");
		this.getGetStudentIncomeMenuInfo().getResult().setError_text("");
		this.getGetStudentIncomeInfo().getResult().setError_boolean("false");
		this.getGetStudentIncomeInfo().getResult().setError_text("");
		this.getSetIncomeFlags().getResult().setError_boolean("false");
		this.getSetIncomeFlags().getResult().setError_text("");
		this.getValidateIncomeFlags().getResult().setError_boolean("false");
		this.getValidateIncomeFlags().getResult().setError_text("");
		this.getSetStudentIncome().getResult().setError_boolean("false");
		this.getSetStudentIncome().getResult().setError_text("");
		this.getInsertStudentIncome().getResult().setError_boolean("false");
		this.getInsertStudentIncome().getResult().setError_text("");
		this.getDeleteStudentIncome().getResult().setError_boolean("false");
		this.getDeleteStudentIncome().getResult().setError_text("");
		this.getValidateStudentIncome().getResult().setError_boolean("false");
		this.getValidateStudentIncome().getResult().setError_text("");
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and sets the portlet flag to false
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
	 * This utility method returns a passed numeric String in currency format
	 * 
	 * @param unformattedNumber
	 * @return String
	 */
	private String formatCurrency(String unformattedNumber) {
		if (unformattedNumber == null || unformattedNumber.equals("")) {
			unformattedNumber = "0";
		}
		Double number = new Double(unformattedNumber);

		NumberFormat numberFormat = NumberFormat.getInstance();
		numberFormat.setMinimumIntegerDigits(1);
		numberFormat.setMinimumFractionDigits(2);
		numberFormat.setMaximumFractionDigits(2);
		numberFormat.setGroupingUsed(false);
		return numberFormat.format(number);
	}

	/**
	 * This is a utility method for returning todays date as a String
	 */
	private String determineTodaysDate() {
		Date today = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(today);
	}

	/**
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	/**
	 * Action Event Handler for the control with id='incomeTypeTransactionCancelButton'
	 */
	public String incomeTypeTransactionCancelButton_action() {
		this.resetValidation();
		this.getStudentIncomeDetails().getTransaction().setTransactionComplete(false);
		return null;
	}

	public java.lang.String getStud_Ref_No()  {
		
		return stud_Ref_No;
	}

	public void setStud_Ref_No(java.lang.String stud_Ref_No)  {
		this.stud_Ref_No = stud_Ref_No;
	}

	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String updateCESBFlags_action() {

		this.resetValidation();
		//This part will contain validation and of for CESBFlags
		this.updateValidateStudentCESBFlagsParameters();
		this.getValidateCESBFlags().refresh();

		if(this.getValidateCESBFlags().getResult().getError_boolean().equalsIgnoreCase("false")){
			if(this.getValidateCESBFlags().getResult().getIsValid()){
				this.updateSetStudentCESBFlagsParameters();
				this.getSetCESBFlags().refresh();
				if(this.getGetStudentIncomeInfo().getResult().getStudentIncomeFlags().getCareLeaver()==true)
					{
					this.createMessage("Student CESB Details ", "success", "Care Experienced Details updated.");
					}
				else
					{
					this.createMessage("Student CESB Details ", "success", "'Care experienced Evidence' has been updated, but the 'Care Experienced - Eligible for Bursary' checkbox has not been ticked. Please check.");
					}
			}
			else
			{
				this.collectValidationCSEBMessages(this.getValidateCESBFlags().getResult().getValidationMessages());
			}
		}
		return null;
	}
	

	/**
	 * This method copies data from the managed bean to the parameters of SetStudentCSEBFlags
	 */
	private void updateValidateStudentCESBFlagsParameters() {
		
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatecesbflags_wsd.CESBFlags CESBValidate = this.getValidateCESBFlags().getParameters().getValidateCESBFlags().getValidateCESBFlags();
		
		CESBValidate.setForster_care(this.getCesbInfo().getFoster_care());
		CESBValidate.setRes_care(this.getCesbInfo().getRes_care());
		CESBValidate.setKinship_care_la(this.getCesbInfo().getKinship_care_la());
		CESBValidate.setKinship_care_no_la(this.getCesbInfo().getKinship_care_no_la());
		CESBValidate.setHome_care(this.getCesbInfo().getHome_care());
		CESBValidate.setOther_care(this.getCesbInfo().getOther_care());
		CESBValidate.setOther_details(this.getCesbInfo().getOther_details());
		CESBValidate.setCare_start_age(this.getCesbInfo().getCare_start_age());
		CESBValidate.setCare_end_age(this.getCesbInfo().getCare_end_age());
		CESBValidate.setEvid_received_care(this.getCesbInfo().getEvid_received_care());
		
	}


	/**
	 * This method copies data from the managed bean to the parameters of SetStudentCSEBFlags
	 */
	private void updateSetStudentCESBFlagsParameters() {
		
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.CESBFlags CESBUpdate = this.getSetCESBFlags().getParameters().getSetCESBFlags().getCESBFlags();  
		
		CESBUpdate.setForster_care(this.getCesbInfo().getFoster_care());
		CESBUpdate.setRes_care(this.getCesbInfo().getRes_care());
		CESBUpdate.setKinship_care_la(this.getCesbInfo().getKinship_care_la());
		CESBUpdate.setKinship_care_no_la(this.getCesbInfo().getKinship_care_no_la());
		CESBUpdate.setHome_care(this.getCesbInfo().getHome_care());
		CESBUpdate.setOther_care(this.getCesbInfo().getOther_care());
		CESBUpdate.setOther_details(this.getCesbInfo().getOther_details());
		CESBUpdate.setCare_start_age(this.getCesbInfo().getCare_start_age());
		CESBUpdate.setCare_end_age(this.getCesbInfo().getCare_end_age());
		CESBUpdate.setEvid_received_care(this.getCesbInfo().getEvid_received_care());
		
	}


	/**
	 * This method synchronises the data between the output of the getter service and the managed bean
	 */
	private void syncCESBFlags() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.CESBFlags  CESBInfo = this.getGetCESBFlags().getResult().getCESBFlags();
				
		this.getCesbInfo().setFoster_care(CESBInfo.getForster_care());
		this.getCesbInfo().setRes_care(CESBInfo.getRes_care());
		this.getCesbInfo().setKinship_care_la(CESBInfo.getKinship_care_la());
		this.getCesbInfo().setKinship_care_no_la(CESBInfo.getKinship_care_no_la()); 
		this.getCesbInfo().setHome_care(CESBInfo.getHome_care()); 
		this.getCesbInfo().setOther_care(CESBInfo.getOther_care()); 
		this.getCesbInfo().setOther_details(CESBInfo.getOther_details());
		this.getCesbInfo().setCare_start_age(CESBInfo.getCare_start_age());
		this.getCesbInfo().setCare_end_age(CESBInfo.getCare_end_age()); 
		this.getCesbInfo().setEvid_received_care(CESBInfo.getEvid_received_care()); 
		
	}
	
	
//DELETE IMPLEMENTED AS PART OF UPDATE NOW.
//	/**
//	 * Action Event Handler for the control with id='button'
//	 */
//	public String deleteCESBFlags_action() {
//
//		this.resetValidation();
//
//		this.deleteSetStudentCESBFlagsParameters();
//		this.getSetCESBFlags().refresh();
//		if(this.getSetCESBFlags().getResult().getError_boolean().equalsIgnoreCase("false"))
//			{
//			this.createMessage("Student CESB Details ", "success", "Care Experienced Details updated.");
//			}
//		return null;
//	}
//	
//	/**
//	 * This method copies data from the managed bean to the parameters of SetStudentCSEBFlags
//	 */
//	private void deleteSetStudentCESBFlagsParameters() {
//		
//		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.CESBFlags CESBDelete = this.getSetCESBFlags().getParameters().getSetCESBFlags().getCESBFlags();  
//		
//		CESBDelete.setForster_care(false);
//		CESBDelete.setRes_care(false);
//		CESBDelete.setKinship_care_la(false);
//		CESBDelete.setKinship_care_no_la(false);
//		CESBDelete.setHome_care(false);
//		CESBDelete.setOther_care(false);
//		CESBDelete.setOther_details("");
//		CESBDelete.setCare_start_age("");
//		CESBDelete.setCare_end_age("");
//		CESBDelete.setEvid_received_care(false);
//		
//	}
//
//	
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.GetCESBFlags_WSC getGetCESBFlags()  {
		if (getCESBFlags == null) {
		    getCESBFlags = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.GetCESBFlags_WSC)resolveExpression("#{GetCESBFlags}");
		}
	
	    resolveDataBinding(GETCESBFLAGS_PROPERTY_BINDINGS, getCESBFlags, "getCESBFlags", false, false);
		return getCESBFlags;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.SetCESBFlags_WSC getSetCESBFlags()  {
		if (setCESBFlags == null) {
		    setCESBFlags = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.SetCESBFlags_WSC)resolveExpression("#{SetCESBFlags}");
		}
	
	    resolveDataBinding(SETCESBFLAGS_PROPERTY_BINDINGS, setCESBFlags, "setCESBFlags", false, false);
		return setCESBFlags;
	}

	public caf.war.STEPS_UI_StudentIncome.CesbInfo getCesbInfo()  {
		if (cesbInfo == null) {
		    cesbInfo = (caf.war.STEPS_UI_StudentIncome.CesbInfo)resolveExpression("#{CesbInfo}");
		}
	
	    resolveDataBinding(CESBINFO_PROPERTY_BINDINGS, cesbInfo, "cesbInfo", false, false);
		return cesbInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatecesbflags_wsd.ValidateCESBFlags_WSC getValidateCESBFlags()  {
		if (validateCESBFlags == null) {
		    validateCESBFlags = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatecesbflags_wsd.ValidateCESBFlags_WSC)resolveExpression("#{ValidateCESBFlags}");
		}
	
	    resolveDataBinding(VALIDATECESBFLAGS_PROPERTY_BINDINGS, validateCESBFlags, "validateCESBFlags", false, false);
		return validateCESBFlags;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincomeflags_wsd.SetIncomeFlags_WSC getSetIncomeFlags()  {
		if (setIncomeFlags == null) {
		    setIncomeFlags = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincomeflags_wsd.SetIncomeFlags_WSC)resolveExpression("#{SetIncomeFlags}");
		}
	
	    resolveDataBinding(SETINCOMEFLAGS_PROPERTY_BINDINGS, setIncomeFlags, "setIncomeFlags", false, false);
		return setIncomeFlags;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.GetStudentIncomeInfo_WSC getGetStudentIncomeInfo()  {
		if (getStudentIncomeInfo == null) {
		    getStudentIncomeInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.GetStudentIncomeInfo_WSC)resolveExpression("#{GetStudentIncomeInfo}");
		}
	
	    resolveDataBinding(GETSTUDENTINCOMEINFO_PROPERTY_BINDINGS, getStudentIncomeInfo, "getStudentIncomeInfo", false, false);
		return getStudentIncomeInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.GetBenIdsFromStudSession_WSC getGetBenIdsFromStudSession()  {
		if (getBenIdsFromStudSession == null) {
		    getBenIdsFromStudSession = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.GetBenIdsFromStudSession_WSC)resolveExpression("#{GetBenIdsFromStudSession}");
		}
	
	    resolveDataBinding(GETBENIDSFROMSTUDSESSION_PROPERTY_BINDINGS, getBenIdsFromStudSession, "getBenIdsFromStudSession", false, false);
		return getBenIdsFromStudSession;
	}

}