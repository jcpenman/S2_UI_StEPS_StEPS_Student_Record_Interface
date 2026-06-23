/**
 * 
 */
package com.webmethods.caf.documentregister;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Paddy
 *
 */

public class DocumentRegisterDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.documentregister.DocumentRegister documentRegister = null;
	private com.webmethods.caf.documentregister.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.documentregister.SelectedDocumentEntry selectedDocumentEntry = null;
	private com.webmethods.caf.documentregister.ValidationMessagesRendering validationMessagesRendering = null;
	private java.lang.Boolean showDocumentRegisterEntries;
	private java.lang.String stud_ref_no;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocregmenuinfo_wsd.Menu_WSC getDocRegMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.Get_WSC getDocumentRegister = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.setdocumentregister_wsd.Set_WSC setDocumentRegister = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.Ins_WSC insertDocumentRegister = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.Val_WSC validateDocumentEntry = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider documentTypeProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SELECTEDDOCUMENTENTRY_PROPERTY_BINDINGS = new String[][] { { "#{selectedDocumentEntry.applic_reg_id}", "#{document.applic_reg_id}" },
			{ "#{selectedDocumentEntry.session_code}", "#{document.session_code}" }, { "#{selectedDocumentEntry.doc_type_id}", "#{document.doc_type_id}" },
			{ "#{selectedDocumentEntry.document_type}", "#{document.document_type}" }, { "#{selectedDocumentEntry.received_date}", "#{document.received_date}" },
			{ "#{selectedDocumentEntry.returned_date}", "#{document.returned_date}" }, };
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.array}", "#{DocumentRegisterDefaultviewView.validateDocumentEntry.result.validationMessages}" }, };
	private static final String[][] VALIDATIONMESSAGESRENDERING_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DOCUMENTTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{documentTypeProvider.rowVariable}", "documentType" },
			{ "#{documentTypeProvider.valueBinding}", "#{documentType.value}" }, { "#{documentTypeProvider.labelBinding}", "#{documentType.label}" },
			{ "#{documentTypeProvider.array}", "#{DocumentRegisterDefaultviewView.getDocRegMenuInfo.result.documentType}" }, };
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider documentsProvider = null;
	private static final String[][] DOCUMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{DocumentsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.DocumentRegister" },
			{ "#{DocumentsProvider.rowVariable}", "document" }, { "#{DocumentsProvider.array}", "#{DocumentRegisterDefaultviewView.getDocumentRegister.result.documents}" }, };
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studentsSessionsProvider = null;
	private static final String[][] STUDENTSSESSIONSPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{StudentsSessionsProvider.rowVariable}", "studentsSession" },
			{ "#{StudentsSessionsProvider.valueBinding}", "#{studentsSession}" }, { "#{StudentsSessionsProvider.labelBinding}", "#{studentsSession}" },
			{ "#{StudentsSessionsProvider.array}", "#{DocumentRegisterDefaultviewView.getDocumentRegister.result.studentsSessions}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETDOCREGMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getDocRegMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getDocRegMenuInfo.autoRefresh}", "false" }, { "#{getDocRegMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDocRegMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDocRegMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DocumentRegister.WSD:getDocRegMenuInfo_WSD" }, };
	private static final String[][] GETDOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] { { "#{getDocumentRegister.authCredentials.requiresAuth}", "true" },
			{ "#{getDocumentRegister.autoRefresh}", "true" },
			{ "#{getDocumentRegister.parameters.getDocumentRegister.stud_ref_no_in}", "#{DocumentRegisterDefaultviewView.stud_ref_no}" },
			{ "#{getDocumentRegister.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDocumentRegister.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDocumentRegister.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DocumentRegister.WSD:getDocumentRegister_WSD" }, };
	private static final String[][] SETDOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] { { "#{setDocumentRegister.authCredentials.requiresAuth}", "true" },
			{ "#{setDocumentRegister.autoRefresh}", "false" },
			{ "#{setDocumentRegister.parameters.setDocumentRegister.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setDocumentRegister.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setDocumentRegister.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setDocumentRegister.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DocumentRegister.WSD:setDocumentRegister_WSD" }, };
	private static final String[][] INSERTDOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] { { "#{insertDocumentRegister.authCredentials.requiresAuth}", "true" },
			{ "#{insertDocumentRegister.autoRefresh}", "false" },
			{ "#{insertDocumentRegister.parameters.insertDocumentRegister.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertDocumentRegister.parameters.insertDocumentRegister.newDocument.stud_ref_no}", "#{DocumentRegisterDefaultviewView.stud_ref_no}" },
			{ "#{insertDocumentRegister.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertDocumentRegister.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertDocumentRegister.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DocumentRegister.WSD:insertDocumentRegister_WSD" }, };
	private static final String[][] VALIDATEDOCUMENTENTRY_PROPERTY_BINDINGS = new String[][] { { "#{validateDocumentEntry.authCredentials.requiresAuth}", "true" },
			{ "#{validateDocumentEntry.autoRefresh}", "false" }, { "#{validateDocumentEntry.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateDocumentEntry.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateDocumentEntry.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DocumentRegister.WSD:validateDocumentEntry_WSD" }, };
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider documentsProvider2 = null;
	private static final String[][] DOCUMENTSPROVIDER2_PROPERTY_BINDINGS = new String[][] {
			{ "#{DocumentsProvider2.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.DocumentRegister" },
			{ "#{DocumentsProvider2.rowVariable}", "document" }, { "#{DocumentsProvider2.rowIdBinding}", "#{document.applic_reg_id}" },
			{ "#{DocumentsProvider2.array}", "#{DocumentRegisterDefaultviewView.getDocumentRegister.result.documents}" }, };

	/***************************************************************************************************************************
	 * private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] { }; 
	 * private static final String[][] UPDATEDOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] { }; 
	 * private static final String[][] GETDD_DOCUMENTTYPE_PROPERTY_BINDINGS = new String[][] { {"#{getdd_documenttype.authCredentials.requiresAuth}",
	 * 	"true"}, {"#{getdd_documenttype.autoRefresh}", "false"}, }; 
	 * private static final String[][] INSERTDOCREGISTER_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * 	SELECTENTRYFOREDIT_PROPERTY_BINDINGS = new String[][] { };
	 * 
	 ****************************************************************************************************************************/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getGetDocRegMenuInfo().refresh();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.documentregister.DocumentRegister getDocumentRegister() {
		if (documentRegister == null) {
			documentRegister = (com.webmethods.caf.documentregister.DocumentRegister) resolveExpression("#{DocumentRegister}");
		}
		return documentRegister;
	}

	public com.webmethods.caf.documentregister.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.documentregister.ClientSideError) resolveExpression("#{clientSideError}");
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

	public java.lang.Boolean getShowDocumentRegisterEntries() {

		return showDocumentRegisterEntries;
	}

	public void setShowDocumentRegisterEntries(java.lang.Boolean showDocumentRegisterEntries) {
		this.showDocumentRegisterEntries = showDocumentRegisterEntries;
	}

	public com.webmethods.caf.documentregister.ValidationMessagesRendering getValidationMessagesRendering() {
		if (validationMessagesRendering == null) {
			validationMessagesRendering = (com.webmethods.caf.documentregister.ValidationMessagesRendering) resolveExpression("#{ValidationMessagesRendering}");
		}

		resolveDataBinding(VALIDATIONMESSAGESRENDERING_PROPERTY_BINDINGS, validationMessagesRendering, "validationMessagesRendering", false, false);
		return validationMessagesRendering;
	}

	public com.webmethods.caf.documentregister.SelectedDocumentEntry getSelectedDocumentEntry() {
		if (selectedDocumentEntry == null) {
			selectedDocumentEntry = (com.webmethods.caf.documentregister.SelectedDocumentEntry) resolveExpression("#{selectedDocumentEntry}");
		}

		resolveDataBinding(SELECTEDDOCUMENTENTRY_PROPERTY_BINDINGS, selectedDocumentEntry, "selectedDocumentEntry", false, false);
		return selectedDocumentEntry;
	}

	public java.lang.String getStud_ref_no() {

		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocregmenuinfo_wsd.Menu_WSC getGetDocRegMenuInfo() {
		if (getDocRegMenuInfo == null) {
			getDocRegMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocregmenuinfo_wsd.Menu_WSC) resolveExpression("#{GetDocRegMenuInfo}");
		}

		resolveDataBinding(GETDOCREGMENUINFO_PROPERTY_BINDINGS, getDocRegMenuInfo, "getDocRegMenuInfo", false, false);
		return getDocRegMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.Get_WSC getGetDocumentRegister() {
		if (getDocumentRegister == null) {
			getDocumentRegister = (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.Get_WSC) resolveExpression(
					"#{GetDocumentRegister}");
		}

		resolveDataBinding(GETDOCUMENTREGISTER_PROPERTY_BINDINGS, getDocumentRegister, "getDocumentRegister", false, false);
		return getDocumentRegister;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.setdocumentregister_wsd.Set_WSC getSetDocumentRegister() {
		if (setDocumentRegister == null) {
			setDocumentRegister = (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.setdocumentregister_wsd.Set_WSC) resolveExpression(
					"#{SetDocumentRegister}");
		}

		resolveDataBinding(SETDOCUMENTREGISTER_PROPERTY_BINDINGS, setDocumentRegister, "setDocumentRegister", false, false);
		return setDocumentRegister;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.Ins_WSC getInsertDocumentRegister() {
		if (insertDocumentRegister == null) {
			insertDocumentRegister = (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.Ins_WSC) resolveExpression(
					"#{InsertDocumentRegister}");
		}

		resolveDataBinding(INSERTDOCUMENTREGISTER_PROPERTY_BINDINGS, insertDocumentRegister, "insertDocumentRegister", false, false);
		return insertDocumentRegister;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.Val_WSC getValidateDocumentEntry() {
		if (validateDocumentEntry == null) {
			validateDocumentEntry = (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.Val_WSC) resolveExpression(
					"#{ValidateDocumentEntry}");
		}

		resolveDataBinding(VALIDATEDOCUMENTENTRY_PROPERTY_BINDINGS, validateDocumentEntry, "validateDocumentEntry", false, false);
		return validateDocumentEntry;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudentsSessionsProvider() {
		if (studentsSessionsProvider == null) {
			studentsSessionsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{StudentsSessionsProvider}");
		}

		resolveDataBinding(STUDENTSSESSIONSPROVIDER_PROPERTY_BINDINGS, studentsSessionsProvider, "studentsSessionsProvider", false, false);
		return studentsSessionsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDocumentTypeProvider() {
		if (documentTypeProvider == null) {
			documentTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DocumentTypeProvider}");
		}

		resolveDataBinding(DOCUMENTTYPEPROVIDER_PROPERTY_BINDINGS, documentTypeProvider, "documentTypeProvider", false, false);
		return documentTypeProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getDocumentsProvider() {
		if (documentsProvider == null) {
			documentsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{DocumentsProvider}");
		}

		resolveDataBinding(DOCUMENTSPROVIDER_PROPERTY_BINDINGS, documentsProvider, "documentsProvider", false, false);
		return documentsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getDocumentsProvider2() {
		if (documentsProvider2 == null) {
			documentsProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{DocumentsProvider2}");
		}

		resolveDataBinding(DOCUMENTSPROVIDER2_PROPERTY_BINDINGS, documentsProvider2, "documentsProvider2", false, false);
		return documentsProvider2;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	public String updateDocumentRegister() {
		this.updateValidateServiceFromUpdateDocument();
		this.getValidateDocumentEntry().refresh();
		if (!this.getValidateDocumentEntry().getResult().getError_boolean().equalsIgnoreCase("true")) {
			if (this.getValidateDocumentEntry().getResult().isIsValid()) {
				this.getValidationMessagesRendering().setShowUpdateValidationMessages(false);
				this.getValidationMessagesRendering().setToggleUpdateModal(true);
				this.getSetDocumentRegister().refresh();
				this.getGetDocumentRegister().refresh();
			} else {
				this.getValidationMessagesRendering().setShowUpdateValidationMessages(true);
				this.getValidationMessagesRendering().setToggleUpdateModal(false);
			}
		} else {
			this.getValidationMessagesRendering().setShowUpdateValidationMessages(false);
			this.getValidationMessagesRendering().setToggleUpdateModal(true);
		}
		return null;
	}

	public String selectEntryForEdit() {
		com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.setdocumentregister_wsd.AmendedDocumentEntry amendedEntry = this.getSetDocumentRegister()
				.getParameters().getSetDocumentRegister().getAmendedDocument();
		amendedEntry.setApplic_reg_id(this.getSelectedDocumentEntry().getApplic_reg_id());
		amendedEntry.setDoc_type_id(this.getSelectedDocumentEntry().getDoc_type_id());
		amendedEntry.setReceived_date(this.createDateFromString(this.getSelectedDocumentEntry().getReceived_date(), "dd/MM/yyyy"));
		amendedEntry.setReturned_date(this.createDateFromString(this.getSelectedDocumentEntry().getReturned_date(), "dd/MM/yyyy"));
		amendedEntry.setSession_code(this.getSelectedDocumentEntry().getSession_code());
		return null;
	}

	public String insertDocRegister() {
		this.updateValidateServiceFromInsertDocument();
		this.getValidateDocumentEntry().refresh();
		if (!this.getValidateDocumentEntry().getResult().getError_boolean().equalsIgnoreCase("true")) {
			if (this.getValidateDocumentEntry().getResult().isIsValid()) {
				this.getValidationMessagesRendering().setShowInsertValidationMessages(false);
				this.getValidationMessagesRendering().setToggleInsertModal(true);
				this.getInsertDocumentRegister().refresh();
				this.getGetDocumentRegister().refresh();
			} else {
				this.getValidationMessagesRendering().setShowInsertValidationMessages(true);
				this.getValidationMessagesRendering().setToggleInsertModal(false);
			}
		} else {
			this.getValidationMessagesRendering().setShowInsertValidationMessages(false);
			this.getValidationMessagesRendering().setToggleInsertModal(true);
		}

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
		if (this.isNotAsyncCall()) {
			this.updateVariables();
			this.getGetDocumentRegister().refresh();
		}
		this.evaluateShowDocumentEntries();
		Date todaysDate = new Date();
		this.getInsertDocumentRegister().getParameters().getInsertDocumentRegister().getNewDocument().setReturned_date(todaysDate);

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
		this.getValidationMessagesRendering().release();
	}

	/**
	 * 
	 */
	private void updateValidateServiceFromUpdateDocument() {
		com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.DocumentRegister validatorDocument = this.getValidateDocumentEntry()
				.getParameters().getValidateDocumentEntry().getDocumentEntry();
		com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.setdocumentregister_wsd.AmendedDocumentEntry amendedEntry = this.getSetDocumentRegister()
				.getParameters().getSetDocumentRegister().getAmendedDocument();
		validatorDocument.setApplic_reg_id(amendedEntry.getApplic_reg_id());
		validatorDocument.setDoc_type_id(amendedEntry.getDoc_type_id());
		validatorDocument.setDocument_type("");
		validatorDocument.setLast_updated_by("");
		validatorDocument.setLast_updated_on("");
		validatorDocument.setReceived_date(this.createStringFromDate(amendedEntry.getReceived_date(), "dd/MM/yyyy"));
		validatorDocument.setReturned_date(this.createStringFromDate(amendedEntry.getReturned_date(), "dd/MM/yyyy"));
		validatorDocument.setSession_code(amendedEntry.getSession_code());
	}

	/**
	 * 
	 */
	private void updateValidateServiceFromInsertDocument() {
		com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.DocumentRegister validatorDocument = this.getValidateDocumentEntry()
				.getParameters().getValidateDocumentEntry().getDocumentEntry();
		com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.NewDocumentEntry newEntry = this.getInsertDocumentRegister().getParameters()
				.getInsertDocumentRegister().getNewDocument();
		validatorDocument.setApplic_reg_id("");
		validatorDocument.setDoc_type_id(newEntry.getDoc_type_id());
		validatorDocument.setDocument_type("");
		validatorDocument.setLast_updated_by("");
		validatorDocument.setLast_updated_on("");
		validatorDocument.setReceived_date(this.createStringFromDate(newEntry.getReceived_date(), "dd/MM/yyyy"));
		validatorDocument.setReturned_date(this.createStringFromDate(newEntry.getReturned_date(), "dd/MM/yyyy"));
		validatorDocument.setSession_code(newEntry.getSession_code());
	}

	/**
	 * 
	 */
	private void evaluateShowDocumentEntries() {
		if (this.getGetDocumentRegister().getResult().getDocuments() != null) {
			if ((this.getGetDocumentRegister() != null && this.getGetDocumentRegister().getResult() != null && this.getGetDocumentRegister().getResult().getDocuments() != null
					&& this.getGetDocumentRegister().getResult().getDocuments().length > 0)
					&& (this.getGetDocumentRegister().getResult().getDocuments()[0] != null
							&& this.getGetDocumentRegister().getResult().getDocuments()[0].getDoc_type_id() != null)) {
				this.setShowDocumentRegisterEntries(true);
			} else {
				this.setShowDocumentRegisterEntries(false);
			}
		} else {
			this.setShowDocumentRegisterEntries(false);
		}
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

	private String createStringFromDate(Date date, String datePattern) {
		String stringDate = "";
		if (!("".equalsIgnoreCase(datePattern) || datePattern == null) && date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
			stringDate = formatter.format(date);
		}

		return stringDate;
	}

	private Date createDateFromString(String stringDate, String datePattern) {
		Date date = null;
		if (!("".equalsIgnoreCase(stringDate) || stringDate == null)) {
			try {
				SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
				date = formatter.parse(stringDate);
			} catch (ParseException e) {
				log(e);
			}
		}
		return date;
	}

	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	private void updateVariables() {
		try {
			this.setStud_ref_no(this.getDocumentRegister().getStud_ref_no());
		} catch (Exception e) {
			log(e);
		}
	}

	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

}