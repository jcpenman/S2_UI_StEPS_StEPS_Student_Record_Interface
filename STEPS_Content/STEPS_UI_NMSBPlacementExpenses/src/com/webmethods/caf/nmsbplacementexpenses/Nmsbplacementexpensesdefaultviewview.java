package com.webmethods.caf.nmsbplacementexpenses;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class Nmsbplacementexpensesdefaultviewview extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.nmsbplacementexpenses.Nmsbplacementexpenses nmsbplacementexpenses = null;
	private java.lang.String stud_ref_no;
	private java.lang.String stud_session_id;
	private java.lang.String stud_crse_year_id;
	private java.lang.String today;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.nmsbplacementexpenses.ClientSideError clientSideError = null;
	private java.lang.Boolean expensesPresent;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.GetExp_WSC getPlacementExp = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.AddExp_WSC addPlacementExp = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.removeplacementexp_wsd.RemExp_WSC removePlacementExpense = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getnmsbdebt_wsd.GetNMSBDebt_WSC getNMSBDebt = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider placementExpProvider = null;
	private static final String[][] CREATEPLACEMENTEXP_PROPERTY_BINDINGS = new String[][] { { "#{Nmsbplacementexpensesdefaultviewview.addPlacementExp.refresh}", null },
			{ "#{Nmsbplacementexpensesdefaultviewview.getPlacementExp.refresh}", null }, };
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] PLACEMENTEXPPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{PlacementExpProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.placementExp" },
			{ "#{PlacementExpProvider.rowVariable}", "placementExpOutput" }, { "#{PlacementExpProvider.rowIdBinding}", "#{placementExpOutput.award_instalment_id}" },
			{ "#{PlacementExpProvider.array}", "#{Nmsbplacementexpensesdefaultviewview.getPlacementExp.result.placementExpOutput.placementExpOutput}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" }, { "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" }, };
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudCrseYearPkeys.autoRefresh}", "false" },
			{ "#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{Nmsbplacementexpensesdefaultviewview.stud_crse_year_id}" },
			{ "#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD" },
			{ "#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETPLACEMENTEXP_PROPERTY_BINDINGS = new String[][] { { "#{getPlacementExp.authCredentials.requiresAuth}", "true" },
			{ "#{getPlacementExp.parameters.getPlacementExp.stud_crse_year_id_in}", "#{Nmsbplacementexpensesdefaultviewview.stud_crse_year_id}" },
			{ "#{getPlacementExp.autoRefresh}", "false" }, { "#{getPlacementExp.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getPlacementExp.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getPlacementExp.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.NMSBPlacementExp.WSD:getPlacementExp_WSD" }, };
	private static final String[][] GETNMSBDEBT_PROPERTY_BINDINGS = new String[][] { { "#{getNMSBDebt.authCredentials.requiresAuth}", "true" },
			{ "#{getNMSBDebt.parameters.getNMSBDebt.stud_ref_no}", "#{Nmsbplacementexpensesdefaultviewview.stud_ref_no}" }, { "#{getNMSBDebt.autoRefresh}", "false" },
			{ "#{getNMSBDebt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.NMSBPlacementExp.WSD:getNMSBDebt_WSD" },
			{ "#{getNMSBDebt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getNMSBDebt.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] ADDPLACEMENTEXP_PROPERTY_BINDINGS = new String[][] { { "#{addPlacementExp.authCredentials.requiresAuth}", "true" },
			{ "#{addPlacementExp.autoRefresh}", "false" },
			{ "#{addPlacementExp.parameters.addPlacementExp.stud_ref_no_in}", "#{Nmsbplacementexpensesdefaultviewview.stud_ref_no}" },
			{ "#{addPlacementExp.parameters.addPlacementExp.stud_session_id_in}", "#{Nmsbplacementexpensesdefaultviewview.stud_session_id}" },
			{ "#{addPlacementExp.parameters.addPlacementExp.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{addPlacementExp.parameters.addPlacementExp.stud_crse_year_id_in}", "#{Nmsbplacementexpensesdefaultviewview.stud_crse_year_id}" },
			{ "#{addPlacementExp.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{addPlacementExp.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addPlacementExp.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.NMSBPlacementExp.WSD:addPlacementExp_WSD" }, };
	private static final String[][] REMOVEPLACEMENTEXPENSE_PROPERTY_BINDINGS = new String[][] { { "#{removePlacementExpense.authCredentials.requiresAuth}", "true" },
			{ "#{removePlacementExpense.autoRefresh}", "false" },
			{ "#{removePlacementExpense.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.NMSBPlacementExp.WSD:removePlacementExp_WSD" },
			{ "#{removePlacementExpense.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{removePlacementExpense.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

	/***********************************************************************************************************************************************
	 * private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] { }; 
	 * private static final String[][] REQUESTREMOVEPLACEMENTEXPENSE_PROPERTY_BINDINGS = new String[][] { };
	 * 
	 */

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			Date todaysDate = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			this.setToday(formatter.format(todaysDate));
			this.setExpensesPresent(false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.nmsbplacementexpenses.Nmsbplacementexpenses getNmsbplacementexpenses() {
		if (nmsbplacementexpenses == null) {
			nmsbplacementexpenses = (com.webmethods.caf.nmsbplacementexpenses.Nmsbplacementexpenses) resolveExpression("#{Nmsbplacementexpenses}");
		}
		return nmsbplacementexpenses;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.String getToday() {

		return today;
	}

	public void setToday(java.lang.String today) {
		this.today = today;
	}

	public java.lang.String getStud_ref_no() {

		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getStud_session_id() {

		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public java.lang.Boolean getExpensesPresent() {

		return expensesPresent;
	}

	public void setExpensesPresent(java.lang.Boolean expensesPresent) {
		this.expensesPresent = expensesPresent;
	}

	public com.webmethods.caf.nmsbplacementexpenses.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.nmsbplacementexpenses.ClientSideError) resolveExpression("#{clientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getGetStudCrseYearPkeys() {
		if (getStudCrseYearPkeys == null) {
			getStudCrseYearPkeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC) resolveExpression(
					"#{GetStudCrseYearPkeys}");
		}

		resolveDataBinding(GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS, getStudCrseYearPkeys, "getStudCrseYearPkeys", false, false);
		return getStudCrseYearPkeys;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.GetExp_WSC getGetPlacementExp() {
		if (getPlacementExp == null) {
			getPlacementExp = (com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.GetExp_WSC) resolveExpression("#{GetPlacementExp}");
		}

		resolveDataBinding(GETPLACEMENTEXP_PROPERTY_BINDINGS, getPlacementExp, "getPlacementExp", false, false);
		return getPlacementExp;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getnmsbdebt_wsd.GetNMSBDebt_WSC getGetNMSBDebt() {
		if (getNMSBDebt == null) {
			getNMSBDebt = (com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getnmsbdebt_wsd.GetNMSBDebt_WSC) resolveExpression("#{GetNMSBDebt}");
		}

		resolveDataBinding(GETNMSBDEBT_PROPERTY_BINDINGS, getNMSBDebt, "getNMSBDebt", false, false);
		return getNMSBDebt;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.AddExp_WSC getAddPlacementExp() {
		if (addPlacementExp == null) {
			addPlacementExp = (com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.AddExp_WSC) resolveExpression("#{AddPlacementExp}");
		}

		resolveDataBinding(ADDPLACEMENTEXP_PROPERTY_BINDINGS, addPlacementExp, "addPlacementExp", false, false);
		return addPlacementExp;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.removeplacementexp_wsd.RemExp_WSC getRemovePlacementExpense() {
		if (removePlacementExpense == null) {
			removePlacementExpense = (com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.removeplacementexp_wsd.RemExp_WSC) resolveExpression(
					"#{RemovePlacementExpense}");
		}

		resolveDataBinding(REMOVEPLACEMENTEXPENSE_PROPERTY_BINDINGS, removePlacementExpense, "removePlacementExpense", false, false);
		return removePlacementExpense;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPlacementExpProvider() {
		if (placementExpProvider == null) {
			placementExpProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{PlacementExpProvider}");
		}

		resolveDataBinding(PLACEMENTEXPPROVIDER_PROPERTY_BINDINGS, placementExpProvider, "placementExpProvider", false, false);
		return placementExpProvider;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;

	}

	public String createPlacementExp() {
		resolveDataBinding(CREATEPLACEMENTEXP_PROPERTY_BINDINGS, this, "createPlacementExp.this", true, false);
		return null;
	}

	public String requestRemovePlacementExpense() {
		String awardInstalmentId = this.getAwardInstalmentId();
		this.getRemovePlacementExpense().getParameters().getRemovePlacementExpense().setAward_instalment_id_in(awardInstalmentId);

		return null;
	}

	public String removePlacementExpense() {
		this.getRemovePlacementExpense().refresh();
		this.getRemovePlacementExpense().getParameters().getRemovePlacementExpense().setAward_instalment_id_in("");
		this.getGetPlacementExp().refresh();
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
			this.setStud_crse_year_id(this.getNmsbplacementexpenses().getStud_crse_year_id());
			this.getGetStudCrseYearPkeys().refresh();
			this.setStud_ref_no(this.getGetStudCrseYearPkeys().getResult().getStud_ref_no());
			this.setStud_session_id(this.getGetStudCrseYearPkeys().getResult().getStud_session_id());
		} catch (Exception e) {
			log(e);
		}
		if (this.isNotAsyncCall()) {
			this.getGetPlacementExp().refresh();
			this.getGetNMSBDebt().refresh();

		}
		this.checkForExpenses();
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.getGetPlacementExp().getResult().setError_text(null);
		this.getAddPlacementExp().getResult().setError_text(null);
		this.getRemovePlacementExpense().getResult().setError_text("");
		this.setIsClientSideMessageRequested(false);
	}

	private void checkForExpenses() {
		com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.placementExpOutput peo = this.getGetPlacementExp().getResult()
				.getPlacementExpOutput();
		if (peo != null) {
			if (peo.getPlacementExpOutput()[0] != null && peo.getPlacementExpOutput()[0].getAward_instalment_id() != null) {
				if (peo.getPlacementExpOutput()[0].getAward_instalment_id().length() > 0) {
					this.setExpensesPresent(true);
				} else {
					this.setExpensesPresent(false);
				}
			} else {
				this.setExpensesPresent(false);
			}
		} else {
			this.setExpensesPresent(false);
		}
	}

	/**
	 * @return
	 */
	private String getAwardInstalmentId() {
		return PortalServlet.getCurrentRequest().getParameter("awardInstalmentId");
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
}