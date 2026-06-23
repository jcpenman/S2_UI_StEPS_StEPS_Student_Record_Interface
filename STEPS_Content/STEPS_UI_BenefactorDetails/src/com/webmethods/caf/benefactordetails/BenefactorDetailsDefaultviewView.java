/**
 * 
 */
package com.webmethods.caf.benefactordetails;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 * 
 */

public class BenefactorDetailsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.benefactordetails.BenefactorDetails benefactorDetails = null;
	private java.lang.String studRefNo;
	private java.lang.String studSessionId;
	private java.lang.Integer selectedSessionCode;
	private java.lang.String benefactor_id;
	private java.lang.String benDependentId;
	private com.webmethods.caf.benefactordetails.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.benefactordetails.AddressRequest addressRequest = null;
	private com.webmethods.caf.benefactordetails.Benefactor benefactor1 = null;
	private com.webmethods.caf.benefactordetails.Benefactor benefactor2 = null;
	private com.webmethods.caf.benefactordetails.SearchRequest searchRequest = null;
	private com.webmethods.caf.benefactordetails.NewRequest newRequest = null;
	private com.webmethods.caf.benefactordetails.UpdateRequest updateRequest = null;
	private com.webmethods.caf.benefactordetails.DeleteRequest deleteRequest = null;
	private java.lang.Boolean renderBenefactorDependants;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudsessionpkeys_wsd.GetStudSessionPKeys_WSC getStudSessionPKeys = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC firstLineAddressWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC addressLookupWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC getLatestStudAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.DupBen_WSC checkDuplicateBenefactor = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactordetailsinfo_wsd.BenDetsInf_WSC getBenefactorDetailsInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactormenuinfo_wsd.BenMenuInf_WSC getBenefactorMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.InsertBenefactor_WSC insertBenefactor = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactordependants_wsd.IBenDp_WSC insertBenefactorDependants = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.removebenefactor_wsd.RemoveBenefactor_WSC removeBenefactor = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.removebenefactordependants_wsd.RBenDp_WSC removeBenefactorDependants = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.SearchBen_WSC searchBen = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.SetBenDetails_WSC setBenDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.SetBenefactor_WSC setBenefactor = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.ValidateBenefactor_WSC validateBenefactor = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.ValidateBenefactorRelationships_WSC validateBenefactorRelationships = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC checkProvisionalIncome = null;

	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider benefactorDependantsProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider possibleMatchesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dependantsRelationshipChildProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider benefactorRelationshipProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationErrorsProvider = null;
	private com.webmethods.caf.benefactordetails.SynchroniseBenefactors synchroniseBenefactors = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider possibleDuplicatesProvider = null;
	private com.webmethods.caf.benefactordetails.AddDependantRequest addDependantRequest = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residentialPremisesProvider = null;
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] BENEFACTOR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SYNCHRONISEBENEFACTORS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] UPDATEREQUEST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SEARCHREQUEST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] NEWREQUEST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DELETEREQUEST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ADDDEPENDANTREQUEST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ADDRESSREQUEST_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] VALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{validationErrorsProvider.rowType}", "java.lang.String" },
			{ "#{validationErrorsProvider.rowVariable}", "validationError" },
			{ "#{validationErrorsProvider.array}", "#{BenefactorDetailsDefaultviewView.validateBenefactor.result.validationErrors}" },
			{ "#{validationErrorsProvider.rowIdBinding}", "#{validationError}" }, };
	private static final String[][] POSSIBLEDUPLICATESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{PossibleDuplicatesProvider.rowType}", "java.lang.String" },
			{ "#{PossibleDuplicatesProvider.rowVariable}", "possible_duplicate" },
			{ "#{PossibleDuplicatesProvider.array}", "#{BenefactorDetailsDefaultviewView.checkDuplicateBenefactor.result.possible_duplicates}" }, };
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ResidentialPremisesProvider.rowVariable}", "residentialPremise" },
			{ "#{ResidentialPremisesProvider.valueBinding}", "#{residentialPremise}" }, { "#{ResidentialPremisesProvider.labelBinding}", "#{residentialPremise}" },
			{ "#{ResidentialPremisesProvider.array}", "#{BenefactorDetailsDefaultviewView.firstLineAddressWrapper.result.residentialPremises}" }, };
	private static final String[][] DEPENDANTSRELATIONSHIPCHILDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dependantsRelationshipChildProvider.rowVariable}", "result" },
			{ "#{dependantsRelationshipChildProvider.valueBinding}", "#{result.value}" }, { "#{dependantsRelationshipChildProvider.labelBinding}", "#{result.label}" },
			{ "#{dependantsRelationshipChildProvider.array}", "#{BenefactorDetailsDefaultviewView.getBenefactorMenuInfo.result.deprelchildDD}" }, };
	private static final String[][] BENEFACTORRELATIONSHIPPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{benefactorRelationshipProvider.rowVariable}", "result" },
			{ "#{benefactorRelationshipProvider.valueBinding}", "#{result.value}" }, { "#{benefactorRelationshipProvider.labelBinding}", "#{result.label}" },
			{ "#{benefactorRelationshipProvider.array}", "#{BenefactorDetailsDefaultviewView.getBenefactorMenuInfo.result.benrelDD}" }, };
	private static final String[][] POSSIBLEMATCHESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{possibleMatchesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.PossibleMatches" },
			{ "#{possibleMatchesProvider.rowVariable}", "possibleMatche" }, { "#{possibleMatchesProvider.rowIdBinding}", "#{possibleMatche.ben_id}" },
			{ "#{possibleMatchesProvider.array}", "#{BenefactorDetailsDefaultviewView.searchBen.result.possibleMatches}" }, };
	private static final String[][] BENEFACTORDEPENDANTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{benefactorDependantsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactordetailsinfo_wsd.BenefactorDependant" },
			{ "#{benefactorDependantsProvider.rowVariable}", "benefactorDependant" }, { "#{benefactorDependantsProvider.rowIdBinding}", "#{benefactorDependant.bed_id}" },
			{ "#{benefactorDependantsProvider.array}", "#{BenefactorDetailsDefaultviewView.getBenefactorDetailsInfo.result.benefactorDependants}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDSESSIONPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudSessionPKeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudSessionPKeys.autoRefresh}", "true" },
			{ "#{getStudSessionPKeys.parameters.getStudSessionPKeys.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" },
			{ "#{getStudSessionPKeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudSessionPKeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudSessionPKeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudSessionPKeys_WSD" }, };
	private static final String[][] FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{firstLineAddressWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{firstLineAddressWrapper.autoRefresh}", "false" }, { "#{firstLineAddressWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{firstLineAddressWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{firstLineAddressWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:firstLineAddressWrapper_WSD" }, };
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{addressLookupWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{addressLookupWrapper.autoRefresh}", "false" }, { "#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:addressLookupWrapper_WSD" }, };
	private static final String[][] GETLATESTSTUDADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{getLatestStudAddress.authCredentials.requiresAuth}", "true" },
			{ "#{getLatestStudAddress.autoRefresh}", "false" },
			{ "#{getLatestStudAddress.parameters.getLatestStudAddress.stud_ref_no_in}", "#{BenefactorDetailsDefaultviewView.studRefNo}" },
			{ "#{getLatestStudAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getLatestStudAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getLatestStudAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getLatestStudAddress_WSD" }, };
	private static final String[][] CHECKDUPLICATEBENEFACTOR_PROPERTY_BINDINGS = new String[][] { { "#{checkDuplicateBenefactor.authCredentials.requiresAuth}", "true" },
			{ "#{checkDuplicateBenefactor.autoRefresh}", "false" }, { "#{checkDuplicateBenefactor.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{checkDuplicateBenefactor.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{checkDuplicateBenefactor.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:checkDuplicateBenefactor_WSD" }, };
	private static final String[][] CHECKPROVISIONALINCOME_PROPERTY_BINDINGS = new String[][] { { "#{checkProvisionalIncome.authCredentials.requiresAuth}", "true" },
			{ "#{checkProvisionalIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{checkProvisionalIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{checkProvisionalIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:checkProvisionalIncome_WSD" }, };
	private static final String[][] GETBENEFACTORDETAILSINFO_PROPERTY_BINDINGS = new String[][] { { "#{getBenefactorDetailsInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getBenefactorDetailsInfo.autoRefresh}", "false" },
			{ "#{getBenefactorDetailsInfo.parameters.getBenefactorDetailsInfo.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" },
			{ "#{getBenefactorDetailsInfo.result.benefactorOne.nino}", "#{BenefactorDetailsDefaultviewView.getBenefactorDetailsInfo.result.benefactorOne.nino}" },
			{ "#{getBenefactorDetailsInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getBenefactorDetailsInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getBenefactorDetailsInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:getBenefactorDetailsInfo_WSD" }, };
	private static final String[][] INSERTBENEFACTOR_PROPERTY_BINDINGS = new String[][] { { "#{insertBenefactor.authCredentials.requiresAuth}", "true" },
			{ "#{insertBenefactor.autoRefresh}", "false" }, { "#{insertBenefactor.parameters.insertBenefactor.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertBenefactor.parameters.insertBenefactor.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" },
			{ "#{insertBenefactor.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertBenefactor.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertBenefactor.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:insertBenefactor_WSD" }, };
	private static final String[][] INSERTBENEFACTORDEPENDANTS_PROPERTY_BINDINGS = new String[][] { { "#{insertBenefactorDependants.authCredentials.requiresAuth}", "true" },
			{ "#{insertBenefactorDependants.autoRefresh}", "false" },
			{ "#{insertBenefactorDependants.parameters.insertBenefactorDependants.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertBenefactorDependants.parameters.insertBenefactorDependants.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" },
			{ "#{insertBenefactorDependants.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertBenefactorDependants.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, { "#{insertBenefactorDependants.endpointAddress}",
					"#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:insertBenefactorDependants_WSD" }, };
	private static final String[][] REMOVEBENEFACTOR_PROPERTY_BINDINGS = new String[][] { { "#{removeBenefactor.authCredentials.requiresAuth}", "true" },
			{ "#{removeBenefactor.parameters.removeBenefactor.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{removeBenefactor.parameters.removeBenefactor.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" },
			{ "#{removeBenefactor.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{removeBenefactor.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{removeBenefactor.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:removeBenefactor_WSD" }, };
	private static final String[][] REMOVEBENEFACTORDEPENDANTS_PROPERTY_BINDINGS = new String[][] { { "#{removeBenefactorDependants.authCredentials.requiresAuth}", "true" },
			{ "#{removeBenefactorDependants.autoRefresh}", "false" },
			{ "#{removeBenefactorDependants.parameters.removeBenefactorDependants.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{removeBenefactorDependants.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{removeBenefactorDependants.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, { "#{removeBenefactorDependants.endpointAddress}",
					"#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:removeBenefactorDependants_WSD" }, };
	private static final String[][] SEARCHBEN_PROPERTY_BINDINGS = new String[][] { { "#{searchBen.authCredentials.requiresAuth}", "true" },
			{ "#{searchBen.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{searchBen.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{searchBen.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:searchBen_WSD" }, };
	private static final String[][] SETBENDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setBenDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setBenDetails.autoRefresh}", "false" }, { "#{setBenDetails.parameters.setBenDetails.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" },
			{ "#{setBenDetails.parameters.setBenDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setBenDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setBenDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setBenDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:setBenDetails_WSD" }, };
	private static final String[][] SETBENEFACTOR_PROPERTY_BINDINGS = new String[][] { { "#{setBenefactor.authCredentials.requiresAuth}", "true" },
			{ "#{setBenefactor.autoRefresh}", "false" }, { "#{setBenefactor.parameters.setBenefactor.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setBenefactor.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setBenefactor.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setBenefactor.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:setBenefactor_WSD" }, };
	private static final String[][] VALIDATEBENEFACTOR_PROPERTY_BINDINGS = new String[][] { { "#{validateBenefactor.authCredentials.requiresAuth}", "true" },
			{ "#{validateBenefactor.autoRefresh}", "false" }, { "#{validateBenefactor.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateBenefactor.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateBenefactor.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:validateBenefactor_WSD" }, };
	private static final String[][] GETBENEFACTORMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getBenefactorMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getBenefactorMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getBenefactorMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getBenefactorMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:getBenefactorMenuInfo_WSD" }, };
	private static final String[][] VALIDATEBENEFACTORRELATIONSHIPS_PROPERTY_BINDINGS = new String[][] {
			{ "#{validateBenefactorRelationships.authCredentials.requiresAuth}", "true" }, { "#{validateBenefactorRelationships.autoRefresh}", "false" },
			{ "#{validateBenefactorRelationships.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Benefactor.WSD:valBenRel_WSD" },
			{ "#{validateBenefactorRelationships.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateBenefactorRelationships.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.income.wsd.getincome_wsd.GetIncome_WSC getIncome = null;
	private static final String[][] GETINCOME_PROPERTY_BINDINGS = new String[][] { { "#{getIncome.authCredentials.authenticationMethod}", "1" },
			{ "#{getIncome.authCredentials.requiresAuth}", "true" }, { "#{getIncome.autoRefresh}", "false" },
			{ "#{getIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getIncome_WSD" },
			{ "#{getIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getIncome.parameters.getIncome.stud_session_id_in}", "#{BenefactorDetailsDefaultviewView.studSessionId}" }, };
			
	/*****************************************************************************************************************************
 	private static final String[][] SEARCHBENEFACTOR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] COPYADDRESS_PROPERTY_BINDINGS = new String[][] {};


	*****************************************************************************************************************************/

	/**
	 * Initialize page
	 */
	public String initialize() {

		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.initialisemanagedBeans();
			this.refreshDropDownServices();
			this.setBenefactor_id("0"); // Initialize benefactor id

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.benefactordetails.BenefactorDetails getBenefactorDetails() {
		if (benefactorDetails == null) {
			benefactorDetails = (com.webmethods.caf.benefactordetails.BenefactorDetails) resolveExpression("#{BenefactorDetails}");
		}
		return benefactorDetails;
	}

	public com.webmethods.caf.benefactordetails.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.benefactordetails.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.benefactordetails.SynchroniseBenefactors getSynchroniseBenefactors() {
		if (synchroniseBenefactors == null) {
			synchroniseBenefactors = (com.webmethods.caf.benefactordetails.SynchroniseBenefactors) resolveExpression("#{SynchroniseBenefactors}");
		}

		resolveDataBinding(SYNCHRONISEBENEFACTORS_PROPERTY_BINDINGS, synchroniseBenefactors, "synchroniseBenefactors", false, false);
		return synchroniseBenefactors;
	}

	public com.webmethods.caf.benefactordetails.Benefactor getBenefactorOne() {
		if (benefactor1 == null) {
			benefactor1 = (com.webmethods.caf.benefactordetails.Benefactor) resolveExpression("#{BenefactorOne}");
		}

		resolveDataBinding(BENEFACTOR_PROPERTY_BINDINGS, benefactor1, "benefactor", false, false);
		return benefactor1;
	}

	public com.webmethods.caf.benefactordetails.Benefactor getBenefactorTwo() {
		if (benefactor2 == null) {
			benefactor2 = (com.webmethods.caf.benefactordetails.Benefactor) resolveExpression("#{BenefactorTwo}");
		}

		resolveDataBinding(BENEFACTOR_PROPERTY_BINDINGS, benefactor2, "benefactor", false, false);
		return benefactor2;
	}

	public com.webmethods.caf.benefactordetails.SearchRequest getSearchRequest() {
		if (searchRequest == null) {
			searchRequest = (com.webmethods.caf.benefactordetails.SearchRequest) resolveExpression("#{SearchRequest}");
		}

		resolveDataBinding(SEARCHREQUEST_PROPERTY_BINDINGS, searchRequest, "searchRequest", false, false);
		return searchRequest;
	}

	public com.webmethods.caf.benefactordetails.UpdateRequest getUpdateRequest() {
		if (updateRequest == null) {
			updateRequest = (com.webmethods.caf.benefactordetails.UpdateRequest) resolveExpression("#{UpdateRequest}");
		}

		resolveDataBinding(UPDATEREQUEST_PROPERTY_BINDINGS, updateRequest, "updateRequest", false, false);
		return updateRequest;
	}

	public com.webmethods.caf.benefactordetails.NewRequest getNewRequest() {
		if (newRequest == null) {
			newRequest = (com.webmethods.caf.benefactordetails.NewRequest) resolveExpression("#{NewRequest}");
		}

		resolveDataBinding(NEWREQUEST_PROPERTY_BINDINGS, newRequest, "newRequest", false, false);
		return newRequest;
	}

	public com.webmethods.caf.benefactordetails.DeleteRequest getDeleteRequest() {
		if (deleteRequest == null) {
			deleteRequest = (com.webmethods.caf.benefactordetails.DeleteRequest) resolveExpression("#{DeleteRequest}");
		}

		resolveDataBinding(DELETEREQUEST_PROPERTY_BINDINGS, deleteRequest, "deleteRequest", false, false);
		return deleteRequest;
	}

	public com.webmethods.caf.benefactordetails.AddDependantRequest getAddDependantRequest() {
		if (addDependantRequest == null) {
			addDependantRequest = (com.webmethods.caf.benefactordetails.AddDependantRequest) resolveExpression("#{AddDependantRequest}");
		}

		resolveDataBinding(ADDDEPENDANTREQUEST_PROPERTY_BINDINGS, addDependantRequest, "addDependantRequest", false, false);
		return addDependantRequest;
	}

	public com.webmethods.caf.benefactordetails.AddressRequest getAddressRequest() {
		if (addressRequest == null) {
			addressRequest = (com.webmethods.caf.benefactordetails.AddressRequest) resolveExpression("#{AddressRequest}");
		}

		resolveDataBinding(ADDRESSREQUEST_PROPERTY_BINDINGS, addressRequest, "addressRequest", false, false);
		return addressRequest;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.Boolean getRenderBenefactorDependants() {

		return renderBenefactorDependants;
	}

	public void setRenderBenefactorDependants(java.lang.Boolean renderBenefactorDependants) {
		this.renderBenefactorDependants = renderBenefactorDependants;
	}

	public java.lang.String getStudRefNo() {

		return studRefNo;
	}

	public void setStudRefNo(java.lang.String studRefNo) {
		this.studRefNo = studRefNo;
	}

	public java.lang.String getStudSessionId() {

		return studSessionId;
	}

	public void setStudSessionId(java.lang.String studSessionId) {
		this.studSessionId = studSessionId;
	}

	public java.lang.String getBenefactor_id() {

		return benefactor_id;
	}

	public void setBenefactor_id(java.lang.String benefactor_id) {
		this.benefactor_id = benefactor_id;
	}

	public java.lang.String getBenDependentId() {
		return benDependentId;
	}

	public void setBenDependentId(java.lang.String benDependentId) {
		this.benDependentId = benDependentId;
	}

	/**
	 * Getter method for the control with id='benefactorDetailsForm:benIdBenOne'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputHidden getBenIdBenOne() {
		return (com.webmethods.caf.faces.component.standard.HtmlInputHidden) findComponentInRoot("benefactorDetailsForm:benIdBenOne");
	}

	/**
	 * Getter method for the control with id='benefactorDetailsForm:benIdBenTwo'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputHidden getBenIdBenTwo() {
		return (com.webmethods.caf.faces.component.standard.HtmlInputHidden) findComponentInRoot("benefactorDetailsForm:benIdBenTwo");
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudsessionpkeys_wsd.GetStudSessionPKeys_WSC getGetStudSessionPKeys() {
		if (getStudSessionPKeys == null) {
			getStudSessionPKeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudsessionpkeys_wsd.GetStudSessionPKeys_WSC) resolveExpression(
					"#{GetStudSessionPKeys}");
		}

		resolveDataBinding(GETSTUDSESSIONPKEYS_PROPERTY_BINDINGS, getStudSessionPKeys, "getStudSessionPKeys", false, false);
		return getStudSessionPKeys;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC getFirstLineAddressWrapper() {
		if (firstLineAddressWrapper == null) {
			firstLineAddressWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC) resolveExpression(
					"#{FirstLineAddressWrapper}");
		}

		resolveDataBinding(FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS, firstLineAddressWrapper, "firstLineAddressWrapper", false, false);
		return firstLineAddressWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC getAddressLookupWrapper() {
		if (addressLookupWrapper == null) {
			addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC) resolveExpression(
					"#{AddressLookupWrapper}");
		}

		resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC getGetLatestStudAddress() {
		if (getLatestStudAddress == null) {
			getLatestStudAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC) resolveExpression(
					"#{GetLatestStudAddress}");
		}

		resolveDataBinding(GETLATESTSTUDADDRESS_PROPERTY_BINDINGS, getLatestStudAddress, "getLatestStudAddress", false, false);
		return getLatestStudAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.DupBen_WSC getCheckDuplicateBenefactor() {
		if (checkDuplicateBenefactor == null) {
			checkDuplicateBenefactor = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.DupBen_WSC) resolveExpression(
					"#{CheckDuplicateBenefactor}");
		}

		resolveDataBinding(CHECKDUPLICATEBENEFACTOR_PROPERTY_BINDINGS, checkDuplicateBenefactor, "checkDuplicateBenefactor", false, false);
		return checkDuplicateBenefactor;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC getCheckProvisionalIncome() {
		if (checkProvisionalIncome == null) {
			checkProvisionalIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC) resolveExpression(
					"#{CheckProvisionalIncome}");
		}

		resolveDataBinding(CHECKPROVISIONALINCOME_PROPERTY_BINDINGS, checkProvisionalIncome, "checkProvisionalIncome", false, false);
		return checkProvisionalIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactordetailsinfo_wsd.BenDetsInf_WSC getGetBenefactorDetailsInfo() {
		if (getBenefactorDetailsInfo == null) {
			getBenefactorDetailsInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactordetailsinfo_wsd.BenDetsInf_WSC) resolveExpression(
					"#{GetBenefactorDetailsInfo}");
		}

		resolveDataBinding(GETBENEFACTORDETAILSINFO_PROPERTY_BINDINGS, getBenefactorDetailsInfo, "getBenefactorDetailsInfo", false, false);
		return getBenefactorDetailsInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactormenuinfo_wsd.BenMenuInf_WSC getGetBenefactorMenuInfo() {
		if (getBenefactorMenuInfo == null) {
			getBenefactorMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactormenuinfo_wsd.BenMenuInf_WSC) resolveExpression(
					"#{GetBenefactorMenuInfo}");
		}

		resolveDataBinding(GETBENEFACTORMENUINFO_PROPERTY_BINDINGS, getBenefactorMenuInfo, "getBenefactorMenuInfo", false, false);
		return getBenefactorMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.InsertBenefactor_WSC getInsertBenefactor() {
		if (insertBenefactor == null) {
			insertBenefactor = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.InsertBenefactor_WSC) resolveExpression("#{InsertBenefactor}");
		}

		resolveDataBinding(INSERTBENEFACTOR_PROPERTY_BINDINGS, insertBenefactor, "insertBenefactor", false, false);
		return insertBenefactor;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactordependants_wsd.IBenDp_WSC getInsertBenefactorDependants() {
		if (insertBenefactorDependants == null) {
			insertBenefactorDependants = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactordependants_wsd.IBenDp_WSC) resolveExpression(
					"#{InsertBenefactorDependants}");
		}

		resolveDataBinding(INSERTBENEFACTORDEPENDANTS_PROPERTY_BINDINGS, insertBenefactorDependants, "insertBenefactorDependants", false, false);
		return insertBenefactorDependants;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.removebenefactor_wsd.RemoveBenefactor_WSC getRemoveBenefactor() {
		if (removeBenefactor == null) {
			removeBenefactor = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.removebenefactor_wsd.RemoveBenefactor_WSC) resolveExpression("#{RemoveBenefactor}");
		}

		resolveDataBinding(REMOVEBENEFACTOR_PROPERTY_BINDINGS, removeBenefactor, "removeBenefactor", false, false);
		return removeBenefactor;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.removebenefactordependants_wsd.RBenDp_WSC getRemoveBenefactorDependants() {
		if (removeBenefactorDependants == null) {
			removeBenefactorDependants = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.removebenefactordependants_wsd.RBenDp_WSC) resolveExpression(
					"#{RemoveBenefactorDependants}");
		}

		resolveDataBinding(REMOVEBENEFACTORDEPENDANTS_PROPERTY_BINDINGS, removeBenefactorDependants, "removeBenefactorDependants", false, false);
		return removeBenefactorDependants;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.SearchBen_WSC getSearchBen() {
		if (searchBen == null) {
			searchBen = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.SearchBen_WSC) resolveExpression("#{SearchBen}");
		}

		resolveDataBinding(SEARCHBEN_PROPERTY_BINDINGS, searchBen, "searchBen", false, false);
		return searchBen;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.SetBenDetails_WSC getSetBenDetails() {
		if (setBenDetails == null) {
			setBenDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.SetBenDetails_WSC) resolveExpression("#{SetBenDetails}");
		}

		resolveDataBinding(SETBENDETAILS_PROPERTY_BINDINGS, setBenDetails, "setBenDetails", false, false);
		return setBenDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.SetBenefactor_WSC getSetBenefactor() {
		if (setBenefactor == null) {
			setBenefactor = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.SetBenefactor_WSC) resolveExpression("#{SetBenefactor}");
		}

		resolveDataBinding(SETBENEFACTOR_PROPERTY_BINDINGS, setBenefactor, "setBenefactor", false, false);
		return setBenefactor;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.ValidateBenefactor_WSC getValidateBenefactor() {
		if (validateBenefactor == null) {
			validateBenefactor = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.ValidateBenefactor_WSC) resolveExpression(
					"#{ValidateBenefactor}");
		}

		resolveDataBinding(VALIDATEBENEFACTOR_PROPERTY_BINDINGS, validateBenefactor, "validateBenefactor", false, false);
		return validateBenefactor;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.ValidateBenefactorRelationships_WSC getValidateBenefactorRelationships() {
		if (validateBenefactorRelationships == null) {
			validateBenefactorRelationships = (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.ValidateBenefactorRelationships_WSC) resolveExpression(
					"#{ValidateBenefactorRelationships}");
		}

		resolveDataBinding(VALIDATEBENEFACTORRELATIONSHIPS_PROPERTY_BINDINGS, validateBenefactorRelationships, "validateBenefactorRelationships", false, false);
		return validateBenefactorRelationships;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getBenefactorDependantsProvider() {
		if (benefactorDependantsProvider == null) {
			benefactorDependantsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{BenefactorDependantsProvider}");
		}

		resolveDataBinding(BENEFACTORDEPENDANTSPROVIDER_PROPERTY_BINDINGS, benefactorDependantsProvider, "benefactorDependantsProvider", false, false);
		return benefactorDependantsProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPossibleMatchesProvider() {
		if (possibleMatchesProvider == null) {
			possibleMatchesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{PossibleMatchesProvider}");
		}

		resolveDataBinding(POSSIBLEMATCHESPROVIDER_PROPERTY_BINDINGS, possibleMatchesProvider, "possibleMatchesProvider", false, false);
		return possibleMatchesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDependantsRelationshipChildProvider() {
		if (dependantsRelationshipChildProvider == null) {
			dependantsRelationshipChildProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression(
					"#{DependantsRelationshipChildProvider}");
		}

		resolveDataBinding(DEPENDANTSRELATIONSHIPCHILDPROVIDER_PROPERTY_BINDINGS, dependantsRelationshipChildProvider, "dependantsRelationshipChildProvider", false, false);
		return dependantsRelationshipChildProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBenefactorRelationshipProvider() {
		if (benefactorRelationshipProvider == null) {
			benefactorRelationshipProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{BenefactorRelationshipProvider}");
		}

		resolveDataBinding(BENEFACTORRELATIONSHIPPROVIDER_PROPERTY_BINDINGS, benefactorRelationshipProvider, "benefactorRelationshipProvider", false, false);
		return benefactorRelationshipProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationErrorsProvider() {
		if (validationErrorsProvider == null) {
			validationErrorsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationErrorsProvider}");
		}

		resolveDataBinding(VALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS, validationErrorsProvider, "validationErrorsProvider", false, false);
		return validationErrorsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getPossibleDuplicatesProvider() {
		if (possibleDuplicatesProvider == null) {
			possibleDuplicatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{PossibleDuplicatesProvider}");
		}

		resolveDataBinding(POSSIBLEDUPLICATESPROVIDER_PROPERTY_BINDINGS, possibleDuplicatesProvider, "possibleDuplicatesProvider", false, false);
		return possibleDuplicatesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidentialPremisesProvider() {
		if (residentialPremisesProvider == null) {
			residentialPremisesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ResidentialPremisesProvider}");
		}

		resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}
	
	public com.webmethods.caf.wsclient.steps_ui_student.income.wsd.getincome_wsd.GetIncome_WSC getGetIncome() {
		if (getIncome == null) {
			getIncome = (com.webmethods.caf.wsclient.steps_ui_student.income.wsd.getincome_wsd.GetIncome_WSC) resolveExpression("#{GetIncome}");
		}

		resolveDataBinding(GETINCOME_PROPERTY_BINDINGS, getIncome, "getIncome", false, false);
		return getIncome;
	}


	/**
	 * Action method This method creates a client side error with data in the
	 * ClientSideError managed bean
	 * 
	 * @return null
	 */
	public String createClientSideMessage() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	/**
	 * Action method This method starts a search request for a benefactor
	 * 
	 * @return null
	 */
	public String startSearchRequest() {
		this.getSearchRequest().setBenefactorNumber(this.getBenefactorNumber());
		this.resetSearchParameters();
		return null;
	}

	/**
	 * Action method This method adds a benefactor selected from search results
	 * to a student
	 * 
	 * @return null
	 */
	public String addSearchedBenefactor() {

		String searchedBenefactorBenId = PortalServlet.getCurrentRequest().getParameter("searchedBenefactorBenId");
		this.updateSetBenDetailsParameters(searchedBenefactorBenId);
		this.getSearchRequest().release();

		this.getGetBenefactorDetailsInfo().refresh();
		this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId()); // DEFECT 166
		this.getCheckProvisionalIncome().refresh();

		return null;
	}

	/**
	 * Action method This method starts the process for updating a benefactors
	 * details
	 * 
	 * @return null
	 */
	public String updateBenefactor() {

		this.resetValidationServices();
		String benefactorNumber = this.getBenefactorNumber();
		String ben_id = this.getBenId(benefactorNumber);
		Benefactor benefactor = this.getRelevantBenefactor(benefactorNumber);
		this.setBenefactor_id(ben_id); // Capture benefactor id
		this.getSetBenefactor().getParameters().getSetBenefactor().setBen_id_in(ben_id);
		this.checkAndUpdateBenefactorRelationships(benefactorNumber);
		this.checkAndUpdateBenefactor(benefactorNumber, benefactor);
		this.getGetBenefactorDetailsInfo().refresh();

		return null;
	}

	/**
	 * Action method This method starts the process for adding a new benefactor
	 * 
	 * @return null
	 */
	public String startNewBenefactorRequest() {

		this.resetValidationServices();
		this.getSearchRequest().release();
		this.getNewRequest().setBenefactorNumber(this.getBenefactorNumber());
		this.getNewRequest().setToggleModal(false);
		this.getInsertBenefactor().getParameters().getInsertBenefactor().setRelationship_in("");
		this.resetInsertBenefactorParameters();

		return null;
	}

	/**
	 * Action method This method adds a new benefactor to a student
	 * 
	 * @return null
	 */
	public String newBenefactor() {

		this.updateValidateBenefactorParametersForInsert();
		this.validateNewBenefactor();
		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.Benefactor insertBenefactor = this.getInsertBenefactor().getParameters()
				.getInsertBenefactor().getNewBenefactor();
		if (this.getValidateBenefactor().getResult().getIsValidBenefactor()) {
			this.getCheckDuplicateBenefactor().getParameters().getCheckDuplicateBenefactor().setForename_in(insertBenefactor.getForenames());
			this.getCheckDuplicateBenefactor().getParameters().getCheckDuplicateBenefactor().setSurname_in(insertBenefactor.getSurname());
			this.getCheckDuplicateBenefactor().refresh();
			if (Integer.parseInt(this.getCheckDuplicateBenefactor().getResult().getRow_count()) > 0) {
				this.getNewRequest().setShowDuplicateWarning(true);
			} else {
				this.applyNewBenefactor();
				this.getGetBenefactorDetailsInfo().refresh();
				this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId()); // DEFECT 166
				this.getCheckProvisionalIncome().refresh();
			}
		}
		return null;
	}

	/**
	 * Action method This method accepts the warning generated from a duplicate
	 * benefactor
	 * 
	 * @return null
	 */
	public String acceptDuplicateWarning() {

		this.applyNewBenefactor();
		this.getGetBenefactorDetailsInfo().refresh();
		this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId()); // DEFECT 166
		this.getCheckProvisionalIncome().refresh();
		return null;
	}

	/**
	 * Action method This method cancels adding a benefactor to a student after
	 * the duplciate notification
	 * 
	 * @return null
	 */
	public String cancelDuplicateWarning() {
		this.resetCheckDuplicate();

		return null;
	}

	/**
	 * Action method This method starts the process for deleting a benefactor
	 * from a student
	 * 
	 * @return null
	 */
	public String startRequestDeleteBenefactor() {

		this.getRemoveBenefactor().getParameters().getRemoveBenefactor().setBenefactor_number("");
		this.getDeleteRequest().setBenefactorNumber(this.getBenefactorNumber());

		return null;
	}

	/**
	 * Action method This method deletes a benefactor from a student
	 * 
	 * @return null
	 */
	public String deleteBenefactor() {

		this.getRemoveBenefactor().getParameters().getRemoveBenefactor().setBenefactor_number(this.getDeleteRequest().getBenefactorNumber());
		this.getRemoveBenefactor().refresh();
		this.getGetBenefactorDetailsInfo().refresh();
		this.getDeleteRequest().setBenefactorNumber("");
		this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId()); // DEFECT 166
		this.getCheckProvisionalIncome().refresh();

		return null;
	}

	/**
	 * Action method This method starts the process of adding a new benefactor
	 * dependant
	 * 
	 * @return null
	 */
	public String newBenefactorDependant() {

		String dob = this.getInsertBenefactorDependants().getParameters().getInsertBenefactorDependants().getDob_in();
		String rel = this.getInsertBenefactorDependants().getParameters().getInsertBenefactorDependants().getRel_type_in();
		String validationMessage = "";
		this.getAddDependantRequest().setValidDepenedant();
		validationMessage = validateDob(dob, validationMessage);
		validationMessage = validateRelationship(rel, validationMessage);
		if (this.getAddDependantRequest().getIsValidDependant()) { // Have dependents been added successfully
			this.checkBenefactorDependants(); // Enable dependents table
			this.createMessage("Benefactor Details", "Success", "Dependent has been added successfully");
		} else { // If not return warning message
			this.createMessage("Benefactor Details", "warning", validationMessage);
		}

		return null;
	}

	/**
	 * Action method This method starts the process for removing a benefactor
	 * dependant
	 * 
	 * @return null
	 */
	public String deleteBenefactorDependant() {

		this.getRemoveBenefactorDependants().getParameters().getRemoveBenefactorDependants().setBed_id_in(this.getBenDependentId());
		this.getRemoveBenefactorDependants().refresh();
		this.getGetBenefactorDetailsInfo().refresh();
		this.checkBenefactorDependants();
		return null;
	}

	/**
	 * Action method This method retrieves the premises associated with a passed
	 * postcode
	 * 
	 * @return null
	 */
	public String fetchPostCodeAddresses() {

		this.resetFirstLineAddressWrapperService();
		this.getAddressRequest().setBenefactorNumber(this.getBenefactorNumber());
		String postCode = getRelevantBenefactorsNewPostCode(this.getAddressRequest().getBenefactorNumber());
		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(postCode);
		this.getFirstLineAddressWrapper().refresh();

		return null;
	}

	/**
	 * Action method This method returns a correctly formmated address from a
	 * passed postcode and premises
	 * 
	 * @return null
	 */
	public String fetchCompleteAddress() {

		this.resetFirstLineAddressWrapperService();
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper()
				.setPostCode(this.getRelevantBenefactorsNewPostCode(this.getAddressRequest().getBenefactorNumber()));
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(this.getRelevantBenefactorsNewPremises(this.getAddressRequest().getBenefactorNumber()));
		this.getAddressLookupWrapper().refresh();
		this.updateNewAddressToRelevantBenefactor();
		if (this.getAddressRequest().getBenefactorNumber().equals("1")) {
			this.getSynchroniseBenefactors().setBenefactorOne(false);
		} else if (this.getAddressRequest().getBenefactorNumber().equals("2")) {
			this.getSynchroniseBenefactors().setBenefactorTwo(false);
		} else if (this.getAddressRequest().getBenefactorNumber().equals("NEW")) {
			// Do nothing
		} else {
			this.createMessage("Benefactor Details", "error",
					"An invalid Benefactor Number " + this.getAddressRequest().getBenefactorNumber() + " has been passed to fetchCompleteAddress");
		}
		this.getAddressRequest().release();
		return null;
	}

	/**
	 * Action method This method is used to copy an address from either the
	 * student or benefactor one(to two or new)
	 * 
	 * @return null
	 */
	public String copyAddress() {

		String address = this.getAddress();
		String benefactorNumber = this.getBenefactorNumber();

		if (address.equalsIgnoreCase("STUDENT")) {
			this.getGetLatestStudAddress().refresh();
			this.copyStudentAddress(benefactorNumber);
		} else if (address.equalsIgnoreCase("BENONE")) {
			this.copyBenOneAddress(benefactorNumber);
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid address type " + address + " has been passed to copyAddress for benefactor " + benefactorNumber);
		}

		return null;
	}

	/**
	 * Action method This method updates the benefactor id to the search
	 * benefactor service
	 * 
	 * @return null
	 */
	public String updateSearchBenefactor() {

		this.getSearchBen().getParameters().getSearchBen().setBen_id_1(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_id());
		this.getSearchBen().getParameters().getSearchBen().setBen_id_2(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_id());
		this.getSearchBen().refresh();
		this.getBenefactorNumber();

		return null;
	}

	/**
	 * Action method This method gets the benefactor dependant id from the
	 * current request
	 * 
	 * @return null
	 */
	public String updateBenDependentId() {

		this.setBenDependentId(PortalServlet.getCurrentRequest().getParameter("bed_id"));
		return null;
	}

	/**
	 * This method is responsible for updating the portlets data items from the
	 * preferences, running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {

		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetIncome().refresh();
		if (this.isNotAsyncCall()) {
			this.refreshServices();
		}
		this.setSelectedSessionCode(this.getSelectedSessionCodeAsInteger()); // Ranj Benning - Defect 145
		this.checkBenefactorDependants();
		if (this.getSynchroniseBenefactors().getBenefactorOne())
			this.synchroniseBenefactorOne();
		if (this.getSynchroniseBenefactors().getBenefactorTwo())
			this.synchroniseBenefactorTwo();
		// this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId());
		// DEFECT 166
		// this.getCheckProvisionalIncome().refresh();

	}

	/**
	 * This method is responsible for resetting the shared messaging data and
	 * clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {

		super.afterRenderResponse();
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
		this.resetServiceErrors();
		this.resetNewRequest();
		this.resetAddRequest();
		this.resetUpdateRequest();
		this.getSynchroniseBenefactors().setBenefactorOne(true);
		this.getSynchroniseBenefactors().setBenefactorTwo(true);
	}

	/**
	 * This method validates as passed relationship
	 * 
	 * @param rel
	 * @param validationMessage
	 * @return validationMessage
	 */
	private String validateRelationship(String rel, String validationMessage) {

		if (rel.equalsIgnoreCase("")) {
			if (validationMessage.equals("")) {
				validationMessage = "A dependants Relationship Type must be entered";
			} else {
				validationMessage = validationMessage + " - " + "A dependants Relationship Type must be entered";
			}
			this.getAddDependantRequest().setInvalidDepenedant();
		} else {
			if (this.getAddDependantRequest().getIsValidDependant()) {
				this.getInsertBenefactorDependants().refresh();
				this.getGetBenefactorDetailsInfo().refresh();
			}
		}
		return validationMessage;
	}

	/**
	 * This method validates a passed date of birth
	 * 
	 * @param dob
	 * @param validationMessage
	 * @return validationMessage
	 */
	private String validateDob(String dob, String validationMessage) {

		try {
			if (dob == null) {
				validationMessage = "A dependants Date of Birth must be entered";
				this.getAddDependantRequest().setInvalidDepenedant();
			} else {
				DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
				String newdate = df.format(new Date());
				Date newBenefactorDependantDob = df.parse(dob);
				Date dNow = df.parse(newdate);
				if (dNow.before(newBenefactorDependantDob)) {
					if (validationMessage.equals("")) {
						validationMessage = "A dependants Date of Birth cannot be in the future";
					} else {
						validationMessage = validationMessage + " - " + "A dependants Date of Birth cannot be in the future";
					}
					this.getAddDependantRequest().setInvalidDepenedant();
				}
			}
		} catch (ParseException e) {
			if (validationMessage.equals("")) {
				validationMessage = "Dependants Date of Birth failed validation";
			} else {
				validationMessage = validationMessage + " - " + "Dependants Date of Birth failed validation";
			}
			this.getAddDependantRequest().setInvalidDepenedant();
		}
		return validationMessage;
	}

	/**
	 * This method updates the parameters of the setBenDetails service
	 * 
	 * @param searchedBenefactorBenId
	 */
	private void updateSetBenDetailsParameters(String searchedBenefactorBenId) {

		if (this.getSearchRequest().getBenefactorNumber().equalsIgnoreCase("1")) {
			this.getSetBenDetails().getParameters().getSetBenDetails().setBen1_id_in(searchedBenefactorBenId);
			this.getSetBenDetails().getParameters().getSetBenDetails().setBen1_rel_id_in(this.getSearchRequest().getBenefactorRelationship());
			this.getSetBenDetails().getParameters().getSetBenDetails().setBen2_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_id());
			this.getSetBenDetails().getParameters().getSetBenDetails()
					.setBen2_rel_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_rel_id());
			this.getSetBenDetails().refresh();
		} else if (this.getSearchRequest().getBenefactorNumber().equalsIgnoreCase("2")) {
			String ben1_rel = this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_rel_id();
			String ben2_rel = this.getSearchRequest().getBenefactorRelationship();
			this.validateBenefactorRelationship(ben1_rel, ben2_rel); // Validate benefactor relationship
			if (this.getValidateBenefactorRelationships().getResult().isIsValidRelationship()) { // If validated insert benefactor details
				this.getSetBenDetails().getParameters().getSetBenDetails().setBen1_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_id());
				this.getSetBenDetails().getParameters().getSetBenDetails().setBen1_rel_id_in(ben1_rel);
				this.getSetBenDetails().getParameters().getSetBenDetails().setBen2_id_in(searchedBenefactorBenId);
				this.getSetBenDetails().getParameters().getSetBenDetails().setBen2_rel_id_in(ben2_rel);
				this.getSetBenDetails().refresh();
			} else { // If not return warning
				this.createMessage("Benefactor Details", "warning", this.getValidateBenefactorRelationships().getResult().getValidationMessage());
			}
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + this.getBenefactorNumber() + " has been passed to updateSetBenDetailsParameters");
		}
	}

	/**
	 * Sets parameters and executes service Validate Benefactors Relationship
	 * 
	 * @param ben1_rel
	 * @param ben2_rel
	 */
	private void validateBenefactorRelationship(String ben1_rel, String ben2_rel) {

		this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships().setBen1_rel_id(ben1_rel);
		this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships().setBen2_rel_id(ben2_rel);
		this.getValidateBenefactorRelationships().refresh();
	}

	/**
	 * This method updates the benefactor relationship once it has passed
	 * validation
	 * 
	 * @param benefactorNumber
	 */
	private void checkAndUpdateBenefactorRelationships(String benefactorNumber) {

		String ben_rel_id = this.getUpdatedBenRelId(benefactorNumber);
		if (!("".equalsIgnoreCase(ben_rel_id)) && !(ben_rel_id == null)) {
			this.updateBenefactorRelationship(benefactorNumber, ben_rel_id);
		} else {
			if (this.getBenefactorNumber().equals("1")) {
				this.getUpdateRequest().setBenefactorOneRelationshipMessage("You must enter a valid relationship");
				this.getUpdateRequest().setBenefactorOneRelationshipRenderMessage(true);
			} else if (this.getBenefactorNumber().equals("2")) {
				this.getUpdateRequest().setBenefactorTwoRelationshipMessage("You must enter a valid relationship");
				this.getUpdateRequest().setBenefactorTwoRelationshipRenderMessage(true);

			} else {
				this.createMessage("Benefactor Details", "error",
						"An invalid Benefactor Number " + this.getBenefactorNumber() + " has been passed to checkAndUpdateBenefactorRelationships");
			}
		}
	}

	/**
	 * This method updates the benefactor once it has passed validation
	 * 
	 * @param benefactorNumber
	 * @param benefactor
	 */
	private void checkAndUpdateBenefactor(String benefactorNumber, Benefactor benefactor) {

		boolean isValidBenefactor = this.validateUpdatingBenefactor(benefactorNumber);			
		if (isValidBenefactor) {
			this.updateSetBenefactorParameters(benefactor);
			this.getSetBenefactor().refresh();
			this.updateSynchroniseVariables(benefactorNumber);
		} else {
			if (benefactorNumber.equals("1")) {
				this.getSynchroniseBenefactors().setBenefactorOne(false);
			} else if (benefactorNumber.equals("2")) {
				this.getSynchroniseBenefactors().setBenefactorTwo(false);
			} else {
				this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + this.getBenefactorNumber() + " has been passed to checkAndUpdateBenefactor");
				this.updateSynchroniseVariables(benefactorNumber);
			}
		}
	}

	/**
	 * This method updates the parameters of the validation service for a new
	 * benefactor
	 */
	private void updateValidateBenefactorParametersForInsert() {

		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.Benefactor validateBenefactor = this.getValidateBenefactor().getParameters()
				.getValidateBenefactor().getBenefactor();
		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.Benefactor insertBenefactor = this.getInsertBenefactor().getParameters()
				.getInsertBenefactor().getNewBenefactor();
		validateBenefactor.setBen_id(this.getBenefactor_id());
		validateBenefactor.setNino(insertBenefactor.getNino());
		validateBenefactor.setTitle(insertBenefactor.getTitle());
		validateBenefactor.setForenames(insertBenefactor.getForenames());
		validateBenefactor.setInitials(insertBenefactor.getInitials());
		validateBenefactor.setSurname(insertBenefactor.getSurname());
		validateBenefactor.setHouse_no_name(insertBenefactor.getHouse_no_name());
		validateBenefactor.setAddr_l1(insertBenefactor.getAddr_l1());
		validateBenefactor.setAddr_l2(insertBenefactor.getAddr_l2());
		validateBenefactor.setAddr_l3(insertBenefactor.getAddr_l3());
		validateBenefactor.setAddr_l4(insertBenefactor.getAddr_l4());
		validateBenefactor.setPost_code(insertBenefactor.getPost_code());
		validateBenefactor.setMailsort(insertBenefactor.getMailsort());
		validateBenefactor.setTele_no(insertBenefactor.getTele_no());
		validateBenefactor.setConsent_to_share_student(insertBenefactor.getConsent_to_share_student());
		validateBenefactor.setEmail_addr(insertBenefactor.getEmail_addr());

		// This is set to 'false' so validation rules for an Update are not applied
		this.getValidateBenefactor().getParameters().getValidateBenefactor().setIsUpdate("false");
	}

	/**
	 * This method invokes the validation service for a new benefactor
	 */
	private void validateNewBenefactor() {

		if (this.getInsertBenefactor().getParameters().getInsertBenefactor().getRelationship_in() != null
				&& (!"".equalsIgnoreCase(this.getInsertBenefactor().getParameters().getInsertBenefactor().getRelationship_in()))) {
			this.updateValidateBenefactorRelationshipsParameters();
			this.getValidateBenefactorRelationships().refresh();
		} else {
			this.getValidateBenefactorRelationships().getResult().setIsValidRelationship(false);
			this.getValidateBenefactorRelationships().getResult().setValidationMessage("You must enter a valid relationship");
		}
		this.getValidateBenefactor().refresh();
	}

	/**
	 * This method inserts the new benefactor once validated
	 */
	private void applyNewBenefactor() {

		if (this.getValidateBenefactor().getResult().getIsValidBenefactor() && this.getValidateBenefactorRelationships().getResult().isIsValidRelationship()) {
			this.getInsertBenefactor().getParameters().getInsertBenefactor().setBenefactor_number_in(this.getNewRequest().getBenefactorNumber());
			this.getInsertBenefactor().refresh();
			if (this.getInsertBenefactor().getResult().getError_boolean().equalsIgnoreCase("true")) {
				// display error message
			} else {
				this.getNewRequest().setToggleModal(true);
				this.resetInsertBenefactorParameters();
			}
		} else {
			this.getNewRequest().setToggleModal(false);
		}
	}

	/**
	 * This method updates the passed benefactor onto the update services
	 * parameters
	 * 
	 * @param benefactor
	 */
	private void updateSetBenefactorParameters(Benefactor benefactor) {

		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.Benefactor updatedBenefactor = this.getSetBenefactor().getParameters().getSetBenefactor()
				.getUpdatedBenefactor();
		updatedBenefactor.setNino(benefactor.getNino());
		updatedBenefactor.setTitle(benefactor.getTitle());
		updatedBenefactor.setForenames(benefactor.getForename());
		updatedBenefactor.setInitials(benefactor.getInitials());
		updatedBenefactor.setSurname(benefactor.getSurname());
		updatedBenefactor.setHouse_no_name(benefactor.getHouseNoName());
		updatedBenefactor.setAddr_l1(benefactor.getAddrL1());
		updatedBenefactor.setAddr_l2(benefactor.getAddrL2());
		updatedBenefactor.setAddr_l3(benefactor.getAddrL3());
		updatedBenefactor.setAddr_l4(benefactor.getAddrL4());
		updatedBenefactor.setPost_code(benefactor.getPostCode());
		updatedBenefactor.setMailsort(benefactor.getMailSort());
		updatedBenefactor.setTele_no(benefactor.getTeleNo());
		updatedBenefactor.setConsent_to_share_student(benefactor.getConsentToShare());
		updatedBenefactor.setEmail_addr(benefactor.getEmailAddr());

	}

	/**
	 * This method updates the relevant benefactors relationship once validated
	 * 
	 * @param benefactorNumber
	 * @param ben_rel_id
	 */
	private void updateBenefactorRelationship(String benefactorNumber, String ben_rel_id) {

		this.getSetBenDetails().getParameters().getSetBenDetails().setBen1_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_id());
		this.getSetBenDetails().getParameters().getSetBenDetails().setBen2_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_id());
		if (benefactorNumber.equalsIgnoreCase("1")) {
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships().setBen1_rel_id(ben_rel_id);
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships()
					.setBen2_rel_id(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_rel_id());
			this.getValidateBenefactorRelationships().refresh();
			if (this.getValidateBenefactorRelationships().getResult().isIsValidRelationship()) {
				this.getSetBenDetails().getParameters().getSetBenDetails().setBen1_rel_id_in(ben_rel_id);
				this.getSetBenDetails().getParameters().getSetBenDetails()
						.setBen2_rel_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_rel_id());
				this.getSetBenDetails().refresh();
			} else {
				this.getUpdateRequest().setBenefactorOneRelationshipMessage(this.getValidateBenefactorRelationships().getResult().getValidationMessage());
				this.getUpdateRequest().setBenefactorOneRelationshipRenderMessage(true);
			}
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships()
					.setBen2_rel_id(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_rel_id());
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships().setBen1_rel_id(ben_rel_id);
			this.getValidateBenefactorRelationships().refresh();
			if (this.getValidateBenefactorRelationships().getResult().isIsValidRelationship()) {
				this.getSetBenDetails().getParameters().getSetBenDetails()
						.setBen1_rel_id_in(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_rel_id());
				this.getSetBenDetails().getParameters().getSetBenDetails().setBen2_rel_id_in(ben_rel_id);
				this.getSetBenDetails().refresh();
			} else {
				this.getUpdateRequest().setBenefactorTwoRelationshipMessage(this.getValidateBenefactorRelationships().getResult().getValidationMessage());
				this.getUpdateRequest().setBenefactorTwoRelationshipRenderMessage(true);
			}
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to updateBenefactorRelationship");
		}
	}

	/**
	 * This method copies the relevant benefactors details to the validation
	 * service
	 * 
	 * @param benefactorNumber
	 */
	private boolean validateUpdatingBenefactor(String benefactorNumber) {

		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.Benefactor validateBenefactor = this.getValidateBenefactor().getParameters()
				.getValidateBenefactor().getBenefactor();
		validateBenefactor.setBen_id(this.getBenefactor_id());
		validateBenefactor.setNino(this.getRelevantBenefactor(benefactorNumber).getNino());
		validateBenefactor.setTitle(this.getRelevantBenefactor(benefactorNumber).getTitle());
		validateBenefactor.setForenames(this.getRelevantBenefactor(benefactorNumber).getForename());
		validateBenefactor.setInitials(this.getRelevantBenefactor(benefactorNumber).getInitials());
		validateBenefactor.setSurname(this.getRelevantBenefactor(benefactorNumber).getSurname());
		validateBenefactor.setHouse_no_name(this.getRelevantBenefactor(benefactorNumber).getHouseNoName());
		validateBenefactor.setAddr_l1(this.getRelevantBenefactor(benefactorNumber).getAddrL1());
		validateBenefactor.setAddr_l2(this.getRelevantBenefactor(benefactorNumber).getAddrL2());
		validateBenefactor.setAddr_l3(this.getRelevantBenefactor(benefactorNumber).getAddrL3());
		validateBenefactor.setAddr_l4(this.getRelevantBenefactor(benefactorNumber).getAddrL4());
		validateBenefactor.setPost_code(this.getRelevantBenefactor(benefactorNumber).getPostCode());
		validateBenefactor.setMailsort(this.getRelevantBenefactor(benefactorNumber).getMailSort());
		validateBenefactor.setTele_no(this.getRelevantBenefactor(benefactorNumber).getTeleNo());
		validateBenefactor.setConsent_to_share_student(this.getRelevantBenefactor(benefactorNumber).getConsentToShare());

		// This is set to 'true' so validation rules will apply specific rules for an Update
		this.getValidateBenefactor().getParameters().getValidateBenefactor().setIsUpdate("true");
		this.getValidateBenefactor().refresh();
		return this.getValidateBenefactor().getResult().getIsValidBenefactor();
	}

	/**
	 * This method copies the relevant benefactors relationship to the
	 * validation service
	 */
	private void updateValidateBenefactorRelationshipsParameters() {

		if (this.getNewRequest().getBenefactorNumber().equalsIgnoreCase("1")) {
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships()
					.setBen1_rel_id(this.getInsertBenefactor().getParameters().getInsertBenefactor().getRelationship_in());
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships()
					.setBen2_rel_id(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_rel_id());
		} else if (this.getNewRequest().getBenefactorNumber().equalsIgnoreCase("2")) {
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships()
					.setBen2_rel_id(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_rel_id());
			this.getValidateBenefactorRelationships().getParameters().getValidateBenefactorRelationships()
					.setBen1_rel_id(this.getInsertBenefactor().getParameters().getInsertBenefactor().getRelationship_in());
		} else {
			this.createMessage("Benefactor Details", "error",
					"An invalid Benefactor Number " + this.getBenefactorNumber() + " has been passed to updateValidateBenefactorRelationshipsParameters");
		}
	}

	/**
	 * This method will copy the new address to either the relevant benefactor
	 * or the new benefactor bean
	 */
	private void updateNewAddressToRelevantBenefactor() {

		com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.address newAddress;
		newAddress = this.getAddressLookupWrapper().getResult().getAddress();
		if (this.getAddressRequest().getBenefactorNumber().equalsIgnoreCase("NEW")) {
			com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.Benefactor relevantBenefactor = this.getInsertBenefactor().getParameters()
					.getInsertBenefactor().getNewBenefactor();
			relevantBenefactor.setHouse_no_name(newAddress.getAddressLine1());
			relevantBenefactor.setAddr_l1(newAddress.getAddressLine2());
			relevantBenefactor.setAddr_l2(newAddress.getAddressLine3());
			relevantBenefactor.setAddr_l3("");
			relevantBenefactor.setAddr_l4(newAddress.getAddressLine4());
			relevantBenefactor.setPost_code(newAddress.getPostCode());
			relevantBenefactor.setMailsort(newAddress.getMailsort());
		} else {
			Benefactor relevantBenefactor = this.getRelevantBenefactor(this.getAddressRequest().getBenefactorNumber());
			relevantBenefactor.setHouseNoName(newAddress.getAddressLine1());
			relevantBenefactor.setAddrL1(newAddress.getAddressLine2());
			relevantBenefactor.setAddrL2(newAddress.getAddressLine3());
			relevantBenefactor.setAddrL3("");
			relevantBenefactor.setAddrL4(newAddress.getAddressLine4());
			relevantBenefactor.setPostCode(newAddress.getPostCode());
			relevantBenefactor.setMailSort(newAddress.getMailsort());
		}
	}

	/**
	 * This method returns the post code for the benefactor related to the
	 * benefactor number passed
	 * 
	 * @param benefactorNumber
	 * @return postCode
	 */
	private String getRelevantBenefactorsNewPostCode(String benefactorNumber) {

		String postCode = "";
		if (benefactorNumber.equalsIgnoreCase("1")) {
			postCode = this.getAddressRequest().getBenOnePostCode();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			postCode = this.getAddressRequest().getBenTwoPostCode();
		} else if (benefactorNumber.equalsIgnoreCase("NEW")) {
			postCode = this.getAddressRequest().getNewBenPostCode();
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to getRelevantBenefactorsNewPostCode");
		}

		return postCode;
	}

	/**
	 * This method returns the premises for the benefactor related to the
	 * benefactor number passed
	 * 
	 * @param benefactorNumber
	 * @return premises
	 */
	private String getRelevantBenefactorsNewPremises(String benefactorNumber) {

		String premises = "";
		if (benefactorNumber.equalsIgnoreCase("1")) {
			premises = this.getAddressRequest().getBenOnePremises();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			premises = this.getAddressRequest().getBenTwoPremises();
		} else if (benefactorNumber.equalsIgnoreCase("NEW")) {
			premises = this.getAddressRequest().getNewBenPremises();
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to getRelevantBenefactorsNewPremises");
		}

		return premises;
	}

	/**
	 * This method copies the benefactor one address to the benefactor related
	 * to the passed benefactor number(two or new)
	 * 
	 * @param benefactorNumber
	 */
	private void copyBenOneAddress(String benefactorNumber) {

		if (benefactorNumber.equalsIgnoreCase("2")) {
			this.getBenefactorTwo().setHouseNoName(this.getBenefactorOne().getHouseNoName());
			this.getBenefactorTwo().setAddrL1(this.getBenefactorOne().getAddrL1());
			this.getBenefactorTwo().setAddrL2(this.getBenefactorOne().getAddrL2());
			this.getBenefactorTwo().setAddrL3(this.getBenefactorOne().getAddrL3());
			this.getBenefactorTwo().setAddrL4(this.getBenefactorOne().getAddrL4());
			this.getBenefactorTwo().setPostCode(this.getBenefactorOne().getPostCode());
			this.getBenefactorTwo().setMailSort(this.getBenefactorOne().getMailSort());
			this.updateBenefactor();
		} else if (benefactorNumber.equalsIgnoreCase("NEW")) {
			com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.Benefactor newBenefactor = this.getInsertBenefactor().getParameters()
					.getInsertBenefactor().getNewBenefactor();
			newBenefactor.setHouse_no_name(this.getBenefactorOne().getHouseNoName());
			newBenefactor.setAddr_l1(this.getBenefactorOne().getAddrL1());
			newBenefactor.setAddr_l2(this.getBenefactorOne().getAddrL2());
			newBenefactor.setAddr_l3(this.getBenefactorOne().getAddrL3());
			newBenefactor.setAddr_l4(this.getBenefactorOne().getAddrL4());
			newBenefactor.setPost_code(this.getBenefactorOne().getPostCode());
			newBenefactor.setMailsort(this.getBenefactorOne().getMailSort());
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to copyAddress");
		}
	}

	/**
	 * This method copies the Students address to the benefactor related to the
	 * passed benefactor number
	 * 
	 * @param benefactorNumber
	 */
	private void copyStudentAddress(String benefactorNumber) {

		com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.StudAddress studAddress = this.getGetLatestStudAddress().getResult()
				.getLatestStudAddress();
		if (benefactorNumber.equals("1")) {
			this.getBenefactorOne().setHouseNoName(studAddress.getHOUSE_NO_NAME());
			this.getBenefactorOne().setAddrL1(studAddress.getADDR_L1());
			this.getBenefactorOne().setAddrL2(studAddress.getADDR_L2());
			this.getBenefactorOne().setAddrL3(studAddress.getADDR_L3());
			this.getBenefactorOne().setAddrL4(studAddress.getADDR_L4());
			this.getBenefactorOne().setPostCode(studAddress.getPOST_CODE());
			this.getBenefactorOne().setMailSort(studAddress.getMAILSORT());
			this.updateBenefactor();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			this.getBenefactorTwo().setHouseNoName(studAddress.getHOUSE_NO_NAME());
			this.getBenefactorTwo().setAddrL1(studAddress.getADDR_L1());
			this.getBenefactorTwo().setAddrL2(studAddress.getADDR_L2());
			this.getBenefactorTwo().setAddrL3(studAddress.getADDR_L3());
			this.getBenefactorTwo().setAddrL4(studAddress.getADDR_L4());
			this.getBenefactorTwo().setPostCode(studAddress.getPOST_CODE());
			this.getBenefactorTwo().setMailSort(studAddress.getMAILSORT());
			this.updateBenefactor();
		} else if (benefactorNumber.equalsIgnoreCase("NEW")) {
			com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.Benefactor newBenefactor = this.getInsertBenefactor().getParameters()
					.getInsertBenefactor().getNewBenefactor();
			newBenefactor.setHouse_no_name(studAddress.getHOUSE_NO_NAME());
			newBenefactor.setAddr_l1(studAddress.getADDR_L1());
			newBenefactor.setAddr_l2(studAddress.getADDR_L2());
			newBenefactor.setAddr_l3(studAddress.getADDR_L3());
			newBenefactor.setAddr_l4(studAddress.getADDR_L4());
			newBenefactor.setPost_code(studAddress.getPOST_CODE());
			newBenefactor.setMailsort(studAddress.getMAILSORT());
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to copyAddress");
		}
	}

	/**
	 * Get passed control parameter from current request
	 */
	private String getAddress() {
		return PortalServlet.getCurrentRequest().getParameter("address");
	}

	/**
	 * This method returns the benefactor id from the benefactor related to the
	 * passed benefactor number
	 * 
	 * @param benefactorNumber
	 * @return benId
	 */
	private String getBenId(String benefactorNumber) {

		String benId = null;
		if (benefactorNumber.equalsIgnoreCase("1")) {
			benId = this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_id();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			benId = this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_id();
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to getBenId");
		}
		return benId;
	}

	/**
	 * Get passed control parameter from current request
	 */
	private String getBenefactorNumber() {
		return PortalServlet.getCurrentRequest().getParameter("benefactorNumber");
	}

	/**
	 * This method returns the relevant benefactor as a bean from the passed
	 * benefactor number
	 * 
	 * @param benefactorNumber
	 * @return benefactor
	 */
	private Benefactor getRelevantBenefactor(String benefactorNumber) {

		Benefactor benefactor = null;
		if (benefactorNumber.equalsIgnoreCase("1")) {
			benefactor = this.getBenefactorOne();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			benefactor = this.getBenefactorTwo();
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to getRelevantBenefactorIncome");
		}
		return benefactor;
	}

	/**
	 * This method returns the Relationship Id of the updating benefactor
	 * 
	 * @param benefactorNumber
	 */
	private String getUpdatedBenRelId(String benefactorNumber) {

		String benRelId = null;
		if (benefactorNumber.equalsIgnoreCase("1")) {
			benRelId = this.getBenefactorOne().getRelationship();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			benRelId = this.getBenefactorTwo().getRelationship();
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to getUpdatedBenRelId");
		}
		return benRelId;
	}

	/**
	 * This method resets the output of the validation services
	 */
	private void resetValidationServices() {

		this.getValidateBenefactor().getResult().setIsValidBenefactor(true);
		this.getValidateBenefactor().getResult().setValidationErrors(new String[] {});
		this.getValidateBenefactorRelationships().getResult().setIsValidRelationship(true);
		this.getValidateBenefactorRelationships().getResult().setValidationMessage("");
	}

	/**
	 * This method resets the new request bean
	 */
	private void resetNewRequest() {
		this.getNewRequest().setToggleModal(false);
		this.getNewRequest().setShowDuplicateWarning(false);
	}

	/**
	 * This method resets the Add Request bean
	 */
	private void resetAddRequest() {
		this.getAddDependantRequest().setIsValidDependant(false);
		this.getAddDependantRequest().setToggleModal(false);
	}

	/**
	 * This method resets the Update request bean
	 */
	private void resetUpdateRequest() {
		this.getUpdateRequest().setBenefactorOneRelationshipMessage("");
		this.getUpdateRequest().setBenefactorOneRelationshipRenderMessage(false);
		this.getUpdateRequest().setBenefactorTwoRelationshipMessage("");
		this.getUpdateRequest().setBenefactorTwoRelationshipRenderMessage(false);
	}

	/**
	 * This method resets the services error flags
	 */
	private void resetServiceErrors() {

		this.getGetBenefactorDetailsInfo().getResult().setError_boolean("false");
		this.getGetBenefactorDetailsInfo().getResult().setError_text("");
		this.getSearchBen().getResult().setError_boolean("false");
		this.getSearchBen().getResult().setError_text("");
		this.getSetBenDetails().getResult().setError_boolean("false");
		this.getSetBenDetails().getResult().setError_text("");
		this.getSetBenefactor().getResult().setError_boolean("false");
		this.getSetBenefactor().getResult().setError_text("");
		this.getInsertBenefactor().getResult().setError_boolean("false");
		this.getInsertBenefactor().getResult().setError_text("");
		this.getRemoveBenefactor().getResult().setError_boolean("false");
		this.getRemoveBenefactor().getResult().setError_text("");
		this.getRemoveBenefactorDependants().getResult().setError_boolean("false");
		this.getRemoveBenefactorDependants().getResult().setError_text("");
		this.getCheckDuplicateBenefactor().getResult().setError_boolean("false");
		this.getCheckDuplicateBenefactor().getResult().setError_text("");
		this.getInsertBenefactorDependants().getResult().setError_boolean("false");
		this.getInsertBenefactorDependants().getResult().setError_text("");
	}

	/**
	 * This method resets the parameters of the search service
	 */
	private void resetSearchParameters() {
		this.getSearchBen().getParameters().getSearchBen().setForenames("");
		this.getSearchBen().getParameters().getSearchBen().setSurname("");
		this.getSearchBen().getParameters().getSearchBen().setNino("");
		this.getSearchBen().getParameters().getSearchBen().setPostcode("");
		this.getSearchBen().getResult().setPossibleMatches(null);
		this.getPossibleMatchesProvider().refresh();
	}

	/**
	 * This method resets the parameters of the InsertBenefactor service
	 */
	private void resetInsertBenefactorParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.Benefactor newBenefactor = this.getInsertBenefactor().getParameters()
				.getInsertBenefactor().getNewBenefactor();
		newBenefactor.setNino("");
		newBenefactor.setTitle("");
		newBenefactor.setForenames("");
		newBenefactor.setInitials("");
		newBenefactor.setSurname("");
		newBenefactor.setHouse_no_name("");
		newBenefactor.setAddr_l1("");
		newBenefactor.setAddr_l2("");
		newBenefactor.setAddr_l3("");
		newBenefactor.setAddr_l4("");
		newBenefactor.setPost_code("");
		newBenefactor.setMailsort("");
		newBenefactor.setTele_no("");
		newBenefactor.setConsent_to_share_student("");
		newBenefactor.setEmail_addr("");
	}

	/**
	 * This method resets the parameters of the CheckDuplicate service
	 */
	private void resetCheckDuplicate() {
		this.getCheckDuplicateBenefactor().getParameters().getCheckDuplicateBenefactor().setForename_in("");
		this.getCheckDuplicateBenefactor().getParameters().getCheckDuplicateBenefactor().setSurname_in("");
		this.getCheckDuplicateBenefactor().getResult().setPossible_duplicates(new String[] {});
		this.getCheckDuplicateBenefactor().getResult().setRow_count("0");
	}

	/**
	 * This method resets the parameters of the FirstLineAddressWrapperService
	 */
	private void resetFirstLineAddressWrapperService() {
		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode("");
		this.getFirstLineAddressWrapper().getResult().setResidentialPremises(new String[] {});
	}

	/**
	 * This method resets all managed beans to default values
	 */
	private void initialisemanagedBeans() {
		this.getBenefactorOne().release();
		this.getBenefactorTwo().release();
		this.getSynchroniseBenefactors().release();
		this.getAddDependantRequest().release();
		this.getDeleteRequest().release();
		this.getNewRequest().release();
		this.getSearchRequest().release();
		this.getUpdateRequest().release();
		this.getAddressRequest().release();
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * This method refreshes the service that populates the dorp down menues
	 */
	private void refreshDropDownServices() {
		this.getGetBenefactorMenuInfo().refresh();
	}

	/**
	 * This method copies the value of the portlets preferences to the data
	 * items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.setStudSessionId(this.getBenefactorDetails().getStud_session_id());
			this.getGetStudSessionPKeys().refresh();
			this.setStudRefNo(this.getGetStudSessionPKeys().getResult().getSTUD_REF_NO());
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method refreshs the main getter service
	 */
	private void refreshServices() {
		this.getGetBenefactorDetailsInfo().refresh();
	}

	/**
	 * This method updates the flags for synchronising the benefactors after
	 * checking the service error flag values
	 */
	private void updateSynchroniseVariables(String benefactorNumber) {
		if (this.getSetBenefactor().getResult().getError_boolean().equalsIgnoreCase("true")) {
			if (benefactorNumber.equals("1")) {
				this.getSynchroniseBenefactors().setBenefactorOne(false);
			} else if (benefactorNumber.equals("2")) {
				this.getSynchroniseBenefactors().setBenefactorTwo(false);
			} else {
				this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to updateSynchroniseVariables");
			}
		} else {
			this.getSynchroniseBenefactors().setBenefactorOne(true);
			this.getSynchroniseBenefactors().setBenefactorTwo(true);
		}
	}

	/**
	 * This method copies the data from the service to the benefactor one
	 * managed bean
	 */
	private void synchroniseBenefactorOne() {
		if (!"".equalsIgnoreCase(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_id())) {
			this.getBenefactorOne().setRenderBenefactor(true);
			this.getBenefactorOne().setBenId(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_id());
			this.getBenefactorOne().setNino(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getNino());
			this.getBenefactorOne().setTitle(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getTitle());
			this.getBenefactorOne().setForename(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getForenames());
			this.getBenefactorOne().setInitials(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getInitials());
			this.getBenefactorOne().setSurname(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getSurname());
			this.getBenefactorOne().setHouseNoName(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getHouse_no_name());
			this.getBenefactorOne().setAddrL1(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getAddr_l1());
			this.getBenefactorOne().setAddrL2(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getAddr_l2());
			this.getBenefactorOne().setAddrL3(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getAddr_l3());
			this.getBenefactorOne().setAddrL4(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getAddr_l4());
			this.getBenefactorOne().setPostCode(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getPost_code());
			this.getBenefactorOne().setMailSort(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getMailsort());
			this.getBenefactorOne().setTeleNo(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getTele_no());
			this.getBenefactorOne().setConsentToShare(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getConsent_to_share_student());
			this.getBenefactorOne().setRelationship(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen1_rel_id());
			this.getBenefactorOne().setEmailAddr(this.getGetBenefactorDetailsInfo().getResult().getBenefactorOne().getEmail_addr());
		} else {
			this.getBenefactorOne().setRenderBenefactor(false);
		}
	}

	/**
	 * This method copies the data from the service to the benefactor two
	 * managed bean
	 */
	private void synchroniseBenefactorTwo() {
		if (!"".equalsIgnoreCase(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_id())) {
			this.getBenefactorTwo().setRenderBenefactor(true);
			this.getBenefactorTwo().setBenId(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_id());
			this.getBenefactorTwo().setNino(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getNino());
			this.getBenefactorTwo().setTitle(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getTitle());
			this.getBenefactorTwo().setForename(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getForenames());
			this.getBenefactorTwo().setInitials(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getInitials());
			this.getBenefactorTwo().setSurname(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getSurname());
			this.getBenefactorTwo().setHouseNoName(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getHouse_no_name());
			this.getBenefactorTwo().setAddrL1(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getAddr_l1());
			this.getBenefactorTwo().setAddrL2(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getAddr_l2());
			this.getBenefactorTwo().setAddrL3(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getAddr_l3());
			this.getBenefactorTwo().setAddrL4(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getAddr_l4());
			this.getBenefactorTwo().setPostCode(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getPost_code());
			this.getBenefactorTwo().setMailSort(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getMailsort());
			this.getBenefactorTwo().setTeleNo(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getTele_no());
			this.getBenefactorTwo().setConsentToShare(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getConsent_to_share_student());
			this.getBenefactorTwo().setRelationship(this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getBen2_rel_id());
			this.getBenefactorTwo().setEmailAddr(this.getGetBenefactorDetailsInfo().getResult().getBenefactorTwo().getEmail_addr());
		} else {
			this.getBenefactorTwo().setRenderBenefactor(false);
		}
	}

	/**
	 * This method checks to determine if the benefactor dependants table should
	 * be displayed
	 */
	private void checkBenefactorDependants() {
		this.getGetBenefactorDetailsInfo().refresh();
		com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.getbenefactordetailsinfo_wsd.BenefactorDependant bd[] = this.getGetBenefactorDetailsInfo().getResult()
				.getBenefactorDependants();
		if (bd != null) {
			if (bd[0].getBed_id() != null) {
				if (bd[0].getBed_id().length() > 0) {
					this.setRenderBenefactorDependants(true);
				} else {
					this.setRenderBenefactorDependants(false);
				}
			} else {
				this.setRenderBenefactorDependants(false);
			}
		} else {
			this.setRenderBenefactorDependants(false);
		}
	}

	/**
	 * Action method This method creates a client side error with data in the
	 * ClientSideError managed bean
	 * 
	 * @return null
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}


	// Used to check if string value is a number
	private static boolean isNumeric(String str) {
		try {
			@SuppressWarnings("unused")
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	private Integer getSelectedSessionCodeAsInteger() {
		String strSessionCode = null;
		Integer intSessionCode = 0;
		strSessionCode = this.getGetBenefactorDetailsInfo().getResult().getStudentBenefactorDetails().getSession_code();
		if (strSessionCode != null && strSessionCode != "" && isNumeric(strSessionCode)) {
			intSessionCode = Integer.parseInt(strSessionCode);
		}
		return intSessionCode;
	}

	public java.lang.Integer getSelectedSessionCode() {
		return selectedSessionCode;
	}

	public void setSelectedSessionCode(java.lang.Integer selectedSessionCode) {
		this.selectedSessionCode = selectedSessionCode;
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