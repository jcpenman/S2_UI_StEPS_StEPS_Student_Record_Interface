package com.webmethods.caf.familystudents;

/**
 * @author Paddy
 *
 */

public class FamilyStudentsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.familystudents.FamilyStudents familyStudents = null;
	private java.lang.String stud_session_id;
	private java.lang.Boolean showFamilyStudents;
	private com.webmethods.caf.familystudents.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.familystudents.wsd.getfamilystudents_wsd.GetFamilyStudents_WSC getFamilyStudents = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider familyStudentsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	// DO NOT DELETE - USED ELSEWHERE
	private static final String[][] POPULATEFAMILYSTUDENTS_PROPERTY_BINDINGS = new String[][] {
	};

	private static final String[][] FAMILYSTUDENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{FamilyStudentsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.familystudents.wsd.getfamilystudents_wsd.FamilyStudent" },
			{ "#{FamilyStudentsProvider.rowVariable}", "familyStudent" },
			{ "#{FamilyStudentsProvider.array}", "#{FamilyStudentsDefaultviewView.getFamilyStudents.result.familyStudents}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETFAMILYSTUDENTS_PROPERTY_BINDINGS = new String[][] { { "#{getFamilyStudents.authCredentials.requiresAuth}", "true" },
			{ "#{getFamilyStudents.parameters.getFamilyStudents.studSessionId}", "#{FamilyStudentsDefaultviewView.stud_session_id}" },
			{ "#{getFamilyStudents.autoRefresh}", "false" }, { "#{getFamilyStudents.socketTimeout}", "300000" },
			{ "#{getFamilyStudents.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.FamilyStudents.WSD:getFamilyStudents_WSD" },
			{ "#{getFamilyStudents.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getFamilyStudents.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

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

	public com.webmethods.caf.familystudents.FamilyStudents getFamilyStudents() {
		if (familyStudents == null) {
			familyStudents = (com.webmethods.caf.familystudents.FamilyStudents) resolveExpression("#{FamilyStudents}");
		}
		return familyStudents;
	}

	public java.lang.String getStud_session_id() {

		return stud_session_id;
	}

	public void setStud_Session_Id(String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public java.lang.Boolean getShowFamilyStudents() {

		return showFamilyStudents;
	}

	public void setShowFamilyStudents(java.lang.Boolean showFamilyStudents) {
		this.showFamilyStudents = showFamilyStudents;
	}

	public com.webmethods.caf.familystudents.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = new com.webmethods.caf.familystudents.ClientSideError();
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

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.familystudents.wsd.getfamilystudents_wsd.GetFamilyStudents_WSC getGetFamilyStudents() {
		if (getFamilyStudents == null) {
			getFamilyStudents = (com.webmethods.caf.is.wsclient.steps_ui_student.familystudents.wsd.getfamilystudents_wsd.GetFamilyStudents_WSC) resolveExpression(
					"#{GetFamilyStudents}");
		}

		resolveDataBinding(GETFAMILYSTUDENTS_PROPERTY_BINDINGS, getFamilyStudents, "getFamilyStudents", false, false);
		return getFamilyStudents;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getFamilyStudentsProvider() {
		if (familyStudentsProvider == null) {
			familyStudentsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{FamilyStudentsProvider}");
		}

		resolveDataBinding(FAMILYSTUDENTSPROVIDER_PROPERTY_BINDINGS, familyStudentsProvider, "familyStudentsProvider", false, false);
		return familyStudentsProvider;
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
	 * Action method This method invokes the service to retrieve the family students available and updates the variable
	 * that determines if the table is to be shown
	 * 
	 * @return null
	 */
	public String populateFamilyStudents() {
		this.getGetFamilyStudents().refresh();
		if (this.getGetFamilyStudents().getResult() != null && this.getGetFamilyStudents().getResult().getFamilyStudents() != null
				&& this.getGetFamilyStudents().getResult().getFamilyStudents()[0] != null && this.getGetFamilyStudents().getResult().getFamilyStudents()[0].getStudRefNo() != null
				&& !this.getGetFamilyStudents().getResult().getFamilyStudents()[0].getStudRefNo().equalsIgnoreCase("")) {

			this.setShowFamilyStudents(true);
		} else {
			this.setShowFamilyStudents(false);
		}

		return null;
	}

	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the main getter
	 * services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		if (this.isNotAsyncCall()) {
			this.populateFamilyStudents();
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
	}

	/**
	 * This method resets the error reporting outputs of the portlets web services
	 */
	private void resetServiceErrors() {
		this.getGetFamilyStudents().getResult().setError_boolean("false");
		this.getGetFamilyStudents().getResult().setError_text("");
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
	 * This method copies the value of the portlets preferences to the data items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			// this.setStud_Session_Id(this.getFamilyStudents().getStud_session_id());
			stud_session_id = this.getFamilyStudents().getStud_session_id();
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

}