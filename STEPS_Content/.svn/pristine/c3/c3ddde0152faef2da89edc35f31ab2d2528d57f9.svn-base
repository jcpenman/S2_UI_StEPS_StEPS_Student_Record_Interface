package com.webmethods.caf.studyabroad;

/**
 * @author John
 *
 */

public class StudyAbroadDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http: //java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studyabroad.StudyAbroad studyAbroad = null;
	private java.lang.String stud_crse_year_id;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.studyabroad.ClientSideError clientSideError = null;
	private java.lang.Boolean isValidationMesagesPresent;
	private com.webmethods.caf.studyabroad.StudyAbroadInfo studyAbroadInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.GetStudyAbroadInfo_WSC getStudyAbroadInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.SetStudyAbroad_WSC setStudyAbroad = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.ValidateStudyAbroad_WSC validateStudyAbroad = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studentCountryProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.array}", "#{StudyAbroadDefaultviewView.validateStudyAbroad.result.validationMessages}" }, };
	private static final String[][] STUDYABROADINFO_PROPERTY_BINDINGS = new String[][] {};
	private java.lang.Boolean synchroniseStudyAbroad;
	private static final String[][] STUDENTCOUNTRYPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{studentCountryProvider.rowVariable}", "studentCountry" },
			{ "#{studentCountryProvider.valueBinding}", "#{studentCountry.country_code}" }, { "#{studentCountryProvider.labelBinding}", "#{studentCountry.long_name}" },
			{ "#{studentCountryProvider.array}", "#{StudyAbroadDefaultviewView.getStudyAbroadInfo.result.studentCountry}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDYABROADINFO_PROPERTY_BINDINGS = new String[][] { { "#{getStudyAbroadInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getStudyAbroadInfo.autoRefresh}", "false" },
			{ "#{getStudyAbroadInfo.parameters.getStudyAbroadInfo.stud_crse_year_id_in}", "#{StudyAbroadDefaultviewView.stud_crse_year_id}" },
			{ "#{getStudyAbroadInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudyAbroadInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudyAbroadInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudyAbroad.WSD:getStudyAbroadInfo_WSD" }, };
	private static final String[][] SETSTUDYABROAD_PROPERTY_BINDINGS = new String[][] { { "#{setStudyAbroad.authCredentials.requiresAuth}", "true" },
			{ "#{setStudyAbroad.parameters.setStudyAbroad.stud_crse_year_id}", "#{StudyAbroadDefaultviewView.stud_crse_year_id}" },
			{ "#{setStudyAbroad.parameters.setStudyAbroad.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setStudyAbroad.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setStudyAbroad.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setStudyAbroad.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudyAbroad.WSD:setStudyAbroad_WSD" }, };
	private static final String[][] VALIDATESTUDYABROAD_PROPERTY_BINDINGS = new String[][] { { "#{validateStudyAbroad.authCredentials.requiresAuth}", "true" },
			{ "#{validateStudyAbroad.parameters.validateStudyAbroad.stud_crse_year_id}", "#{StudyAbroadDefaultviewView.stud_crse_year_id}" },
			{ "#{validateStudyAbroad.parameters.validateStudyAbroad.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{validateStudyAbroad.parameters.validateStudyAbroad.validateStudyAbroad.session_code}",
					"#{StudyAbroadDefaultviewView.getStudyAbroadInfo.result.studyAbroad.session_code}" },
			{ "#{validateStudyAbroad.authCredentials.userName}", "Administrator" }, { "#{validateStudyAbroad.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateStudyAbroad.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudyAbroad.WSD:validateStudyAbroad_WSD" }, };
	private java.lang.String session_code;

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getStudyAbroadInfo().release();
			this.setSynchroniseStudyAbroad(true);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.studyabroad.StudyAbroad getStudyAbroad() {
		if (studyAbroad == null) {
			studyAbroad = (com.webmethods.caf.studyabroad.StudyAbroad) resolveExpression("#{StudyAbroad}");
		}
		return studyAbroad;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public com.webmethods.caf.studyabroad.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.studyabroad.ClientSideError) resolveExpression("#{ClientSideError}");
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

	public java.lang.Boolean getIsValidationMesagesPresent() {

		return isValidationMesagesPresent;
	}

	public void setIsValidationMesagesPresent(java.lang.Boolean isValidationMesagesPresent) {
		this.isValidationMesagesPresent = isValidationMesagesPresent;
	}

	public java.lang.Boolean getSynchroniseStudyAbroad() {

		return synchroniseStudyAbroad;
	}

	public void setSynchroniseStudyAbroad(java.lang.Boolean synchroniseStudyAbroad) {
		this.synchroniseStudyAbroad = synchroniseStudyAbroad;
	}

	public com.webmethods.caf.studyabroad.StudyAbroadInfo getStudyAbroadInfo() {
		if (studyAbroadInfo == null) {
			studyAbroadInfo = (com.webmethods.caf.studyabroad.StudyAbroadInfo) resolveExpression("#{StudyAbroadInfo}");
		}

		resolveDataBinding(STUDYABROADINFO_PROPERTY_BINDINGS, studyAbroadInfo, "studyAbroadInfo", false, false);
		return studyAbroadInfo;
	}

	public void setStudyAbroadInfo(com.webmethods.caf.studyabroad.StudyAbroadInfo studyAbroadInfo) {
		this.studyAbroadInfo = studyAbroadInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.GetStudyAbroadInfo_WSC getGetStudyAbroadInfo() {
		if (getStudyAbroadInfo == null) {
			getStudyAbroadInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.GetStudyAbroadInfo_WSC) resolveExpression(
					"#{GetStudyAbroadInfo}");
		}

		resolveDataBinding(GETSTUDYABROADINFO_PROPERTY_BINDINGS, getStudyAbroadInfo, "getStudyAbroadInfo", false, false);
		return getStudyAbroadInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.SetStudyAbroad_WSC getSetStudyAbroad() {
		if (setStudyAbroad == null) {
			setStudyAbroad = (com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.SetStudyAbroad_WSC) resolveExpression("#{SetStudyAbroad}");
		}

		resolveDataBinding(SETSTUDYABROAD_PROPERTY_BINDINGS, setStudyAbroad, "setStudyAbroad", false, false);
		return setStudyAbroad;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.ValidateStudyAbroad_WSC getValidateStudyAbroad() {
		if (validateStudyAbroad == null) {
			validateStudyAbroad = (com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.ValidateStudyAbroad_WSC) resolveExpression(
					"#{ValidateStudyAbroad}");
		}

		resolveDataBinding(VALIDATESTUDYABROAD_PROPERTY_BINDINGS, validateStudyAbroad, "validateStudyAbroad", false, false);
		return validateStudyAbroad;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudentCountryProvider() {
		if (studentCountryProvider == null) {
			studentCountryProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{StudentCountryProvider}");
		}

		resolveDataBinding(STUDENTCOUNTRYPROVIDER_PROPERTY_BINDINGS, studentCountryProvider, "studentCountryProvider", false, false);
		return studentCountryProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;
	}

	public String updateStudyAbroad() {
		this.setIsValidationMesagesPresent(false);
		this.updateValidateStudyAbroad();
		this.getValidateStudyAbroad().refresh();
		if (this.getValidateStudyAbroad().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateStudyAbroad().getResult().isIsValid()) {
				this.updateSetStudyAbroad();
				this.getSetStudyAbroad().refresh();
				if (this.getSetStudyAbroad().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.setSynchroniseStudyAbroad(true);
				} else {
					this.setSynchroniseStudyAbroad(false);
				}
			} else {
				this.setSynchroniseStudyAbroad(false);
				this.setIsValidationMesagesPresent(true);
			}
		} else {
			this.setSynchroniseStudyAbroad(false);
		}
		this.getGetStudyAbroadInfo().refresh();

		return null;
	}

	public String initialiseExchangeType() {
		this.getStudyAbroadInfo().getExchangeType().release();
		Boolean isERASMUSExchange = this.getGetStudyAbroadInfo().getResult().getStudyAbroad().isErasmus_out();
		Boolean isNonERASMUSExchange = this.getGetStudyAbroadInfo().getResult().getStudyAbroad().isNon_erasmus_exchange_out();

		if (isERASMUSExchange == false && isNonERASMUSExchange == false) {
			this.getStudyAbroadInfo().getExchangeType().setNonExchange(true);
		} else {
			this.getStudyAbroadInfo().getExchangeType().setErasmus(isERASMUSExchange);
			this.getStudyAbroadInfo().getExchangeType().setNonErasmus(isNonERASMUSExchange);
		}
		this.getStudyAbroadInfo().getExchangeType().refreshExchangeType();

		return null;
	}

	public String updateExchangeType() {
		this.setSynchroniseStudyAbroad(false);
		this.getStudyAbroadInfo().getExchangeType().changeExchangeType();

		return null;
	}

	public String synchroniseStudyAbroad() {
		this.getGetStudyAbroadInfo().refresh();
		if (this.getGetStudyAbroadInfo().getResult().getStudyAbroad().isStudy_abroad_out()) {
			this.setSynchroniseStudyAbroad(true);
			this.syncStudyAbroad();
		}
		return null;
	}

	public String resetStudyAbroad() {
		this.setSynchroniseStudyAbroad(false);
		this.getStudyAbroadInfo().release();

		return null;
	}

	public String clearValidationMessages() {
		this.resetSharedMessaging();
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		if (this.isNotAsyncCall()) {
			this.getGetStudyAbroadInfo().refresh();						
			this.setSession_code(this.getGetStudyAbroadInfo().getResult().getStudyAbroad().getSession_code());
			//log("Session Code: " + this.getSession_code());
		}
		this.syncStudyAbroad();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetServiceErrors();
		this.resetSharedMessaging();
	}

	private void updateSetStudyAbroad() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.StudyAbroad amendedStudyAbroad = this.getSetStudyAbroad().getParameters()
				.getSetStudyAbroad().getAmendedStudyAbroad();
		amendedStudyAbroad.setStudy_abroad_out(this.getStudyAbroadInfo().getIsStudyAbroad());
		amendedStudyAbroad.setStud_country_out(this.getStudyAbroadInfo().getStudyCountry());
		amendedStudyAbroad.setErasmus_out(this.getStudyAbroadInfo().getExchangeType().getErasmus());
		amendedStudyAbroad.setNon_erasmus_exchange_out(this.getStudyAbroadInfo().getExchangeType().getNonErasmus());
		amendedStudyAbroad.setStart_date_out(this.getStudyAbroadInfo().getStartDate());
		amendedStudyAbroad.setEnd_date_out(this.getStudyAbroadInfo().getEndDate());
	}

	private void updateValidateStudyAbroad() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.StudyAbroad validateStudyAbroad = this.getValidateStudyAbroad().getParameters()
				.getValidateStudyAbroad().getValidateStudyAbroad();
		validateStudyAbroad.setStudy_abroad_out(this.getStudyAbroadInfo().getIsStudyAbroad());
		validateStudyAbroad.setStud_country_out(this.getStudyAbroadInfo().getStudyCountry());
		validateStudyAbroad.setErasmus_out(this.getStudyAbroadInfo().getExchangeType().getErasmus());
		validateStudyAbroad.setNon_erasmus_exchange_out(this.getStudyAbroadInfo().getExchangeType().getNonErasmus());
		validateStudyAbroad.setStart_date_out(this.getStudyAbroadInfo().getStartDate());
		validateStudyAbroad.setEnd_date_out(this.getStudyAbroadInfo().getEndDate());

	}

	private void syncStudyAbroad() {

		if (this.getSynchroniseStudyAbroad()) {

			com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.getstudyabroadinfo_wsd.StudyAbroad studyAbroad = this.getGetStudyAbroadInfo().getResult()
					.getStudyAbroad();

			this.getStudyAbroadInfo().setIsStudyAbroad(studyAbroad.isStudy_abroad_out());
			this.getStudyAbroadInfo().setStudyCountry(studyAbroad.getStud_country_out());
			this.getStudyAbroadInfo().getExchangeType().setErasmus(studyAbroad.isErasmus_out());
			this.getStudyAbroadInfo().getExchangeType().setNonErasmus(studyAbroad.isNon_erasmus_exchange_out());
			this.getStudyAbroadInfo().getExchangeType().refreshExchangeType();
			this.getStudyAbroadInfo().setStartDate(studyAbroad.getStart_date_out());
			this.getStudyAbroadInfo().setEndDate(studyAbroad.getEnd_date_out());
		}
	}

	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getStudyAbroad().getStud_crse_year_id());
		} catch (Exception e) {
			log(e);
		}
	}

	private void resetServiceErrors() {
		this.getGetStudyAbroadInfo().getResult().setError_boolean("false");
		this.getGetStudyAbroadInfo().getResult().setError_text(null);
		this.getSetStudyAbroad().getResult().setError_boolean("false");
		this.getSetStudyAbroad().getResult().setError_text(null);
		this.getValidateStudyAbroad().getResult().setError_boolean("false");
		this.getValidateStudyAbroad().getResult().setError_text(null);
		this.setIsClientSideMessageRequested(false);
	}

	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
		this.setIsValidationMesagesPresent(false); // Stops validation message showing after a refresh
	}

	/**
	 * @param st
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}

	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	public java.lang.String getSession_code()  {
		
		return session_code;
	}

	public void setSession_code(java.lang.String session_code)  {
		this.session_code = session_code;
	}

}