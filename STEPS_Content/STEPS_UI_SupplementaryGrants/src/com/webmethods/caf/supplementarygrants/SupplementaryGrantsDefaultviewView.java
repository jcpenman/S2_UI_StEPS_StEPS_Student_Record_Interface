/**
 * 
 */
package com.webmethods.caf.supplementarygrants;

/**
 * @author Paddy
 * 
 */

public class SupplementaryGrantsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http:/ /java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.supplementarygrants.SupplementaryGrants supplementaryGrants = null;
	private com.webmethods.caf.supplementarygrants.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.String studSessionId;

	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.supplementarygrants.SelectedDependant selectedDependant = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dependantsRelationshipDDProvider = null;
	private java.lang.Boolean dependantsPresent;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider dependantsProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.supplementarygrants.ActionPerformed actionPerformed = null;
	private com.webmethods.caf.supplementarygrants.DuplicateDetails duplicateDetails = null;
	private java.lang.String amendedDependantsOriginalRelationshipType;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.GetMenuInfo_WSC getSupGrantsMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.GetLPCG_WSC getLPCG = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.SetLPCG_WSC setLPCG = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.GetDependants_WSC getDependants = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.adddependants_wsd.AddDependants_WSC addDependants = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setdependants_wsd.SetDependants_WSC setDependants = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.deletedependants_wsd.DeleteDependants_WSC deleteDependants = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.validatedependant_wsd.ValidateDependant_WSC validateDependant = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.CheckDupDep_WSC checkDupDep = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.CheckDupSpouse_WSC checkDupSpouse = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC firstLineAddressWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC addressLookupWrapper = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residentialPremisesProvider = null;
	private com.webmethods.caf.supplementarygrants.SpouseDetails spouseDetails = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SELECTEDDEPENDANT_PROPERTY_BINDINGS = new String[][] { 
		    { "#{selectedDependant.std_id}", "#{dependant.std_id}" },
			{ "#{selectedDependant.forename}", "#{dependant.forename}" }, 
			{ "#{selectedDependant.surname}", "#{dependant.surname}" },
			{ "#{selectedDependant.relationship}", "#{dependant.relationshipId}" }, 
			{ "#{selectedDependant.dob}", "#{dependant.dob}" },
			{ "#{selectedDependant.start_date}", "#{dependant.start_date}" }, 
			{ "#{selectedDependant.end_date}", "#{dependant.end_date}" },
			{ "#{selectedDependant.income}", "#{dependant.income}" }, 
			{ "#{selectedDependant.emailAddr}", "#{dependant.email_addr}" }, 
			{ "#{selectedDependant.houseNoName}", "#{dependant.house_no_name}" },
			{ "#{selectedDependant.addrL1}", "#{dependant.addr_l1}" },
			{ "#{selectedDependant.addrL2}", "#{dependant.addr_l2}" },
			{ "#{selectedDependant.addrL3}", "#{dependant.addr_l3}" },
			{ "#{selectedDependant.addrL4}", "#{dependant.addr_l4}" },
			{ "#{selectedDependant.postcode}", "#{dependant.post_code}" },
			};
	private static final String[][] DEPENDANTSRELATIONSHIPDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dependantsRelationshipDDProvider.rowVariable}", "deprelDD" },
			{ "#{dependantsRelationshipDDProvider.valueBinding}", "#{deprelDD.value}" }, { "#{dependantsRelationshipDDProvider.labelBinding}", "#{deprelDD.label}" },
			{ "#{dependantsRelationshipDDProvider.array}", "#{SupplementaryGrantsDefaultviewView.getSupGrantsMenuInfo.result.deprelDD}" }, };
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.array}", "#{SupplementaryGrantsDefaultviewView.validateDependant.result.validationMessages}" }, };
	private static final String[][] ACTIONPERFORMED_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DUPLICATEDETAILS_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] DEPENDANTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{dependantsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.Dependants" },
			{ "#{dependantsProvider.rowVariable}", "dependant" }, { "#{dependantsProvider.rowIdBinding}", "#{dependant.std_id}" },
			{ "#{dependantsProvider.array}", "#{SupplementaryGrantsDefaultviewView.getDependants.result.depOutput.dependants}" }, };
	private static final String[][] SPOUSEDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" }, { "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" }, };
	private static final String[][] GETSUPGRANTSMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getSupGrantsMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getSupGrantsMenuInfo.autoRefresh}", "false" }, { "#{getSupGrantsMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSupGrantsMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSupGrantsMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:getSupGrantsMenuInfo_WSD" }, };
	private static final String[][] GETLPCG_PROPERTY_BINDINGS = new String[][] { { "#{getLPCG.authCredentials.requiresAuth}", "true" }, { "#{getLPCG.autoRefresh}", "false" },
			{ "#{getLPCG.parameters.getLPCG.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{getLPCG.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, { "#{getLPCG.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getLPCG.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:getLPCG_WSD" }, };
	private static final String[][] SETLPCG_PROPERTY_BINDINGS = new String[][] { { "#{setLPCG.authCredentials.requiresAuth}", "true" }, { "#{setLPCG.autoRefresh}", "false" },
			{ "#{setLPCG.parameters.setLPCG.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{setLPCG.parameters.setLPCG.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setLPCG.parameters.setLPCG.amendedLPCG.max_lpcg_paid}", "#{SupplementaryGrantsDefaultviewView.getLPCG.result.LPCG.max_lpcg_paid}" },
			{ "#{setLPCG.parameters.setLPCG.amendedLPCG.lpcg_paid_amt}", "#{SupplementaryGrantsDefaultviewView.getLPCG.result.LPCG.lpcg_paid_amt}" },
			{ "#{setLPCG.parameters.setLPCG.amendedLPCG.child_care_no}", "#{SupplementaryGrantsDefaultviewView.getLPCG.result.LPCG.child_care_no}" },
			{ "#{setLPCG.parameters.setLPCG.amendedLPCG.child_care_name}", "#{SupplementaryGrantsDefaultviewView.getLPCG.result.LPCG.child_care_name}" },
			{ "#{setLPCG.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, { "#{setLPCG.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setLPCG.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:setLPCG_WSD" }, };
	private static final String[][] GETDEPENDANTS_PROPERTY_BINDINGS = new String[][] { { "#{getDependants.authCredentials.requiresAuth}", "true" },
			{ "#{getDependants.autoRefresh}", "false" }, { "#{getDependants.parameters.getDependants.stud_session_id}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{getDependants.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDependants.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDependants.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:getDependants_WSD" }, };
	private static final String[][] ADDDEPENDANTS_PROPERTY_BINDINGS = new String[][] { { "#{addDependants.authCredentials.requiresAuth}", "true" },
			{ "#{addDependants.autoRefresh}", "false" }, { "#{addDependants.parameters.addDependants.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{addDependants.parameters.addDependants.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{addDependants.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addDependants.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{addDependants.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:addDependants_WSD" }, };
	private static final String[][] SETDEPENDANTS_PROPERTY_BINDINGS = new String[][] { { "#{setDependants.authCredentials.requiresAuth}", "true" },
			{ "#{setDependants.autoRefresh}", "false" }, { "#{setDependants.parameters.setDependants.USER}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setDependants.parameters.setDependants.STUD_SESSION_ID}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{setDependants.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setDependants.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setDependants.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:setDependants_WSD" }, };
	private static final String[][] DELETEDEPENDANTS_PROPERTY_BINDINGS = new String[][] { { "#{deleteDependants.authCredentials.requiresAuth}", "true" },
			{ "#{deleteDependants.autoRefresh}", "false" }, { "#{deleteDependants.parameters.deleteDependants.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{deleteDependants.parameters.deleteDependants.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{deleteDependants.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{deleteDependants.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{deleteDependants.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:deleteDependants_WSD" }, };
	private static final String[][] VALIDATEDEPENDANT_PROPERTY_BINDINGS = new String[][] { { "#{validateDependant.authCredentials.requiresAuth}", "true" },
			{ "#{validateDependant.autoRefresh}", "false" },
			{ "#{validateDependant.parameters.validateDependant.stud_session_id}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{validateDependant.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateDependant.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateDependant.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:validateDependant_WSD" }, };
	private static final String[][] CHECKDUPDEP_PROPERTY_BINDINGS = new String[][] { { "#{checkDupDep.authCredentials.requiresAuth}", "true" },
			{ "#{checkDupDep.autoRefresh}", "false" }, { "#{checkDupDep.parameters.checkDupDep.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{checkDupDep.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{checkDupDep.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{checkDupDep.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:checkDupDep_WSD" }, };
	private static final String[][] CHECKDUPSPOUSE_PROPERTY_BINDINGS = new String[][] { { "#{checkDupSpouse.authCredentials.requiresAuth}", "true" },
			{ "#{checkDupSpouse.autoRefresh}", "false" },
			{ "#{checkDupSpouse.parameters.checkDupSpouse.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}" },
			{ "#{checkDupSpouse.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{checkDupSpouse.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{checkDupSpouse.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:checkDupSpouse_WSD" }, };	
	private static final String[][] FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS = new String[][] {
			{"#{firstLineAddressWrapper.authCredentials.authenticationMethod}", "1"},
			{"#{firstLineAddressWrapper.authCredentials.requiresAuth}", "true"},
			{"#{firstLineAddressWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:firstLineAddressWrapper_WSD"},
			{"#{firstLineAddressWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
			{"#{firstLineAddressWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] {
			{"#{addressLookupWrapper.authCredentials.authenticationMethod}", "1"},
			{"#{addressLookupWrapper.authCredentials.requiresAuth}", "true"},
			{"#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:addressLookupWrapper_WSD"},
			{"#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
			{"#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};	
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ResidentialPremisesProvider.rowVariable}", "residentialPremise"},
		{"#{ResidentialPremisesProvider.valueBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.labelBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.array}", "#{SupplementaryGrantsDefaultviewView.firstLineAddressWrapper.result.residentialPremises}"},
	};
	private java.lang.String selectedPremise;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.GetLatestStudAddress_WSC getLatestStudAddress = null;
	private static final String[][] GETLATESTSTUDADDRESS_PROPERTY_BINDINGS = new String[][] {
		{"#{getLatestStudAddress.authCredentials.authenticationMethod}", "1"},
		{"#{getLatestStudAddress.authCredentials.requiresAuth}", "true"},
		{"#{getLatestStudAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getLatestStudAddress_WSD"},
		{"#{getLatestStudAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLatestStudAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private java.lang.String stud_ref_no;
	private java.lang.String premiseUpdateDeps;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.GetSAG getSAG = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.SetSAG setSAG = null;
	private static final String[][] GETSAG_PROPERTY_BINDINGS = new String[][] {
		{"#{getSAG.authCredentials.authenticationMethod}", "1"},
		{"#{getSAG.authCredentials.requiresAuth}", "true"},
		{"#{getSAG.parameters.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}"},
		{"#{getSAG.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:getSAG_WSD"},
		{"#{getSAG.autoRefresh}", "false"},
	};
	private static final String[][] SETSAG_PROPERTY_BINDINGS = new String[][] {
		{"#{setSAG.authCredentials.authenticationMethod}", "1"},
		{"#{setSAG.authCredentials.requiresAuth}", "true"},
		{"#{setSAG.parameters.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.studSessionId}"},
		{"#{setSAG.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.SuppGrants.WSD:setSAG_WSD"},
		{"#{setSAG.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setSAG.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setSAG.autoRefresh}", "false"},
		{"#{setSAG.parameters.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setSAG.parameters.summerAccomGrant.accommodationInformal}", "#{SupplementaryGrantsDefaultviewView.getSAG.output.result.accommodationInformal}"},
		{"#{setSAG.parameters.summerAccomGrant.accommodationFormal}", "#{SupplementaryGrantsDefaultviewView.getSAG.output.result.accommodationFormal}"},
	};
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.GetSAG getGetSAG()  {
		if (getSAG == null) {
		    getSAG = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.GetSAG)resolveExpression("#{GetSAG}");
		}
	
	    resolveDataBinding(GETSAG_PROPERTY_BINDINGS, getSAG, "getSAG", false, false);
		return getSAG;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.SetSAG getSetSAG()  {
		if (setSAG == null) {
		    setSAG = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.SetSAG)resolveExpression("#{SetSAG}");
		}
	
	    resolveDataBinding(SETSAG_PROPERTY_BINDINGS, setSAG, "setSAG", false, false);
		return setSAG;
	}
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.refreshDDServices();
			this.resetBeans();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.supplementarygrants.SupplementaryGrants getSupplementaryGrants() {
		if (supplementaryGrants == null) {
			supplementaryGrants = (com.webmethods.caf.supplementarygrants.SupplementaryGrants) resolveExpression("#{SupplementaryGrants}");
		}
		return supplementaryGrants;
	}

	public java.lang.String getAmendedDependantsOriginalRelationshipType() {

		return amendedDependantsOriginalRelationshipType;
	}

	public void setAmendedDependantsOriginalRelationshipType(java.lang.String amendedDependantsOriginalRelationshipType) {
		this.amendedDependantsOriginalRelationshipType = amendedDependantsOriginalRelationshipType;
	}

	public java.lang.String getStudSessionId() {

		return studSessionId;
	}

	public void setStudSessionId(java.lang.String studSessionId) {
		this.studSessionId = studSessionId;
	}



	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.Boolean getDependantsPresent() {

		return dependantsPresent;
	}

	public void setDependantsPresent(java.lang.Boolean dependantsPresent) {
		this.dependantsPresent = dependantsPresent;
	}

	public com.webmethods.caf.supplementarygrants.SelectedDependant getSelectedDependant() {
		if (selectedDependant == null) {
			selectedDependant = (com.webmethods.caf.supplementarygrants.SelectedDependant) resolveExpression("#{SelectedDependant}");
		}

		resolveDataBinding(SELECTEDDEPENDANT_PROPERTY_BINDINGS, selectedDependant, "selectedDependant", false, false);
		return selectedDependant;
	}

	public com.webmethods.caf.supplementarygrants.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.supplementarygrants.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.supplementarygrants.SpouseDetails getSpouseDetails() {
		if (spouseDetails == null) {
			spouseDetails = (com.webmethods.caf.supplementarygrants.SpouseDetails) resolveExpression("#{SpouseDetails}");
		}

		resolveDataBinding(SPOUSEDETAILS_PROPERTY_BINDINGS, spouseDetails, "spouseDetails", false, false);
		return spouseDetails;
	}

	public com.webmethods.caf.supplementarygrants.ActionPerformed getActionPerformed() {
		if (actionPerformed == null) {
			actionPerformed = (com.webmethods.caf.supplementarygrants.ActionPerformed) resolveExpression("#{ActionPerformed}");
		}

		resolveDataBinding(ACTIONPERFORMED_PROPERTY_BINDINGS, actionPerformed, "actionPerformed", false, false);
		return actionPerformed;
	}

	public com.webmethods.caf.supplementarygrants.DuplicateDetails getDuplicateDetails() {
		if (duplicateDetails == null) {
			duplicateDetails = (com.webmethods.caf.supplementarygrants.DuplicateDetails) resolveExpression("#{DuplicateDetails}");
		}

		resolveDataBinding(DUPLICATEDETAILS_PROPERTY_BINDINGS, duplicateDetails, "duplicateDetails", false, false);
		return duplicateDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.GetMenuInfo_WSC getGetSupGrantsMenuInfo() {
		if (getSupGrantsMenuInfo == null) {
			getSupGrantsMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.GetMenuInfo_WSC) resolveExpression(
					"#{GetSupGrantsMenuInfo}");
		}

		resolveDataBinding(GETSUPGRANTSMENUINFO_PROPERTY_BINDINGS, getSupGrantsMenuInfo, "getSupGrantsMenuInfo", false, false);
		return getSupGrantsMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.GetLPCG_WSC getGetLPCG() {
		if (getLPCG == null) {
			getLPCG = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.GetLPCG_WSC) resolveExpression("#{GetLPCG}");
		}

		resolveDataBinding(GETLPCG_PROPERTY_BINDINGS, getLPCG, "getLPCG", false, false);
		return getLPCG;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.SetLPCG_WSC getSetLPCG() {
		if (setLPCG == null) {
			setLPCG = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.SetLPCG_WSC) resolveExpression("#{SetLPCG}");
		}

		resolveDataBinding(SETLPCG_PROPERTY_BINDINGS, setLPCG, "setLPCG", false, false);
		return setLPCG;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.GetDependants_WSC getGetDependants() {
		if (getDependants == null) {
			getDependants = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.GetDependants_WSC) resolveExpression("#{GetDependants}");
		}

		resolveDataBinding(GETDEPENDANTS_PROPERTY_BINDINGS, getDependants, "getDependants", false, false);
		return getDependants;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.adddependants_wsd.AddDependants_WSC getAddDependants() {
		if (addDependants == null) {
			addDependants = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.adddependants_wsd.AddDependants_WSC) resolveExpression("#{AddDependants}");
		}

		resolveDataBinding(ADDDEPENDANTS_PROPERTY_BINDINGS, addDependants, "addDependants", false, false);
		return addDependants;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setdependants_wsd.SetDependants_WSC getSetDependants() {
		if (setDependants == null) {
			setDependants = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setdependants_wsd.SetDependants_WSC) resolveExpression("#{SetDependants}");
		}

		resolveDataBinding(SETDEPENDANTS_PROPERTY_BINDINGS, setDependants, "setDependants", false, false);
		return setDependants;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.deletedependants_wsd.DeleteDependants_WSC getDeleteDependants() {
		if (deleteDependants == null) {
			deleteDependants = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.deletedependants_wsd.DeleteDependants_WSC) resolveExpression("#{DeleteDependants}");
		}

		resolveDataBinding(DELETEDEPENDANTS_PROPERTY_BINDINGS, deleteDependants, "deleteDependants", false, false);
		return deleteDependants;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.validatedependant_wsd.ValidateDependant_WSC getValidateDependant() {
		if (validateDependant == null) {
			validateDependant = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.validatedependant_wsd.ValidateDependant_WSC) resolveExpression(
					"#{ValidateDependant}");
		}

		resolveDataBinding(VALIDATEDEPENDANT_PROPERTY_BINDINGS, validateDependant, "validateDependant", false, false);
		return validateDependant;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.CheckDupDep_WSC getCheckDupDep() {
		if (checkDupDep == null) {
			checkDupDep = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.CheckDupDep_WSC) resolveExpression("#{CheckDupDep}");
		}

		resolveDataBinding(CHECKDUPDEP_PROPERTY_BINDINGS, checkDupDep, "checkDupDep", false, false);
		return checkDupDep;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.CheckDupSpouse_WSC getCheckDupSpouse() {
		if (checkDupSpouse == null) {
			checkDupSpouse = (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.CheckDupSpouse_WSC) resolveExpression("#{CheckDupSpouse}");
		}

		resolveDataBinding(CHECKDUPSPOUSE_PROPERTY_BINDINGS, checkDupSpouse, "checkDupSpouse", false, false);
		return checkDupSpouse;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC getFirstLineAddressWrapper()  {
		if (firstLineAddressWrapper == null) {
		    firstLineAddressWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC)resolveExpression("#{FirstLineAddressWrapper}");
		}
	
	    resolveDataBinding(FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS, firstLineAddressWrapper, "firstLineAddressWrapper", false, false);
		return firstLineAddressWrapper;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC getAddressLookupWrapper()  {
		if (addressLookupWrapper == null) {
		    addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC)resolveExpression("#{AddressLookupWrapper}");
		}
	
	    resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}	

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDependantsRelationshipDDProvider() {
		if (dependantsRelationshipDDProvider == null) {
			dependantsRelationshipDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression(
					"#{DependantsRelationshipDDProvider}");
		}

		resolveDataBinding(DEPENDANTSRELATIONSHIPDDPROVIDER_PROPERTY_BINDINGS, dependantsRelationshipDDProvider, "dependantsRelationshipDDProvider", false, false);
		return dependantsRelationshipDDProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getDependantsProvider() {
		if (dependantsProvider == null) {
			dependantsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{DependantsProvider}");
		}

		resolveDataBinding(DEPENDANTSPROVIDER_PROPERTY_BINDINGS, dependantsProvider, "dependantsProvider", false, false);
		return dependantsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidentialPremisesProvider()  {
		if (residentialPremisesProvider == null) {
		    residentialPremisesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ResidentialPremisesProvider}");
		}
	
	    resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}	
	
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.GetLatestStudAddress_WSC getGetLatestStudAddress()  {
		if (getLatestStudAddress == null) {
		    getLatestStudAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.GetLatestStudAddress_WSC)resolveExpression("#{GetLatestStudAddress}");
		}
	
	    resolveDataBinding(GETLATESTSTUDADDRESS_PROPERTY_BINDINGS, getLatestStudAddress, "getLatestStudAddress", false, false);
		return getLatestStudAddress;
	}


	public String updateLPCG() {
		this.getSetLPCG().refresh();
		this.getGetLPCG().refresh();

		return null;
	}
	
	public String updateSAG() {
		this.getSetSAG().refresh();
		this.getGetSAG().refresh();
		
		return null;
	}

	public String requestAddDependant() {
		this.resetBeans();
		this.getAddDependants().getParameters().getAddDependants().setForename_in("");
		this.getAddDependants().getParameters().getAddDependants().setSurname_in("");
		this.getAddDependants().getParameters().getAddDependants().setDob_in(null);
		this.getAddDependants().getParameters().getAddDependants().setRelationship_in("");
		this.getAddDependants().getParameters().getAddDependants().setStart_date_in(null);
		this.getAddDependants().getParameters().getAddDependants().setEnd_date_in(null);
		this.getAddDependants().getParameters().getAddDependants().setIncome_in("0.00");
		this.getAddDependants().getParameters().getAddDependants().setEmail_addr_in("");
		this.getAddDependants().getParameters().getAddDependants().setPost_code_in("");
		this.getAddDependants().getParameters().getAddDependants().setHouse_no_name_in("");
		this.getAddDependants().getParameters().getAddDependants().setAddr_l1_in("");
		this.getAddDependants().getParameters().getAddDependants().setAddr_l2_in("");
		this.getAddDependants().getParameters().getAddDependants().setAddr_l3_in("");
		this.getAddDependants().getParameters().getAddDependants().setAddr_l4_in("");
		

		return null;
	}

	public String addDependant() {
		
		this.getActionPerformed().setAction(ActionPerformed.Action.ADD);
		boolean isNewDependantValid = false;
		
		this.validateNewDependant();
		if (this.getValidateDependant().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateDependant().getResult().getIsValid()) {

				isNewDependantValid = true;

				if (this.getAddDependants().getParameters().getAddDependants().getRelationship_in().equalsIgnoreCase("48")) {
					isNewDependantValid = checkDuplicateSpouseNewDependant(isNewDependantValid);
				}

				if (isNewDependantValid) {
					isNewDependantValid = checkDuplicateDependantNewDependant(isNewDependantValid);
				}
			} else {
				isNewDependantValid = false;
			}
			if (isNewDependantValid) {
				
				this.getAddDependants().refresh();
				
				this.getGetDependants().refresh();
			}
		}

		return null;
	}

	public String requestUpdateDependant() {
		this.resetBeans();
		this.setAmendedDependantsOriginalRelationshipType(this.getSelectedDependant().getRelationship());
		this.getSetDependants().getParameters().getSetDependants().setSTD_ID(this.getSelectedDependant().getStd_id());
		this.getSetDependants().getParameters().getSetDependants().setFORENAME(this.getSelectedDependant().getForename());
		this.getSetDependants().getParameters().getSetDependants().setSURNAME(this.getSelectedDependant().getSurname());
		this.getSetDependants().getParameters().getSetDependants().setDOB(this.getSelectedDependant().getDob());
		this.getSetDependants().getParameters().getSetDependants().setRELATIONSHIP(this.getSelectedDependant().getRelationship());
		this.getSetDependants().getParameters().getSetDependants().setSTART_DATE(this.getSelectedDependant().getStart_date());
		this.getSetDependants().getParameters().getSetDependants().setEND_DATE(this.getSelectedDependant().getEnd_date());
		this.getSetDependants().getParameters().getSetDependants().setINCOME(this.getSelectedDependant().getIncome());
		this.getSetDependants().getParameters().getSetDependants().setEMAIL_ADDR(this.getSelectedDependant().getEmailAddr());
		this.getSetDependants().getParameters().getSetDependants().setHOUSE_NO_NAME(this.getSelectedDependant().getHouseNoName());
		this.getSetDependants().getParameters().getSetDependants().setADDR_L1(this.getSelectedDependant().getAddrL1());
		this.getSetDependants().getParameters().getSetDependants().setADDR_L2(this.getSelectedDependant().getAddrL2());
		this.getSetDependants().getParameters().getSetDependants().setADDR_L3(this.getSelectedDependant().getAddrL3());
		this.getSetDependants().getParameters().getSetDependants().setADDR_L4(this.getSelectedDependant().getAddrL4());
		this.getSetDependants().getParameters().getSetDependants().setPOST_CODE(this.getSelectedDependant().getPostcode());		

		return null;
	}

	public String updateDependant() {
		this.getActionPerformed().setAction(ActionPerformed.Action.EDIT);
		boolean isExistingDependantValid = false;
		this.validateExistingDependant();
		if (this.getValidateDependant().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateDependant().getResult().getIsValid()) {
				isExistingDependantValid = true;
				if ((!this.getAmendedDependantsOriginalRelationshipType().equalsIgnoreCase("48"))
						&& this.getSetDependants().getParameters().getSetDependants().getRELATIONSHIP().equalsIgnoreCase("48")) {
					isExistingDependantValid = checkDuplicateSpouseExistingDependant(isExistingDependantValid);
				}
				if (isExistingDependantValid) {
					isExistingDependantValid = checkDuplicateDependantExistingDependant(isExistingDependantValid);
				}
			} else {
				isExistingDependantValid = false;
			}
			if (isExistingDependantValid) {
				this.getSetDependants().refresh();
				this.getGetDependants().refresh();
				this.getSelectedDependant().release();
			}
		}

		return null;
	}

	public String requestDeleteDependant() {
		this.getActionPerformed().release();
		this.getDeleteDependants().getParameters().getDeleteDependants().setStd_id_in(this.getSelectedDependant().getStd_id());

		return null;
	}

	public String deleteDependant() {
		this.getActionPerformed().setAction(ActionPerformed.Action.DELETE);
		this.getDeleteDependants().refresh();
		this.getGetDependants().refresh();

		return null;
	}

	public String confirmApplyDuplicateDependant() {
		if (this.getDuplicateDetails().getAction().equalsIgnoreCase("ADD")) {
			this.getAddDependants().refresh();
		} else if (this.getDuplicateDetails().getAction().equalsIgnoreCase("EDIT")) {
			this.getSetDependants().refresh();
		} else {
			this.createMessage("Supplementary Grants", "error", "There has been an error confirming duplicate dependant");
		}
		this.getGetDependants().refresh();
		this.resetBeans();

		return null;
	}

	public String cancelApplyDuplicateDependant() {
		this.resetBeans();

		return null;
	}

	public String clearValidationMessage() {
		this.getValidateDependant().getResult().setIsValid(true);
		this.getValidateDependant().getResult().setValidationMessages(null);
		return null;
	}

	public String clearSpouseDetails() {
		this.getSpouseDetails().release();
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		if (this.isNotAsyncCall()) {
			this.refreshServices();
		}
		this.checkForDependants();
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
		this.resetServiceErrors();
	}

	private boolean checkDuplicateDependantNewDependant(boolean isNewDependantValid) {
		this.getCheckDupDep().getParameters().getCheckDupDep().setForename_in(this.getAddDependants().getParameters().getAddDependants().getForename_in());
		this.getCheckDupDep().getParameters().getCheckDupDep().setSurname_in(this.getAddDependants().getParameters().getAddDependants().getSurname_in());
		this.getCheckDupDep().getParameters().getCheckDupDep().setStud_dep_id_in("0");
		this.getCheckDupDep().refresh();
		if (Integer.parseInt(this.getCheckDupDep().getResult().getDup_count()) > 0) {
			isNewDependantValid = false;
			this.getDuplicateDetails().setAction("ADD");
			this.getDuplicateDetails().setDuplicateExists(true);
		} else {
			isNewDependantValid = true;
		}
		return isNewDependantValid;
	}

	private boolean checkDuplicateSpouseNewDependant(boolean isNewDependantValid) {
		// Check if spouse dependent already exists
		this.getCheckDupSpouse().refresh();
		if (Integer.parseInt(this.getCheckDupSpouse().getResult().getCountDuplicateSpouse()) > 0) {
			isNewDependantValid = false;
			this.getSpouseDetails().setAction("ADD");
			this.getSpouseDetails().setSpouseExists(true);
		} else {
			isNewDependantValid = true;
		}

		return isNewDependantValid;
	}

	private boolean checkDuplicateDependantExistingDependant(boolean isExistingDependantValid) {

		this.getCheckDupDep().getParameters().getCheckDupDep().setForename_in(this.getSetDependants().getParameters().getSetDependants().getFORENAME());
		this.getCheckDupDep().getParameters().getCheckDupDep().setSurname_in(this.getSetDependants().getParameters().getSetDependants().getSURNAME());
		this.getCheckDupDep().getParameters().getCheckDupDep().setStud_dep_id_in(this.getSetDependants().getParameters().getSetDependants().getSTD_ID());
		this.getCheckDupDep().refresh();

		if (Integer.parseInt(this.getCheckDupDep().getResult().getDup_count()) > 0) {
			isExistingDependantValid = false;
			this.getDuplicateDetails().setAction("EDIT");
			this.getDuplicateDetails().setDuplicateExists(true);
		} else {
			isExistingDependantValid = true;
		}
		return isExistingDependantValid;
	}

	private boolean checkDuplicateSpouseExistingDependant(boolean isExistingDependantValid) {
		// Check if spouse dependant already exists
		this.getCheckDupSpouse().refresh();
		if (Integer.parseInt(this.getCheckDupSpouse().getResult().getCountDuplicateSpouse()) > 0) {
			isExistingDependantValid = false;
			this.getSpouseDetails().setAction("EDIT");
			this.getSpouseDetails().setSpouseExists(true);
		} else {
			isExistingDependantValid = true;
		}

		return isExistingDependantValid;
	}

	private void validateNewDependant() {
			
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setForename(this.getAddDependants().getParameters().getAddDependants().getForename_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setSurname(this.getAddDependants().getParameters().getAddDependants().getSurname_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setDob(this.getAddDependants().getParameters().getAddDependants().getDob_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setStart_date(this.getAddDependants().getParameters().getAddDependants().getStart_date_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setEnd_date(this.getAddDependants().getParameters().getAddDependants().getEnd_date_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setIncome(this.getAddDependants().getParameters().getAddDependants().getIncome_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setRelationshipId(this.getAddDependants().getParameters().getAddDependants().getRelationship_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setHouse_no_name(this.getAddDependants().getParameters().getAddDependants().getHouse_no_name_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setAddr_l1(this.getAddDependants().getParameters().getAddDependants().getAddr_l1_in());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setAddr_l2(this.getAddDependants().getParameters().getAddDependants().getAddr_l2_in());
		
		this.getValidateDependant().refresh();
	}

	private void validateExistingDependant() {
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setForename(this.getSetDependants().getParameters().getSetDependants().getFORENAME());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setSurname(this.getSetDependants().getParameters().getSetDependants().getSURNAME());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setDob(this.getSetDependants().getParameters().getSetDependants().getDOB());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setStart_date(this.getSetDependants().getParameters().getSetDependants().getSTART_DATE());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setEnd_date(this.getSetDependants().getParameters().getSetDependants().getEND_DATE());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setIncome(this.getSetDependants().getParameters().getSetDependants().getINCOME());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setRelationshipId(this.getSetDependants().getParameters().getSetDependants().getRELATIONSHIP());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setHouse_no_name(this.getSetDependants().getParameters().getSetDependants().getHOUSE_NO_NAME());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setAddr_l1(this.getSetDependants().getParameters().getSetDependants().getADDR_L1());
		this.getValidateDependant().getParameters().getValidateDependant().getDependant().setAddr_l2(this.getSetDependants().getParameters().getSetDependants().getADDR_L2());
		
		this.getValidateDependant().refresh();
	}

	private void checkForDependants() {
		if (this.getGetDependants().getResult() != null && this.getGetDependants().getResult().getDepOutput() != null
				&& this.getGetDependants().getResult().getDepOutput().getDependants() != null) {
			if (this.getGetDependants().getResult() != null && this.getGetDependants().getResult().getDepOutput() != null
					&& this.getGetDependants().getResult().getDepOutput().getDependants() != null && this.getGetDependants().getResult().getDepOutput().getDependants()[0] != null
					&& this.getGetDependants().getResult().getDepOutput().getDependants()[0].getStd_id() != null) {
				if (this.getGetDependants().getResult().getDepOutput().getDependants()[0].getStd_id().length() > 0) {
					this.setDependantsPresent(true);
				} else {
					this.setDependantsPresent(false);
				}
			} else {
				this.setDependantsPresent(false);
			}
		} else {
			this.setDependantsPresent(false);
		}
	}

	private void refreshServices() {
		this.getGetDependants().refresh();
		this.getGetLPCG().refresh();
		this.getGetSAG().refresh();
	}

	private void refreshDDServices() {
		this.getGetSupGrantsMenuInfo().refresh();
	}

	private void resetBeans() {
		this.getActionPerformed().release();
		this.getDuplicateDetails().release();
	}

	private void resetServiceErrors() {
		this.getGetSupGrantsMenuInfo().getResult().setError_boolean("false");
		this.getGetSupGrantsMenuInfo().getResult().setError_text("");
		this.getGetLPCG().getResult().setError_boolean("false");
		this.getGetLPCG().getResult().setError_text("");
		this.getSetLPCG().getResult().setError_boolean("false");
		this.getSetLPCG().getResult().setError_text("");
		this.getGetDependants().getResult().setError_boolean("false");
		this.getGetDependants().getResult().setError_text("");
		this.getAddDependants().getResult().setError_boolean("false");
		this.getAddDependants().getResult().setError_text("");
		this.getSetDependants().getResult().setError_boolean("false");
		this.getSetDependants().getResult().setError_text("");
		this.getDeleteDependants().getResult().setError_boolean("false");
		this.getDeleteDependants().getResult().setError_text("");
		this.getCheckDupDep().getResult().setError_boolean("false");
		this.getCheckDupDep().getResult().setError_text("");
		this.getCheckDupSpouse().getResult().setError_boolean("false");
		this.getCheckDupSpouse().getResult().setError_text("");
	}

	private void updateVariables() {
		try {
			this.setStudSessionId(this.getSupplementaryGrants().getStud_session_id());
			this.setStud_ref_no(this.getSupplementaryGrants().getStud_ref_no());

		} catch (Exception e) {
			log(e);
		}
	}

	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}

	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	/**
	 * Action Event Handler for the control with id='getAddressButton'
	 */
	public String getAddressButton() {
		
		String postcode = "";
		
	    postcode = this.getAddDependants().getParameters().getAddDependants().getPost_code_in();
	    this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(postcode);
	    this.getFirstLineAddressWrapper().refresh();
	    return null;
	}
	
	public String getUpdateAddressButton() {
		
		String postcode = "";
		
	    postcode = this.getSetDependants().getParameters().getSetDependants().getPOST_CODE();
	    this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(postcode);
	    this.getFirstLineAddressWrapper().refresh();
		return null;
	}

	public String fetchCompleteAddress() {
		
		String postcode = "";
		String premise = "";
		postcode = this.getAddDependants().getParameters().getAddDependants().getPost_code_in();
		premise = this.getSelectedPremise();
		
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(premise);
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(postcode);
		this.getAddressLookupWrapper().refresh();
		
		String tmpAddrL1 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine1();
		String tmpAddrL2 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine2();
		String tmpAddrL3 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine3();
		String tmpAddrL4 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine4();
		
		this.getAddDependants().getParameters().getAddDependants().setHouse_no_name_in(tmpAddrL1);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l1_in(tmpAddrL2);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l2_in(tmpAddrL3);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l3_in(tmpAddrL4);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l4_in("");
	    
	    return null;
	    
	}
	
	public String fectchUpdateCompleteAddr() {

		String postcode = "";
		String premise = "";
		postcode = this.getSetDependants().getParameters().getSetDependants().getPOST_CODE();
		premise = this.getPremiseUpdateDeps();
		
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(premise);
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(postcode);
		this.getAddressLookupWrapper().refresh();
		
		String tmpAddrL1 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine1();
		String tmpAddrL2 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine2();
		String tmpAddrL3 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine3();
		String tmpAddrL4 = this.getAddressLookupWrapper().getResult().getAddress().getAddressLine4();
		
		this.getSetDependants().getParameters().getSetDependants().setHOUSE_NO_NAME(tmpAddrL1);
		this.getSetDependants().getParameters().getSetDependants().setADDR_L1(tmpAddrL2);
		this.getSetDependants().getParameters().getSetDependants().setADDR_L2(tmpAddrL3);
		this.getSetDependants().getParameters().getSetDependants().setADDR_L3(tmpAddrL4);
		this.getSetDependants().getParameters().getSetDependants().setADDR_L4("");
		
		return null;
	}

	public java.lang.String getSelectedPremise()  {
		
		return selectedPremise;
	}

	public void setSelectedPremise(java.lang.String selectedPremise)  {
		this.selectedPremise = selectedPremise;
	}
	
	public java.lang.String getStud_ref_no()  {
		
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getPremiseUpdateDeps()  {
		
		return premiseUpdateDeps;
	}

	public void setPremiseUpdateDeps(java.lang.String premiseUpdateDeps)  {
		this.premiseUpdateDeps = premiseUpdateDeps;
	}



	public String copyAddress() {
	    
	    String studRefNo;
	    studRefNo = this.getStud_ref_no();
	    	         
	    this.getGetLatestStudAddress().getParameters().setStud_ref_no_in(studRefNo);
	    this.getGetLatestStudAddress().refresh();
	    
	    String tmpPostcode = this.getGetLatestStudAddress().getOutput().getResult().getPOST_CODE();
	    String homeNameNum = this.getGetLatestStudAddress().getOutput().getResult().getHOUSE_NO_NAME();
	    String AddrL1 = this.getGetLatestStudAddress().getOutput().getResult().getADDR_L1();
	    String AddrL2 = this.getGetLatestStudAddress().getOutput().getResult().getADDR_L2();
	    String AddrL3 = this.getGetLatestStudAddress().getOutput().getResult().getADDR_L3();
	    String AddrL4 = this.getGetLatestStudAddress().getOutput().getResult().getADDR_L4();
	    
	    this.getAddDependants().getParameters().getAddDependants().setPost_code_in(tmpPostcode);
	    this.getAddDependants().getParameters().getAddDependants().setHouse_no_name_in(homeNameNum);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l1_in(AddrL1);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l2_in(AddrL2);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l3_in(AddrL3);
		this.getAddDependants().getParameters().getAddDependants().setAddr_l4_in(AddrL4);
		   
		return null;
	}

	

	public String copyAddressUpdateDeps() {
		
	    String studRefNo;
	    studRefNo = this.getStud_ref_no();
	    this.getGetLatestStudAddress().getParameters().setStud_ref_no_in(studRefNo);
	    this.getGetLatestStudAddress().refresh();    
    
	    this.getSetDependants().getParameters().getSetDependants().setPOST_CODE(this.getGetLatestStudAddress().getOutput().getResult().getPOST_CODE());
	    this.getSetDependants().getParameters().getSetDependants().setHOUSE_NO_NAME(this.getGetLatestStudAddress().getOutput().getResult().getHOUSE_NO_NAME());
	    this.getSetDependants().getParameters().getSetDependants().setADDR_L1(this.getGetLatestStudAddress().getOutput().getResult().getADDR_L1());
	    this.getSetDependants().getParameters().getSetDependants().setADDR_L2(this.getGetLatestStudAddress().getOutput().getResult().getADDR_L2());
	    this.getSetDependants().getParameters().getSetDependants().setADDR_L3(this.getGetLatestStudAddress().getOutput().getResult().getADDR_L3());
	    this.getSetDependants().getParameters().getSetDependants().setADDR_L4(this.getGetLatestStudAddress().getOutput().getResult().getADDR_L4());

		return null;
	}






}