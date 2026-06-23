package com.webmethods.caf.edm;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.commons.collections.buffer.CircularFifoBuffer;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;

import com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmimages_wsd.EDMImage;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectorySession;

/**
 * @author Paddy
 *
 */

public class Edmdefaultviewview extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.edm.Edm edm = null;
	private java.lang.String stud_ref_no;
	private java.lang.String stud_session_id;
	private java.lang.String stud_crse_year_id;
	private com.webmethods.caf.edm.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.String requestRescanReason;
	private java.lang.String requestOriginalReason;
	private java.lang.String customClientScriptText;
	private java.lang.Boolean showEditDialog;
	private com.webmethods.caf.edm.SelectedEDMImage selectedEDMImage = null;
	private org.apache.commons.fileupload.FileItem attachFileItem = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC addDocEistream = null;
	private com.webmethods.caf.is.wsclient.steps_eistream.wsd.loadfile_wsd.LoadFile_WSC loadFile = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC getFileFromEistream = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.insertpicklist_wsd.InsertPickList_WSC insertPickList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.UpdateEDMImage_WSC updateEDMImage = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.setviewed_wsd.SetViewed_WSC setViewed = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.GetEDMConfigData_WSC getEDMConfigData = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.associateimage_wsd.AssociateImage_WSC associateImage = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmimages_wsd.GetEDMImages_WSC getEDMImages = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.GetDocType_WSC getDocType = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getAvailableSessions = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availableSessionsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider documentTypeProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	/*******************************************************************************************************************
	 * private static final String[][] UPDATEEDM_PROPERTY_BINDINGS = new String[][] {
	 * {"#{UpdateEDM.authCredentials.requiresAuth}", "true"}, }; private static final String[][]
	 * REQUESTRESCAN_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * REQUESTORIGINAL_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * ASSOCIATEDOCUMENT_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * VIEWFILE_PROPERTY_BINDINGS = new String[][] { }; private static final String[][] INSERTEDM_PROPERTY_BINDINGS =
	 * new String[][] { {"#{InsertEDM.authCredentials.requiresAuth}", "true"}, }; private static final String[][]
	 * ASSOCIATEGETFILEFROMEISTREAM_PROPERTY_BINDINGS = new String[][] {
	 * {"#{AssociateGetFileFromEistream.authCredentials.requiresAuth}", "true"}, }; private static final String[][]
	 * GETDOCTYPEFROMDOCNAME_PROPERTY_BINDINGS = new String[][] {
	 * {"#{GetDocTypeFromDocName.authCredentials.requiresAuth}", "true"}, }; private static final String[][]
	 * INSERTEDMIMAGE_PROPERTY_BINDINGS = new String[][] { {"#{InsertEDMImage.authCredentials.requiresAuth}", "true"},
	 * }; private static final String[][] UPDATEASSOCIATEPARAMETERS_PROPERTY_BINDINGS = new String[][] { }; private
	 * static final String[][] SENDREQUEST_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * EDITEDMIMAGE_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * REQUESTATTACHFILE_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * FILEITEM_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * ATTACHFILE_PROPERTY_BINDINGS = new String[][] { }; private static final String[][]
	 * EDMIMAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { {"#{edmImagesProvider.rowType}",
	 * "com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmimages_wsd.EDMImage"},
	 * {"#{edmImagesProvider.rowVariable}", "EDMImage"}, {"#{edmImagesProvider.rowIdBinding}", "#{EDMImage.unique_id}"},
	 * {"#{edmImagesProvider.array}", "#{Edmdefaultviewview.getEDMImages.result.EDMImages}"}, }; private static final
	 * String[][] EEDMIMAGELISTPROVIDER2_PROPERTY_BINDINGS = new String[][] { {"#{EeDMImageListProvider2.object}",
	 * "#{Edmdefaultviewview.eeDMImageList}"}, };
	 * 
	 * 
	 ********************************************************************************************************************/
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{availableSessionsProvider.rowVariable}", "availableSession" },
			{ "#{availableSessionsProvider.valueBinding}", "#{availableSession.value}" }, { "#{availableSessionsProvider.labelBinding}", "#{availableSession.label}" },
			{ "#{availableSessionsProvider.array}", "#{Edmdefaultviewview.getAvailableSessions.result.availableSessions}" }, };
	private static final String[][] DOCUMENTTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{documentTypeProvider.rowVariable}", "documentType" },
			{ "#{documentTypeProvider.valueBinding}", "#{documentType.document_type_code}" }, { "#{documentTypeProvider.labelBinding}", "#{documentType.document_type_name}" },
			{ "#{documentTypeProvider.array}", "#{Edmdefaultviewview.getDocType.result.documentType}" }, };
	private static final String[][] SELECTEDEDMIMAGE_PROPERTY_BINDINGS = new String[][] { { "#{selectedEDMImage.batch_type_code}", "#{EDMImage.batch_type_code}" },
			{ "#{selectedEDMImage.rescan}", "#{EDMImage.rescan}" }, };
	private static final String[][] ATTACHFILEITEM_PROPERTY_BINDINGS = new String[][] {};
	private java.util.ArrayList<com.webmethods.caf.edm.SelectedEDMImage> eeDMImageList = null;
	private static final String[][] EEDMIMAGELIST_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.faces.data.object.ListTableContentProvider eeDMImageListProvider = null;
	private static final String[][] EEDMIMAGELISTPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{EeDMImageListProvider.rowType}", "com.webmethods.caf.edm.SelectedEDMImage" },
			{ "#{EeDMImageListProvider.rowVariable}", "eeDMImageList" }, { "#{EeDMImageListProvider.list}", "#{Edmdefaultviewview.eeDMImageList}" }, };

	private static final int FIRST_OBJECT = 0; // list's first object

	private final CircularFifoBuffer selectedRowsQueue = new CircularFifoBuffer();

	/**
	 * Lucas Toledo 10/Jan/2013 set background color for selectedRows
	 * 
	 */
	private static final List<String> FIVE_SHADES_SELECTED_ROW_CSS_STYLE = new ArrayList<String>() {

		private static final long serialVersionUID = 1L;

		{
			add("background-color: #B40404; color: black;");// last selected file
			add("background-color: #FF0000; color: black;");// second last selected file
			add("background-color: #FA5858; color: black;");// third last selected file
			add("background-color: #F78181; color: black;");// fourth last selected file
		}
	};
	private static final String FIVE_SHADES_TRAILING_SELECTED_ROW_CSS_STYLE = "background-color: #F5A9A9; color: black;";// fifth
																															// plus
																															// last
																															// selected
																															// file

	// This CSS style will be used as the background colour for selected rows if only a single shade is to be used (i.e.
	// IS_FIVE_SHADES is set to false) (Ranj Benning - CR197)
	private static final String SINGLE_SHADE_SELECTED_ROW_CSS_STYLE = "background-color: #F5A9A9; color: black;";

	// Specifies whether 5 Shades of Red should be used OR (if set to false) a single shade will be used. (Ranj Benning
	// - CR197)
	private static final boolean IS_FIVE_SHADES = false;

	// There is not currently a standard mechanism used throughout the application for logging messages (e.g. log4j) so
	// this is a simple intermediate approach to help investigate/resolve EDM defects. (Ranj Benning - CR197)
	private EDMLogger logger = new EDMLogger();

	private static final String[][] GETAVAILABLESESSIONS_PROPERTY_BINDINGS = new String[][] { { "#{getAvailableSessions.authCredentials.requiresAuth}", "true" },
			{ "#{getAvailableSessions.autoRefresh}", "false" }, { "#{getAvailableSessions.parameters.getAvailableSessions.stud_ref_no_in}", "#{Edmdefaultviewview.stud_ref_no}" },
			{ "#{getAvailableSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getAvailableSessions_WSD" },
			{ "#{getAvailableSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAvailableSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudCrseYearPkeys.autoRefresh}", "false" },
			{ "#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{Edmdefaultviewview.stud_crse_year_id}" },
			{ "#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD" },
			{ "#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] LOADFILE_PROPERTY_BINDINGS = new String[][] { { "#{loadFile.authCredentials.requiresAuth}", "true" }, { "#{loadFile.autoRefresh}", "false" },
			{ "#{loadFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_EIStream.WSD:loadFile_WSD" },
			{ "#{loadFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{loadFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETEDMCONFIGDATA_PROPERTY_BINDINGS = new String[][] { { "#{getEDMConfigData.authCredentials.requiresAuth}", "true" },
			{ "#{getEDMConfigData.autoRefresh}", "false" },
			{ "#{getEDMConfigData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:getEDMConfigData_WSD" },
			{ "#{getEDMConfigData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getEDMConfigData.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETDOCTYPE_PROPERTY_BINDINGS = new String[][] { { "#{getDocType.authCredentials.requiresAuth}", "true" },
			{ "#{getDocType.autoRefresh}", "false" },
			{ "#{getDocType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:getDocType_WSD" },
			{ "#{getDocType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDocType.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETEDMIMAGES_PROPERTY_BINDINGS = new String[][] { { "#{getEDMImages.authCredentials.requiresAuth}", "true" },
			{ "#{getEDMImages.autoRefresh}", "false" }, { "#{getEDMImages.parameters.getEDMImages.stud_ref_no_in}", "#{Edmdefaultviewview.stud_ref_no}" },
			{ "#{getEDMImages.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:getEDMImages_WSD" },
			{ "#{getEDMImages.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getEDMImages.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] UPDATEEDMIMAGE_PROPERTY_BINDINGS = new String[][] { { "#{updateEDMImage.authCredentials.requiresAuth}", "true" },
			{ "#{updateEDMImage.autoRefresh}", "false" },
			{ "#{updateEDMImage.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:updateEDMImage_WSD" },
			{ "#{updateEDMImage.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updateEDMImage.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] ASSOCIATEIMAGE_PROPERTY_BINDINGS = new String[][] { { "#{associateImage.authCredentials.requiresAuth}", "true" },
			{ "#{associateImage.autoRefresh}", "false" },
			{ "#{associateImage.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:associateImage_WSD" },
			{ "#{associateImage.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{associateImage.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] ADDDOCEISTREAM_PROPERTY_BINDINGS = new String[][] { { "#{addDocEistream.authCredentials.requiresAuth}", "true" },
			{ "#{addDocEistream.autoRefresh}", "false" }, { "#{addDocEistream.parameters.addDocEistream.eistreamUser}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{addDocEistream.parameters.addDocEistream.referenceId}", "#{Edmdefaultviewview.stud_ref_no}" },
			{ "#{addDocEistream.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:addDocEistream_WSD" },
			{ "#{addDocEistream.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addDocEistream.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETFILEFROMEISTREAM_PROPERTY_BINDINGS = new String[][] { { "#{getFileFromEistream.authCredentials.requiresAuth}", "true" },
			{ "#{getFileFromEistream.autoRefresh}", "false" }, { "#{getFileFromEistream.socketTimeout}", "60000" },
			{ "#{getFileFromEistream.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:getFileFromEistream_WSD" },
			{ "#{getFileFromEistream.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getFileFromEistream.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] SETVIEWED_PROPERTY_BINDINGS = new String[][] { { "#{setViewed.authCredentials.requiresAuth}", "true" }, { "#{setViewed.autoRefresh}", "false" },
			{ "#{setViewed.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:setViewed_WSD" },
			{ "#{setViewed.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setViewed.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] INSERTPICKLIST_PROPERTY_BINDINGS = new String[][] { { "#{insertPickList.authCredentials.requiresAuth}", "true" },
			{ "#{insertPickList.autoRefresh}", "false" },
			{ "#{insertPickList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:insertPickList_WSD" },
			{ "#{insertPickList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertPickList.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private transient com.webmethods.caf.edm.HighlightSelectedRow highlightSelectedRowBean = null;
	private static final String[][] HIGHLIGHTSELECTEDROWBEAN_PROPERTY_BINDINGS = new String[][] {};
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquiriesforsrn_wsd.GetStudEnquiriesForSRN_WSC getStudEnquiriesForSRN = null;
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.SetEnquiryViewed_WSC setEnquiryViewed = null;
	private static final String[][] SETENQUIRYVIEWED_PROPERTY_BINDINGS = new String[][] { { "#{setEnquiryViewed.authCredentials.authenticationMethod}", "1" },
			{ "#{setEnquiryViewed.authCredentials.requiresAuth}", "true" }, { "#{setEnquiryViewed.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setEnquiryViewed.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setEnquiryViewed.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentEnquiry.WSD:setEnquiryViewed_WSD" }, };
	private java.lang.String selectedEnquiryText;
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquirysupportinfo_wsd.GetStudEnquirySupportInfo_WSC getStudEnquirySupportInfo = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider enquiryOptionsDDProvider = null;
	private static final String[][] ENQUIRYOPTIONSDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{enquiryOptionsDDProvider.rowVariable}", "enquiryOptionsDD" },
			{ "#{enquiryOptionsDDProvider.valueBinding}", "#{enquiryOptionsDD.value}" }, { "#{enquiryOptionsDDProvider.labelBinding}", "#{enquiryOptionsDD.label}" },
			{ "#{enquiryOptionsDDProvider.array}", "#{Edmdefaultviewview.getStudEnquirySupportInfo.result.enquiryOptionsDD}" }, };
	private static final String[][] GETSTUDENQUIRYSUPPORTINFO_PROPERTY_BINDINGS = new String[][] { { "#{getStudEnquirySupportInfo.authCredentials.authenticationMethod}", "1" },
			{ "#{getStudEnquirySupportInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getStudEnquirySupportInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudEnquirySupportInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudEnquirySupportInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentEnquiry.WSD:getStudEnquirySupportInfo_WSD" },
			{ "#{getStudEnquirySupportInfo.autoRefresh}", "false" }, };
	private java.lang.Boolean showEditStudEnquiryDialog;
	private java.lang.String selectedEnquiryType;
	private java.lang.String selectedSessionCode;
	// private Integer = 0;

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			logger.logDebug("Method: initialize");
			logger.logDebug("selectedRowsQueue size following initialize is: " + selectedRowsQueue.size());
			logger.logDebug("Session requested session Id: " + PortalServlet.getCurrentRequest().getRequestedSessionId());
			// HttpServletRequest request = (HttpServletRequest)
			// FacesContext.getCurrentInstance().getExternalContext().getRequest();
			// HttpSession sessionObj = request.getSession(true);
			IContext context = null;
			context = com.webmethods.portal.bizPolicy.impl.ContextFactory.acquireContext(true);
			context.setAttribute("resetEDM", "true", IContext.SCOPE_SESSION);
			// logger.logWarning("---- Value of the attribute resetEDM ---- :"+(String)context.getAttribute("resetEDM",
			// IContext.SCOPE_SESSION));

			IContext contextV = ContextFactory.acquireContext(true);
			String clearQValue = (String) contextV.getAttribute("clearQ", IContext.SCOPE_SESSION);

			if (clearQValue != null) {
				if (clearQValue.equalsIgnoreCase("true")) {
					this.getHighlightSelectedRowBean().getSelectedRowsQueueCache().clear();
				}
			}

			contextV.setAttribute("clearQ", null, IContext.SCOPE_SESSION);

			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.edm.Edm getEdm() {
		if (edm == null) {
			edm = (com.webmethods.caf.edm.Edm) resolveExpression("#{Edm}");
		}
		return edm;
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

	public java.lang.String getRequestRescanReason() {

		return requestRescanReason;
	}

	public void setRequestRescanReason(java.lang.String requestRescanReason) {
		this.requestRescanReason = requestRescanReason;
	}

	public java.lang.String getRequestOriginalReason() {

		return requestOriginalReason;
	}

	public void setRequestOriginalReason(java.lang.String requestOriginalReason) {
		this.requestOriginalReason = requestOriginalReason;
	}

	public java.lang.String getCustomClientScriptText() {

		return customClientScriptText;
	}

	public void setCustomClientScriptText(java.lang.String customClientScriptText) {
		this.customClientScriptText = customClientScriptText;
	}

	public java.lang.Boolean getShowEditDialog() {

		return showEditDialog;
	}

	public void setShowEditDialog(java.lang.Boolean showEditDialog) {
		this.showEditDialog = showEditDialog;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.edm.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.edm.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.edm.SelectedEDMImage getSelectedEDMImage() {
		if (selectedEDMImage == null) {
			selectedEDMImage = (com.webmethods.caf.edm.SelectedEDMImage) resolveExpression("#{selectedEDMImage}");
		}

		resolveDataBinding(SELECTEDEDMIMAGE_PROPERTY_BINDINGS, selectedEDMImage, "selectedEDMImage", false, false);
		return selectedEDMImage;
	}

	public org.apache.commons.fileupload.FileItem getAttachFileItem() {
		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: getAttachFileItem");
		if (attachFileItem == null) {
			logger.logWarning("You must select a file to attach (attachFileItem == null)");
		} else {
			logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Value of attachFileItem is: " + attachFileItem.getName());
		}

		resolveDataBinding(ATTACHFILEITEM_PROPERTY_BINDINGS, attachFileItem, "attachFileItem", false, false);
		return attachFileItem;
	}

	public void setAttachFileItem(org.apache.commons.fileupload.FileItem attachFileItem) {
		this.attachFileItem = attachFileItem;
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

	public com.webmethods.caf.is.wsclient.steps_eistream.wsd.loadfile_wsd.LoadFile_WSC getLoadFile() {
		if (loadFile == null) {
			loadFile = (com.webmethods.caf.is.wsclient.steps_eistream.wsd.loadfile_wsd.LoadFile_WSC) resolveExpression("#{LoadFile}");
		}

		resolveDataBinding(LOADFILE_PROPERTY_BINDINGS, loadFile, "loadFile", false, false);
		return loadFile;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.GetEDMConfigData_WSC getGetEDMConfigData() {
		if (getEDMConfigData == null) {
			getEDMConfigData = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.GetEDMConfigData_WSC) resolveExpression("#{GetEDMConfigData}");
		}

		resolveDataBinding(GETEDMCONFIGDATA_PROPERTY_BINDINGS, getEDMConfigData, "getEDMConfigData", false, false);
		return getEDMConfigData;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.GetDocType_WSC getGetDocType() {
		if (getDocType == null) {
			getDocType = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.GetDocType_WSC) resolveExpression("#{GetDocType}");
		}

		resolveDataBinding(GETDOCTYPE_PROPERTY_BINDINGS, getDocType, "getDocType", false, false);
		return getDocType;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmimages_wsd.GetEDMImages_WSC getGetEDMImages() {
		if (getEDMImages == null) {
			getEDMImages = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmimages_wsd.GetEDMImages_WSC) resolveExpression("#{GetEDMImages}");
		}

		resolveDataBinding(GETEDMIMAGES_PROPERTY_BINDINGS, getEDMImages, "getEDMImages", false, false);
		return getEDMImages;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.UpdateEDMImage_WSC getUpdateEDMImage() {
		if (updateEDMImage == null) {
			updateEDMImage = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.UpdateEDMImage_WSC) resolveExpression("#{UpdateEDMImage}");
		}

		resolveDataBinding(UPDATEEDMIMAGE_PROPERTY_BINDINGS, updateEDMImage, "updateEDMImage", false, false);
		return updateEDMImage;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.associateimage_wsd.AssociateImage_WSC getAssociateImage() {
		if (associateImage == null) {
			associateImage = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.associateimage_wsd.AssociateImage_WSC) resolveExpression("#{AssociateImage}");
		}

		resolveDataBinding(ASSOCIATEIMAGE_PROPERTY_BINDINGS, associateImage, "associateImage", false, false);
		return associateImage;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC getAddDocEistream() {
		if (addDocEistream == null) {
			addDocEistream = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC) resolveExpression("#{AddDocEistream}");
		}

		resolveDataBinding(ADDDOCEISTREAM_PROPERTY_BINDINGS, addDocEistream, "addDocEistream", false, false);
		return addDocEistream;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC getGetFileFromEistream() {
		if (getFileFromEistream == null) {
			getFileFromEistream = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC) resolveExpression(
					"#{GetFileFromEistream}");
		}

		resolveDataBinding(GETFILEFROMEISTREAM_PROPERTY_BINDINGS, getFileFromEistream, "getFileFromEistream", false, false);
		return getFileFromEistream;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.setviewed_wsd.SetViewed_WSC getSetViewed() {
		if (setViewed == null) {
			setViewed = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.setviewed_wsd.SetViewed_WSC) resolveExpression("#{SetViewed}");
		}

		resolveDataBinding(SETVIEWED_PROPERTY_BINDINGS, setViewed, "setViewed", false, false);
		return setViewed;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.insertpicklist_wsd.InsertPickList_WSC getInsertPickList() {
		if (insertPickList == null) {
			insertPickList = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.insertpicklist_wsd.InsertPickList_WSC) resolveExpression("#{InsertPickList}");
		}

		resolveDataBinding(INSERTPICKLIST_PROPERTY_BINDINGS, insertPickList, "insertPickList", false, false);
		return insertPickList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailableSessionsProvider() {
		if (availableSessionsProvider == null) {
			availableSessionsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{AvailableSessionsProvider}");
		}

		resolveDataBinding(AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS, availableSessionsProvider, "availableSessionsProvider", false, false);
		return availableSessionsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDocumentTypeProvider() {
		if (documentTypeProvider == null) {
			documentTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DocumentTypeProvider}");
		}

		resolveDataBinding(DOCUMENTTYPEPROVIDER_PROPERTY_BINDINGS, documentTypeProvider, "documentTypeProvider", false, false);
		return documentTypeProvider;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage_WSC getUpdateStudentMessage() {
		if (updateStudentMessage == null) {
			updateStudentMessage = (com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage_WSC) resolveExpression(
					"#{UpdateStudentMessage}");
		}

		resolveDataBinding(UPDATESTUDENTMESSAGE_PROPERTY_BINDINGS, updateStudentMessage, "updateStudentMessage", false, false);
		return updateStudentMessage;
	}

	public com.webmethods.caf.SelectedMsg getSelectedMsg() {
		if (selectedMsg == null) {
			selectedMsg = (com.webmethods.caf.SelectedMsg) resolveExpression("#{selectedMsg}");
		}

		resolveDataBinding(SELECTEDMSG_PROPERTY_BINDINGS, selectedMsg, "selectedMsg", false, false);
		return selectedMsg;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.GetMessageMenuInfo_WSC getGetMessageMenuInfo() {
		if (getMessageMenuInfo == null) {
			getMessageMenuInfo = (com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.GetMessageMenuInfo_WSC) resolveExpression(
					"#{GetMessageMenuInfo}");
		}

		resolveDataBinding(GETMESSAGEMENUINFO_PROPERTY_BINDINGS, getMessageMenuInfo, "getMessageMenuInfo", false, false);
		return getMessageMenuInfo;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getMessageSubjectDDProvider() {
		if (messageSubjectDDProvider == null) {
			messageSubjectDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{MessageSubjectDDProvider}");
		}

		resolveDataBinding(MESSAGESUBJECTDDPROVIDER_PROPERTY_BINDINGS, messageSubjectDDProvider, "messageSubjectDDProvider", false, false);
		return messageSubjectDDProvider;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.addstudentmessage.AddStudentMessage_WSC getAddStudentMessage() {
		if (addStudentMessage == null) {
			addStudentMessage = (com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.addstudentmessage.AddStudentMessage_WSC) resolveExpression(
					"#{AddStudentMessage}");
		}

		resolveDataBinding(ADDSTUDENTMESSAGE_PROPERTY_BINDINGS, addStudentMessage, "addStudentMessage", false, false);
		return addStudentMessage;
	}

	/**
	 * Getter method for the control with id='edmDialogsForm:availableSessionsSelectOneMenu'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getAvailableSessionsSelectOneMenu() {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne) findComponentInRoot("edmDialogsForm:availableSessionsSelectOneMenu");
	}

	/**
	 * Getter method for the control with id='edmDialogsForm:fileChoose'
	 */
	public com.webmethods.caf.faces.component.input.FileInput getFileChoose() {
		return (com.webmethods.caf.faces.component.input.FileInput) findComponentInRoot("edmDialogsForm:fileChoose");
	}

	/**
	 * Getter method for the control with id='edmDialogsForm:documenttypecodeselect'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getDocumenttypecodeselect() {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne) findComponentInRoot("edmDialogsForm:documenttypecodeselect");
	}

	/**
	 * Getter method for the control with id='edmDialogsForm:hiddenDocType'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputHidden getHiddenDocType() {
		return (com.webmethods.caf.faces.component.standard.HtmlInputHidden) findComponentInRoot("edmDialogsForm:hiddenDocType");
	}

	public String createClientSideError() {
		logger.logDebug("Method: createClientSideError");
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;
	}

	public String requestAttachFile() {
		// logger.logDebug("Method: requestAttachFile");
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: requestAttachFile - POP UP ATTACH DIALOG");
		this.getFileChoose().setValue(null);
		this.getAvailableSessionsSelectOneMenu().setValue(null);
		this.getDocumenttypecodeselect().setValue(null);
		return null;
	}

	public String attachFile() {

		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: attachFile - FILE ATTACH HAS BEEN ACTIONED");
		String timeStamp = this.createTimeStamp();
		FileItem fileItem = this.getAttachFileItem();
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: attachFile - FILENAME IS: " + fileItem.getName());

		String fileExt = fileItem.getName().substring(fileItem.getName().lastIndexOf('.') + 1, fileItem.getName().length()).toLowerCase();
		String destination = this.getGetEDMConfigData().getResult().getEdmConfigData().getEdm_server_path()
				+ this.getFacesContext().getExternalContext().getUserPrincipal().getName().toLowerCase() + "/" + timeStamp + "." + fileExt;

		this.copyFile(destination);
		logger.logDebug("File Extension: " + fileExt);

		// Delete previous files in folder
		deletePreviousFiles(timeStamp + "." + fileExt);

		this.attachAndAssociateFile(fileExt, timeStamp);

		this.getSelectedEDMImage().release();

		// Refresh image list after image/document has been added. (Ranj Benning - CR197)
		this.refreshGetEDMImagesAndPopulateList();
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: attachFile - FILE ATTACH COMPLETED");
		return null;
	}

	public String viewFile() {
		logger.logDebug("Method: viewFile");

		String uniqueEDMImageId = this.getUniqueId();

		// five shades of red CR: adding the selected element id to queue in order add background style for visual aid
		addSelectedRowIdtoQueue(uniqueEDMImageId);

		this.getHighlightSelectedRowBean().setSelectedRowsQueueCache(selectedRowsQueue);

		this.updateSelectedEDMImageBean(uniqueEDMImageId);

		// Delete previous files in folder
		deletePreviousFiles(this.getSelectedEDMImage().getDocument_name() + "." + this.getSelectedEDMImage().getAttachment_type_code());

		String reqRescan = this.getSelectedEDMImage().getRescan_req();
		if (!reqRescan.equalsIgnoreCase("Y")) {
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setObjectId(this.getSelectedEDMImage().getObject_id());
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setAttachment_type_code(this.getSelectedEDMImage().getAttachment_type_code());
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setDocumentName(this.getSelectedEDMImage().getDocument_name());
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setEistreamUser(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			getGetFileFromEistream().refresh();
			String reply = this.getGetFileFromEistream().getResult().getOutputDocument().getActionStatus();

			if (reply.equalsIgnoreCase("true")) {
				this.getLoadFile().getParameters().getLoadFile().setAttachmentTypeCode(this.getSelectedEDMImage().getAttachment_type_code().toLowerCase());
				this.getLoadFile().getParameters().getLoadFile().setUserFileName(this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename());
				this.getLoadFile().refresh();
				setCustomClientScriptText(this.getLoadFile().getResult().getCustomClientScript());
			}
			this.getSetViewed().getParameters().getSetViewed().setDbase_flag(this.getSelectedEDMImage().getSource_db());
			this.getSetViewed().getParameters().getSetViewed().setDocument_type_code_in(this.getSelectedEDMImage().getDocument_type_code());
			this.getSetViewed().getParameters().getSetViewed().setObject_id_in(this.getSelectedEDMImage().getObject_id());
			this.getSetViewed().refresh();
		}

		// Update properties of the row in the list that was just selected/clicked on. (Ranj Benning - CR197)
		this.updateSelectedRowInImageList(uniqueEDMImageId);
		return null;
	}

	private static final ExecutorService DELETE_SERVICE = Executors.newSingleThreadExecutor();

	/**
	 * Asynchronously deletes all previous files from the case-worker folder if any exist. IT CR 141999
	 * 
	 * @return String
	 */
	public void deletePreviousFiles(final String filename) {
		String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		final File folder = new File(getGetEDMConfigData().getResult().getEdmConfigData().getEdm_server_path() + user.toLowerCase());

		// Asynchronous delete of files
		DELETE_SERVICE.submit(new Runnable() {
			public void run() {
				if (folder.isDirectory()) {
					for (File f : folder.listFiles()) {
						// Empty folders get deleted so check if file
						if (f.isFile()) {
							// Don't delete file we are working with
							if (!f.getName().equalsIgnoreCase(filename)) {
								f.delete();
							}
						}
					}
				}
			}
		});

	}

	public String requestRescan() {
		logger.logDebug("Method: requestRescan");
		this.setRequestOriginalReason("");
		this.setRequestRescanReason("");
		String uniqueEDMImageId = this.getUniqueId();
		this.updateSelectedEDMImageBean(uniqueEDMImageId);
		updatePickListParameters("IS");
		return null;
	}

	public String requestOriginal() {
		logger.logDebug("Method: requestOriginal");
		this.setRequestOriginalReason("");
		this.setRequestRescanReason("");
		String uniqueEDMImageId = this.getUniqueId();
		this.updateSelectedEDMImageBean(uniqueEDMImageId);
		updatePickListParameters("IE");
		return null;
	}

	public String updateAssociateParameters() {
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: updateAssociateParameters");
		String uniqueEDMImageId = this.getUniqueId();
		this.updateSelectedEDMImageBean(uniqueEDMImageId);
		// logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: updateAssociateParameters" + " - Unique EDM
		// Image ID is: " + uniqueEDMImageId);
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setAnnot(this.getSelectedEDMImage().getAnnot());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setAttachment_type_code(this.getSelectedEDMImage().getAttachment_type_code());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setBatch_id(this.getSelectedEDMImage().getBatch_id());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setBatch_type_code(this.getSelectedEDMImage().getBatch_type_code());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setDocument_name(this.getSelectedEDMImage().getDocument_name());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setDocument_type_code(this.getSelectedEDMImage().getDocument_type_code());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setDocument_type_count(this.getSelectedEDMImage().getDocument_type_count());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setEnvelope_id(this.getSelectedEDMImage().getEnvelope_id());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setObject_id(this.getSelectedEDMImage().getObject_id());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setRaw_data_id(this.getSelectedEDMImage().getRaw_data_id());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setReq_original(this.getSelectedEDMImage().getReq_original());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setRescan(this.getSelectedEDMImage().getRescan());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setRescan_req(this.getSelectedEDMImage().getRescan_req());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setRescan_request_id(this.getSelectedEDMImage().getRescan_req_id());
		Date scanDate = new Date();
		SimpleDateFormat sf1 = null;
		SimpleDateFormat sf2 = null;
		String s1 = "dd/MM/yyyy";
		String s2 = "yyyy-MM-dd HH:mm:ss.S";
		sf1 = new SimpleDateFormat(s1);
		sf2 = new SimpleDateFormat(s2);
		try {
			if (this.getSelectedEDMImage().getScan_date().length() == s1.length()) {
				scanDate = sf1.parse(this.getSelectedEDMImage().getScan_date());
			} else {
				scanDate = sf2.parse(this.getSelectedEDMImage().getScan_date());
			}
			this.getSelectedEDMImage().setScan_date(sf2.format(scanDate));
		} catch (ParseException e) {
			log(e);
		}
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setScan_date(this.getSelectedEDMImage().getScan_date());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setSession_code(this.getSelectedEDMImage().getSession_code());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setSource_db(this.getSelectedEDMImage().getSource_db());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setUpload_date(this.getSelectedEDMImage().getUpload_date());
		this.getAssociateImage().getParameters().getAssociateImage().getEdmImage().setViewed_doc("N");
		return null;
	}

	public String associateDocument() {
		logger.logDebug("Method: associateDocument");
		associate(true);
		// Delete previous files in folder
		deletePreviousFiles(this.getSelectedEDMImage().getDocument_name() + "." + this.getSelectedEDMImage().getAttachment_type_code());

		return null;
	}

	public String sendRequest() {
		logger.logDebug("Method: sendRequest");
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(this.getFacesContext().getExternalContext().getUserPrincipal().getName(), IDirectoryPrincipal.TYPE_USER);
		String logonUserName = user.getAttribute("FIRSTNAME").toString() + " " + user.getAttribute("LASTNAME").toString();
		String idString = "";
		String requestReason = this.getRequestOriginalReason() + this.getRequestRescanReason();
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setError_text(
				"STEPS : Requestor = " + logonUserName + idString + " : Document Type = " + this.getSelectedEDMImage().getDocument_type_code() + " : Reason = " + requestReason);
		getInsertPickList().refresh();
		refreshGetEDMImagesAndPopulateList();
		return null;
	}

	public String editEDMImage() {
		logger.logDebug("Method: editEDMImage");
		String uniqueEDMImageId = this.getUniqueId();
		this.updateSelectedEDMImageBean(uniqueEDMImageId);
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setDbase_flag(this.getSelectedEDMImage().getSource_db());
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setObject_id_in(this.getSelectedEDMImage().getObject_id());
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setStud_ref_no_in(this.getStud_ref_no());
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setSession_year_in(this.getSelectedEDMImage().getSession_code());
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setNew_document_type_code_in(this.getSelectedEDMImage().getDocument_type_code());
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setOld_document_type_code_in(this.getSelectedEDMImage().getDocument_type_code());
		this.getUpdateEDMImage().getParameters().getUpdateEDM().setDocument_name_in(this.getSelectedEDMImage().getDocument_name());
		String FileExt = this.getSelectedEDMImage().getAttachment_type_code();
		if (FileExt.equalsIgnoreCase("DOCX"))
			FileExt = "DOC";
		if (FileExt.equalsIgnoreCase("XLSX"))
			FileExt = "XLS";

		this.getGetDocType().getParameters().getGetDocType().setFile_ext_in(FileExt);
		this.getGetDocType().refresh();
		this.setShowEditDialog(true);
		return null;
	}

	public String updateSelectedEDMImage() {
		logger.logDebug("Method: updateSelectedEDMImage");
		this.getUpdateEDMImage().refresh();
		refreshGetEDMImagesAndPopulateList();
		this.getGetDocType().getParameters().getGetDocType().setFile_ext_in(null);
		this.setShowEditDialog(false);
		return null;
	}

	public java.util.ArrayList<com.webmethods.caf.edm.SelectedEDMImage> getEeDMImageList() {
		if (eeDMImageList == null) {
			eeDMImageList = new java.util.ArrayList<com.webmethods.caf.edm.SelectedEDMImage>();
		}
		resolveDataBinding(EEDMIMAGELIST_PROPERTY_BINDINGS, eeDMImageList, "eeDMImageList", false, false);
		return eeDMImageList;
	}

	public void setEeDMImageList(java.util.ArrayList<com.webmethods.caf.edm.SelectedEDMImage> eeDMImageList) {
		this.eeDMImageList = eeDMImageList;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getEeDMImageListProvider() {
		if (eeDMImageListProvider == null) {
			eeDMImageListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{EeDMImageListProvider}");
		}
		resolveDataBinding(EEDMIMAGELISTPROVIDER_PROPERTY_BINDINGS, eeDMImageListProvider, "eeDMImageListProvider", false, false);
		return eeDMImageListProvider;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		// If session variable was set to indicate EDM should be reset, then reset/initialise EDM portlet (ensures
		// Shades of Red is cleared). (Ranj Benning - CR197)
		if (this.checkIsResetEDM()) {
			this.initialisePortletData();
		}

		// CR-OLS 157 Updated to include student messages in EDM screen.
		this.getGetStudentMessage().refresh();
		this.getGetStudEnquiriesForSRN().refresh();
		this.checkMsgsExist();
		this.getGetMessageMenuInfo().refresh();
		//added for compatibility issue with smartQ and and users reporting caching (ghosting) issue
		this.getGetStudEnquiriesCountForSRN().refresh();
		this.getGetStudEnquirySupportInfo().refresh();
	}

	/**
	 * CR-OLS 157 This method checks the list of messages returned from the getstudentMessages service and sets the
	 * showMessgesTable boolean if the list is empty.
	 */
	private void checkMsgsExist() {
		Boolean zeroMessageFlag = true;
		com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getstudentmessage_wsd.StudentMessages[] studentMessages = this.getGetStudentMessage().getResult()
				.getStudentMessages();

		try {
			for (int i = 0; i < studentMessages.length; i++) {
				if (studentMessages[i].getMessage_text() != null && !studentMessages[i].getMessage_text().equalsIgnoreCase("")) {
					zeroMessageFlag = false;
					studentMessages[i].setMessage_text(formatMessageText(studentMessages[i].getMessage_text()));
				}
			}
		} catch (Exception e) {
			// log("There is no message here.");
		}

		if (this.getGetStudentMessage().getResult().getStudentMessages().length < 2 && zeroMessageFlag) {
			this.setShowMessageTable(false);
		} else {
			this.setShowMessageTable(true);
			this.getStudentMessagesProvider().setArray(studentMessages);
		}
	}

	/**
	 * CR-OLS 157 This method will format the message text before saving or displaying.
	 * 
	 * @param MessageText
	 * @return
	 */

	private String formatMessageText(String MessageText) {
		int maxCharsPerLine = 82;
		int maxLines = 10;
		String[] lines = new String[maxLines];
		String formattedText = "";
		int size = MessageText.length();
		if (size > maxCharsPerLine) {
			StringTokenizer st = new StringTokenizer(MessageText, " ");
			int lineNumber = 0;
			String lineText = new String();
			while (st.hasMoreTokens()) {
				String nextToken = st.nextToken();
				if (nextToken.length() < maxCharsPerLine) {
					if ((lineText + nextToken).length() > maxCharsPerLine) {
						lines[lineNumber] = lineText + "\n";
						lineText = "";
						lineNumber++;
						lineText = lineText + " " + nextToken;
					} else {
						// StEPSDefects 307
						if (lineText.equalsIgnoreCase("")) {
							lineText = nextToken;
						} else {
							lineText = lineText + " " + nextToken;
						}
					}
				} else {
					String totalToken = nextToken;
					ArrayList<String> brokenTokens = new ArrayList<String>();
					while (totalToken.length() > 0) {
						String brokenToken;
						int brokenTokenSize;
						if (totalToken.length() > maxCharsPerLine) {
							brokenTokenSize = maxCharsPerLine;
						} else {
							brokenTokenSize = totalToken.length();
						}
						brokenToken = totalToken.substring(0, brokenTokenSize);
						brokenTokens.add(brokenToken);
						totalToken = totalToken.substring(brokenTokenSize, totalToken.length());
					}
					for (String s : brokenTokens) {
						lineText = lineText + s;
						lines[lineNumber] = lineText + "\n";
						lineText = "";
						lineNumber++;
					}
				}

			}
			lines[lineNumber] = lineText;
			for (int i = 0; i < 10; i++) {
				if (lines[i] != null && !lines[i].equalsIgnoreCase("")) {
					formattedText = formattedText + lines[i];
				}
			}
		} else {
			formattedText = MessageText;
		}
		return formattedText;
	}

	/**
	 * CR-OLS 157 This method is used to select existing message for viewing or editing. Action method.
	 */
	public String requestSelectedMessage() {
		this.getTransaction().setIsValidMsg(null);
		this.getEditSelectedMessage().setStud_ref_no(this.stud_ref_no);
		this.getEditSelectedMessage().setStud_msg_id(PortalServlet.getCurrentRequest().getParameter("MsgId"));
		// this.getEditSelectedMessage().setCreated_by(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		this.getEditSelectedMessage().setCreated_by(PortalServlet.getCurrentRequest().getParameter("Created_by"));
		this.getEditSelectedMessage().setMessage_text(PortalServlet.getCurrentRequest().getParameter("Message_text"));
		this.getEditSelectedMessage().setDisplay_from(PortalServlet.getCurrentRequest().getParameter("Display_from"));
		this.getEditSelectedMessage().setDisplay_to(PortalServlet.getCurrentRequest().getParameter("Display_to"));
		this.getEditSelectedMessage().setMessage_subject(PortalServlet.getCurrentRequest().getParameter("Message_subject"));
		return null;
	}

	/**
	 * CR-OLS 157 Action method. This method will clear the validationMessages array and set the Transaction.IsValid
	 * flag to true
	 */
	public String clearValidationMessages() {
		this.getTransaction().setIsValidMsg(null);
		this.getTransaction().getValidationMessages().clear();
		return null;
	}

	/**
	 * CR-OLS 157 This is action method for edit message.
	 * 
	 * @return
	 */
	public String performEditMessage() {
		this.updateAndValidateEditMessage();
		if (this.getTransaction().getIsValidMsg()) {
			this.getUpdateStudentMessage().refresh();
			this.getGetStudentMessage().refresh();
		}
		return null;
	}

	/**
	 * CR-OLS-157 validate a message content before completing edit action.
	 */
	private void updateAndValidateEditMessage() {
		com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.StudMessage updateStudMsg = this.getUpdateStudentMessage().getParameters()
				.getUpdateStudentMessage().getUpdateStudMessage();
		// Not sure is this is the right way to fix dialog disappearing.
		this.getTransaction().setIsValidMsg(true);

		updateStudMsg.setStud_msg_id(this.getEditSelectedMessage().getStud_msg_id());
		updateStudMsg.setStud_ref_no(this.stud_ref_no);
		updateStudMsg.setCreated_by(this.getEditSelectedMessage().getCreated_by());
		updateStudMsg.setMessage_text(this.getEditSelectedMessage().getMessage_text());

		// Check for date format.
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat newFormatter = new SimpleDateFormat("dd/MMM/yyyy");
		try {
			Date date = formatter.parse(this.getEditSelectedMessage().getDisplay_to());
			updateStudMsg.setDisplay_to(newFormatter.format(date));
			// Determine yesterday date and check for date value.
			Date todaysDate = new Date();
			todaysDate.setTime(todaysDate.getTime() - 24 * 60 * 60 * 1000);
			if (date.before(todaysDate)) {
				this.getTransaction().setIsValidMsg(false);
				this.getTransaction().getValidationMessages().add("Display To date cannot be earlier than today.");
			}
		} catch (Exception e) {
			this.getTransaction().setIsValidMsg(false);
			this.getTransaction().getValidationMessages().add("Please enter a valid date in dd/MM/yyyy format.");
		}
	}

	/**
	 * CR-OLS-157 Action method. This method is used to initialise the selectedmessage managed bean with default data
	 * for adding a new message.
	 */
	public String requestAddMessage() {
		this.getTransaction().setIsValidMsg(null);
		this.createNewMessage();
		return null;
	}

	/**
	 * CR-OLS-157 Prepares new message to be created. This method updates the selectedNote managed bean with default
	 * data. This is used for adding a new note to a Students record.
	 */
	private void createNewMessage() {
		this.getSelectedMsg().setStud_ref_no(this.stud_ref_no);
		this.getSelectedMsg().setStud_msg_id("");
		this.getSelectedMsg().setCreated_by(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		this.getSelectedMsg().setMessage_text("");
		this.getSelectedMsg().setDisplay_from(this.determineTodaysDate());
		this.getSelectedMsg().setDisplay_to(this.determineDisplayToDate());
		this.getSelectedMsg().setMessage_subject("");
	}

	/**
	 * CR-OLS-157 this method performs add new message action.
	 * 
	 * @return
	 */
	public String performAddMessage() {
		this.updateAndValidateMessage();
		if (this.getTransaction().getIsValidMsg()) {
			this.getAddStudentMessage().refresh();
			this.getGetStudentMessage().refresh();
		}
		return null;
	}

	/**
	 * CR-OLS-157 Validate new message before add new message.
	 * 
	 */
	private void updateAndValidateMessage() {
		com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.addstudentmessage.StudMessage newStudMsg = this.getAddStudentMessage().getParameters()
				.getAddStudentMessage().getNewStudMsg();

		this.getTransaction().setIsValidMsg(true);

		newStudMsg.setStud_ref_no(this.stud_ref_no);
		newStudMsg.setCreated_by(this.getSelectedMsg().getCreated_by());

		// Check for Message subject valid
		newStudMsg.setSubject(this.getSelectedMsg().getMessage_subject());

		if (this.getSelectedMsg().getMessage_subject().equalsIgnoreCase("")) {
			this.getTransaction().setIsValidMsg(false);
			this.getTransaction().getValidationMessages().add("Please select message subject.");
		}

		// Check for Message Text here.
		newStudMsg.setMessage_text(removeSpecialCharacters(this.getSelectedMsg().getMessage_text()));

		// Check for empty message
		if (this.getSelectedMsg().getMessage_text().equalsIgnoreCase("")) {
			this.getTransaction().setIsValidMsg(false);
			this.getTransaction().getValidationMessages().add("Message text cannot be empty.");
		}

		// Check for date format.
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat newFormatter = new SimpleDateFormat("dd/MMM/yyyy");
		try {
			Date date = formatter.parse(this.getSelectedMsg().getDisplay_to());
			newStudMsg.setDisplay_to(newFormatter.format(date));
			// Determine yesterday date and check for date value.
			Date todaysDate = new Date();
			todaysDate.setTime(todaysDate.getTime() - 24 * 60 * 60 * 1000);
			if (date.before(todaysDate)) {
				this.getTransaction().setIsValidMsg(false);
				this.getTransaction().getValidationMessages().add("Display To date cannot be earlier than today.");
			}
		} catch (Exception e) {
			this.getTransaction().setIsValidMsg(false);
			this.getTransaction().getValidationMessages().add("Please enter a valid date in dd/MM/yyyy format.");
		}
	}

	/**
	 * CR-OLS-157 handles special character in message. This is now done in database side. Not sure if the method is
	 * still required.
	 * 
	 * @param message
	 * @return
	 */
	private String removeSpecialCharacters(String message) {
		String newString = message;
		newString = newString.replace('‘', '\'');
		newString = newString.replace('’', '\'');
		newString = newString.replace('“', '\"');
		newString = newString.replace('”', '\"');

		return newString;
	}

	/**
	 * CR-OLS-157 This is a utility method for returning todays date as a String
	 */
	private String determineTodaysDate() {
		Date today = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(today);
	}

	/**
	 * CR-OLS-157 This is a utility method for returning display to date as a String
	 */
	private String determineDisplayToDate() {
		Date today = new Date();
		today.setTime(today.getTime() + 30L * 24 * 60 * 60 * 1000);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(today);
	}

	/**
	 * This function has been added as part of the fix to resolve issue whereby Shades of Red not clearing for a student
	 * even after logging out and back in. This method will check the session attribute 'resetEDM' to see whether or not
	 * a value has been assigned to indicate that the portlet should be re-initialised. If ANY value has been assigned
	 * to session attribute 'resetEDM' (and it is not just an empty string), the method will return boolean true to
	 * indicate that the EDM portlet should be reset. If no value has been assigned to session attribute 'resetEDM' (or
	 * it is simply an empty string), the method will return boolean false to indicate the EDM portlet should NOT be
	 * reset. Ranj Benning - CR197
	 */
	private boolean checkIsResetEDM() {

		// Changed to read the attribute from context than session
		String source2 = (String) PortalServlet.getCurrentRequest().getSession().getAttribute("resetEDM");

		IContext iContext = null;
		try {
			iContext = com.webmethods.portal.bizPolicy.impl.ContextFactory.acquireContext(true);
		} catch (PortalException e) {
			e.printStackTrace();
		}
		String source = (String) iContext.getAttribute("resetEDM", IContext.SCOPE_SESSION);

		try {
			source = this.getEdm().getResetEDM();
		} catch (Exception e1) {
			log(e1);
		}

		if (source != null || "".equalsIgnoreCase(source)) {
			if (source.length() > 1) {
				// Reset the session attribute 'resetEDM' to an empty string. This will prevent the page from being
				// re-initialised while user navigates to other portlets within the student's record.
				return true;
			}
		}
		return false;
	}

	/**
	 * Clears buffer maintaining Shades of Red, retrieve EDM document data and update the image list displayed. (Ranj
	 * Benning - CR197)
	 */
	private void initialisePortletData() {
		logger.logDebug("Method: initialisePortletData");
		// this.clearSelectedRows();
		this.retrievePortletData();
		this.refreshGetEDMImagesAndPopulateList();
	}

	/** Reset the Shades of Red status variables. (Ranj Benning - CR197) */
	private void clearSelectedRows() {
		logger.logDebug("Method: clearPortletData");
		selectedRowsQueue.clear();
	}

	/** Retrieve EDM data to display on Portlet. (Ranj Benning - CR197) */
	private void retrievePortletData() {
		logger.logDebug("Method: retrievePortletData");
		try {
			this.setStud_crse_year_id(this.getEdm().getStud_crse_year_id());
			this.getGetStudCrseYearPkeys().refresh();
			this.setStud_ref_no(this.getGetStudCrseYearPkeys().getResult().getStud_ref_no());
			this.setStud_session_id(this.getGetStudCrseYearPkeys().getResult().getStud_session_id());
			this.getGetEDMConfigData().refresh();
			this.getGetAvailableSessions().refresh();
			logger.logDebug("After calling get available sessions ws");
			logger.logDebug("SRN: " + this.getStud_ref_no());
			this.getGetEDMImages().getParameters().getGetEDMImages().setStud_ref_no_in(this.getStud_ref_no());

			this.getGetStudEnquiriesCountForSRN().refresh();
			Integer enquiriesCounter = 0;
			if (this.getGetStudEnquiriesCountForSRN().getResult() != null && this.getGetStudEnquiriesCountForSRN().getResult().getStud_enquiries_count() != null) {
				enquiriesCounter = Integer.parseInt(this.getGetStudEnquiriesCountForSRN().getResult().getStud_enquiries_count());
				this.noOfStudentEnquiries = enquiriesCounter;
			}
			if (enquiriesCounter > 0) {
				logger.logDebug("\nEnquiries Counter: " + enquiriesCounter + "\n");
				this.getGetStudEnquiriesForSRN().refresh();
				this.isStudentEnquiries = true;
				// retreive setup details for Student Enquiry section
				this.getGetStudEnquirySupportInfo().refresh();
			}
		} catch (Exception e) {
			error(e);
			log(e);
		}
	}

	@Override
	protected void afterRenderResponse() {
		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: afterRenderResponse");
		if (eeDMImageList != null) {
			logger.logDebug("Image List size is: " + eeDMImageList.size());
		} else {
			logger.logDebug("Image List is null");
		}

		super.afterRenderResponse();
		// After the response is rendered ..,
		// reset the value of the custom client script text
		this.setCustomClientScriptText("");
		this.resetClientSideMessaging();
		this.resetServiceErrors();
		this.setShowEditDialog(false);
		this.setShowEditStudEnquiryDialog(false);
	}

	private String createTimeStamp() {
		Date now = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
		String timeStamp = sdf.format(now);
		return timeStamp;
	}

	private void attachAndAssociateFile(String fileExt, String timeStamp) {
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: attachAndAssociateFile - FILE TS: " + timeStamp);
		if (this.getAddDocEistream() == null || this.getAddDocEistream().getResult() == null) {
			logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: attachAndAssociateFile - this.getAddDocEistream() or this.getAddDocEistream().getResult() IS NULL");
		}
		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: attachAndAssociateFile - object Id is: " + this.getAddDocEistream().getResult().getObjectId());
		this.getAddDocEistream().getParameters().getAddDocEistream().setFileName(timeStamp);
		this.getAddDocEistream().getParameters().getAddDocEistream().setFileExtension(fileExt);
		this.getAddDocEistream().refresh();
		if (this.getAddDocEistream().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getSelectedEDMImage().setAnnot("N");
			this.getSelectedEDMImage().setAttachment_type_code(this.getAddDocEistream().getParameters().getAddDocEistream().getFileExtension());
			this.getSelectedEDMImage().setBatch_id("");
			this.getSelectedEDMImage().setBatch_type_code("");
			this.getSelectedEDMImage().setDocument_name(this.getAddDocEistream().getParameters().getAddDocEistream().getFileName());
			this.getSelectedEDMImage().setDocument_type_code((String) this.getHiddenDocType().getValue());
			this.getSelectedEDMImage().setEnvelope_id("");
			this.getSelectedEDMImage().setObject_id(this.getAddDocEistream().getResult().getObjectId());
			this.getSelectedEDMImage().setDocument_type_count("1");
			this.getSelectedEDMImage().setRaw_data_id("");
			this.getSelectedEDMImage().setReq_original("N");
			this.getSelectedEDMImage().setRescan("N");
			this.getSelectedEDMImage().setRescan_req("N");
			this.getSelectedEDMImage().setScan_date(this.getToday("yyyy-MM-dd HH:mm:ss.S"));
			this.getSelectedEDMImage().setSession_code((String) this.getAvailableSessionsSelectOneMenu().getValue());
			this.getSelectedEDMImage().setSource_db("S");
			this.getSelectedEDMImage().setViewed_doc("N");
			this.getSelectedEDMImage().setUpload_date("");
			this.getAssociateImage().getParameters().getAssociateImage().setStud_ref_no_in(this.getStud_ref_no());
			this.updateAssociateParameters();
			this.associate(false);
			logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: attachAndAssociateFile - RESET PARAMETERS");
			this.getAddDocEistream().getParameters().getAddDocEistream().setSession("");
			this.getAssociateImage().getParameters().getAssociateImage().setStud_ref_no_in("");
			this.getHiddenDocType().setValue("");
		}
	}

	private void copyFile(String destination) {
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: copyFile");
		try {
			BufferedInputStream bis = new BufferedInputStream(this.getAttachFileItem().getInputStream());
			BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(destination)));
			int b;
			while ((b = bis.read()) != -1) {
				bos.write(b);
			}
			bis.close();
			bos.close();
		} catch (IOException e) {
			log(e);
		}
	}

	private void associate(boolean caseworkerRequest) {
		// logger.logInfo("Method: associate");
		logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: associate");
		if (!this.getAssociateImage().getParameters().getAssociateImage().getStud_ref_no_in().equals(this.getStud_ref_no())) {
			logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: associate - CALLING SERVICE ...");
			this.getAssociateImage().refresh();
		} else {
			if (caseworkerRequest) {
				logger.logError("You cannot associate a students image to themselves.");
				this.createMessage("EDM", "error", "You cannot associate a students image to themselves.");
			} else {
				logger.logInfo("SRN: " + this.getStud_ref_no() + " " + "Method: associate - CALLING SERVICE");
				this.getAssociateImage().refresh();
			}
		}
		this.getAssociateImage().getParameters().getAssociateImage().setStud_ref_no_in(null);
	}

	private void updateSelectedEDMImageBean(String uniqueEDMImageId) {
		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: updateSelectedEDMImageBean");
		int imageCount;
		if (this.getGetEDMImages().getResult().getEDMImages() != null) {
			imageCount = this.getGetEDMImages().getResult().getEDMImages().length;
		} else {
			imageCount = 0;
		}

		for (int i = 0; i < imageCount; i++) {
			if (uniqueEDMImageId != null && uniqueEDMImageId.equalsIgnoreCase(this.getGetEDMImages().getResult().getEDMImages()[i].getUnique_id())) {
				com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmimages_wsd.EDMImage edmImage = this.getGetEDMImages().getResult().getEDMImages()[i];
				logger.logDebug("Unique Id being processed: " + edmImage.getUnique_id());
				logger.logDebug("Viewed property is: " + edmImage.getViewed_doc());
				this.getSelectedEDMImage().setAnnot(edmImage.getAnnot());
				this.getSelectedEDMImage().setAttachment_type_code(edmImage.getAttachment_type_code());
				this.getSelectedEDMImage().setBatch_id(edmImage.getBatch_id());
				this.getSelectedEDMImage().setBatch_type_code(edmImage.getBatch_type_code());
				this.getSelectedEDMImage().setDocument_name(edmImage.getDocument_name());
				this.getSelectedEDMImage().setDocument_type_code(edmImage.getDocument_type_code());
				this.getSelectedEDMImage().setDocument_type_count(edmImage.getDocument_type_count());
				this.getSelectedEDMImage().setEnvelope_id(edmImage.getEnvelope_id());
				this.getSelectedEDMImage().setObject_id(edmImage.getObject_id());
				this.getSelectedEDMImage().setRaw_data_id(edmImage.getRaw_data_id());
				this.getSelectedEDMImage().setReq_original(edmImage.getReq_original());
				this.getSelectedEDMImage().setRescan(edmImage.getRescan());
				this.getSelectedEDMImage().setRescan_req(edmImage.getRescan_req());
				this.getSelectedEDMImage().setRescan_req_id(edmImage.getRescan_request_id());
				this.getSelectedEDMImage().setScan_date(edmImage.getScan_date());
				this.getSelectedEDMImage().setSession_code(edmImage.getSession_code());
				this.getSelectedEDMImage().setSource_db(edmImage.getSource_db());
				this.getSelectedEDMImage().setUpload_date(edmImage.getUpload_date());
				this.getSelectedEDMImage().setViewed_doc(edmImage.getViewed_doc());
			}
		}
	}

	private void updatePickListParameters(String pickTypeCode) {
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setPick_type_code(pickTypeCode);
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setBatch_id(this.getSelectedEDMImage().getBatch_id());
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setEnvelope_id(this.getSelectedEDMImage().getEnvelope_id());
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setDocument_type_code(this.getSelectedEDMImage().getDocument_type_code());
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setDocument_type_count(this.getSelectedEDMImage().getDocument_type_count());
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setCw_req("SGAS");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setStud_ref_no(this.getStud_ref_no());
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setSlc_reference_no("");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setStud_surname("");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setPost_code("");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setAddr_l1("");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setInst_name("");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setCourse_name("");
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setObject_id(this.getSelectedEDMImage().getObject_id());
		getInsertPickList().getParameters().getInsertPickList().getPickListRequest().setDbase_flag(this.getSelectedEDMImage().getSource_db());
	}

	private void resetServiceErrors() {
		logger.logDebug("Method: resetServiceErrors");
		this.getAssociateImage().getResult().setError_boolean("false");
		this.getAssociateImage().getResult().setError_text("");
		this.getGetFileFromEistream().getResult().setError_boolean("false");
		this.getGetFileFromEistream().getResult().setError_text("");
		this.getUpdateEDMImage().getResult().setError_boolean("false");
		this.getUpdateEDMImage().getResult().setError_text("");
	}

	private String getUniqueId() {
		return PortalServlet.getCurrentRequest().getParameter("uniqueId1");
	}

	private String getEnquiryId() {
		return PortalServlet.getCurrentRequest().getParameter("enquiryId");
	}

	private String getToday(String pattern) {
		Date dNow = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat(pattern);
		String date_out = formatter.format(dNow);
		return date_out;
	}

	private void resetClientSideMessaging() {
		logger.logDebug("Method: resetClientSideMessaging");
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		logger.logDebug("Method: createMessage");
		logger.logDebug("Message is: " + message);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}

	/**
	 * call getGetEDMImages().refresh() and populate list for viewing in table
	 */
	private void refreshGetEDMImagesAndPopulateList() {
		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: refreshGetEDMImagesAndPopulateList");
		getGetEDMImages().refresh();
		populateEdmImagesList();
	}

	/**
	 * Update the properties of the image/document that was just clicked on to be viewed without needing to make another
	 * call to re-retrieve data from DB (meaning ordering of rows will remain in-tact). (Ranj Benning - CR197)
	 */
	private void updateSelectedRowInImageList(String uniqueEDMImageId) {
		logger.logDebug("Method: updateSelectedRowInImageList");
		for (int i = 0; i < getEeDMImageList().size(); i++) {
			SelectedEDMImage tmpSelectedEDMImage = getEeDMImageList().get(i);
			if (tmpSelectedEDMImage.getUnique_id().equals(uniqueEDMImageId)) {
				tmpSelectedEDMImage.setCss_style(getCSSStyleFor(uniqueEDMImageId)); // highlight selected row in images
																					// list
				tmpSelectedEDMImage.setViewed_doc("Y"); // set viewed property of selected row to 'Y'
			}
		}
	}

	/**
	 * populate the EDM images list from result returned from getGetEDMImages
	 * 
	 * @preconditions call getGetEDMImages().refresh();
	 */
	private void populateEdmImagesList() {

		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: populateEdmImagesList");
		// clean list before populating it
		getEeDMImageList().clear();

		if (getGetEDMImages() == null || getGetEDMImages().getResult() == null || getGetEDMImages().getResult().getEDMImages() == null) {
			logger.logDebug("No Images Found ...");
		} else {
			// get edm images from WS and put them on list so that it's easier to iterate
			List<EDMImage> edmImagesResult = Arrays.asList(getGetEDMImages().getResult().getEDMImages());
			for (EDMImage tempEDMImage : edmImagesResult) {
				getEeDMImageList().add(createSelectedEDMImageFrom(tempEDMImage));
			}
		}
	}

	/**
	 * map values from eDMImage to SelectedEDMImage
	 * 
	 * @param eDMImage
	 * @return
	 */
	private SelectedEDMImage createSelectedEDMImageFrom(EDMImage eDMImage) {
		logger.logDebug("SRN: " + this.getStud_ref_no() + " " + "Method: createSelectedEDMImageFrom - Unique ID: " + eDMImage.getUnique_id());
		SelectedEDMImage selectedEDMImage = new SelectedEDMImage();
		this.getFacesContext().getExternalContext().getRequestHeaderMap();
		selectedEDMImage.setScan_date(eDMImage.getScan_date());
		selectedEDMImage.setSession_code(eDMImage.getSession_code());
		selectedEDMImage.setDocument_name(eDMImage.getDocument_type_name());
		selectedEDMImage.setAttachment_type_code(eDMImage.getAttachment_type_code());
		selectedEDMImage.setViewed_doc(eDMImage.getViewed_doc());
		selectedEDMImage.setAnnot(eDMImage.getAnnot());
		selectedEDMImage.setReq_original(eDMImage.getReq_original());
		selectedEDMImage.setRescan(eDMImage.getReq_original());
		selectedEDMImage.setRescan_req(eDMImage.getRescan_req());
		selectedEDMImage.setRescan_req_id(eDMImage.getRescan_request_id());
		selectedEDMImage.setSource_db(eDMImage.getSource_db());
		selectedEDMImage.setUnique_id(eDMImage.getUnique_id());
		selectedEDMImage.setCss_style(getCSSStyleFor(eDMImage.getUnique_id()));
		return selectedEDMImage;
	}

	/***
	 * add unique row id to the selectedRowsQueue to keep track of what rows have been selected in order to highlight
	 * them properly. addition will happen only if rowUniqueId is not already at head of queue.
	 * 
	 * </br>
	 * five shades of red CR
	 * 
	 * @param rowUniqueId
	 */
	private void addSelectedRowIdtoQueue(String rowUniqueId) {
		logger.logDebug("Method: addSelectedRowIdtoQueue - value of rowUniqueId is: " + rowUniqueId);
		/**
		 * if no rowUniqueId is passed then don't add anything.
		 */
		if (StringUtils.isEmpty(rowUniqueId))
			return;

		if (selectedRowsQueue.isEmpty()) {
			selectedRowsQueue.add(rowUniqueId);
		} else if (!StringUtils.equals(getSelectedRowsReversedOrder().get(FIRST_OBJECT), rowUniqueId)) {
			/**
			 * check if that it's not on top of the queue otherwise it removes the last element until the entire queue
			 * is populated with the same row id.
			 */
			selectedRowsQueue.add(rowUniqueId);
		}
		logger.logDebug("selectedRowsQueue size following added row is: " + selectedRowsQueue.size());
	}

	/**
	 * Checks flag specifying whether to show different shades OR if a single shade is returned to highlight selected
	 * documents. (Ranj Benning - CR197)
	 */
	private String getCSSStyleFor(String rowUniqueId) {
		if (IS_FIVE_SHADES) {
			return getFiveShadesCSSStyleFor(rowUniqueId);
		} else {
			return getSingleShadeCSSStyleFor(rowUniqueId);
		}
	}

	/** Returns the single shade CSS style for highlighting the row that has been selected. (Ranj Benning - CR197) */
	private String getSingleShadeCSSStyleFor(String rowUniqueId) {
		/*
		 * if (selectedRowsQueue.contains(rowUniqueId)) { return SINGLE_SHADE_SELECTED_ROW_CSS_STYLE; }
		 */

		if (this.getHighlightSelectedRowBean().getSelectedRowsQueueCache().contains(rowUniqueId)) {
			return SINGLE_SHADE_SELECTED_ROW_CSS_STYLE;
		}
		return StringUtils.EMPTY; // not in list
	}

	/**
	 * return the right CSS style for highlighting the row that has been selected. In general it will highlight it in
	 * strong red background colour, gradually fading
	 * 
	 * @param rowUniqueId
	 * @return
	 */
	private String getFiveShadesCSSStyleFor(String rowUniqueId) {
		List<String> selectedRows = getSelectedRowsReversedOrder();
		int indexOfSelectedRow = selectedRows.indexOf(rowUniqueId);
		if (indexOfSelectedRow < 0) {
			return StringUtils.EMPTY; // not in list
		}
		if (indexOfSelectedRow < FIVE_SHADES_SELECTED_ROW_CSS_STYLE.size()) {
			return FIVE_SHADES_SELECTED_ROW_CSS_STYLE.get(selectedRows.indexOf(rowUniqueId));
		}
		return FIVE_SHADES_TRAILING_SELECTED_ROW_CSS_STYLE; // fifth plus last selected entry
	}

	private List<String> getSelectedRowsReversedOrder() {
		List<String> selectedRowsReversedOrder = new ArrayList<String>();
		Object[] selectedRows = selectedRowsQueue.toArray();
		ArrayUtils.reverse(selectedRows);
		for (int currentRow = 0; currentRow < selectedRows.length; currentRow++) {
			selectedRowsReversedOrder.add((String) selectedRows[currentRow]);
		}
		return selectedRowsReversedOrder;
	}

	public com.webmethods.caf.edm.HighlightSelectedRow getHighlightSelectedRowBean() {
		if (highlightSelectedRowBean == null) {
			highlightSelectedRowBean = (com.webmethods.caf.edm.HighlightSelectedRow) resolveExpression("#{HighlightSelectedRowBean}");
		}

		resolveDataBinding(HIGHLIGHTSELECTEDROWBEAN_PROPERTY_BINDINGS, highlightSelectedRowBean, "highlightSelectedRowBean", false, false);
		return highlightSelectedRowBean;
	}

	/** *** *** *** *** *** *** *** *** *** *** *** *** *** *** *** *** **/
	/** STUDENT ENQUIRY **/
	/** *** *** *** *** *** *** *** *** *** *** *** *** *** *** *** *** **/

	private String paramSelectedEnquiryId = "";
	private String paramSelectedEnquiryType = "";
	private String paramSelectedSessionCode = "";
	private java.lang.Integer noOfStudentEnquiries;
	private java.lang.Boolean isStudentEnquiries = false;
	private java.lang.Boolean isViewClicked = false;

	public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquiriescountforsrn_wsd.GetStudEnquiriesCountForSRN_WSC getGetStudEnquiriesCountForSRN() {
		if (getStudEnquiriesCountForSRN == null) {
			getStudEnquiriesCountForSRN = (com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquiriescountforsrn_wsd.GetStudEnquiriesCountForSRN_WSC) resolveExpression(
					"#{GetStudEnquiriesCountForSRN}");
		}

		resolveDataBinding(GETSTUDENQUIRIESCOUNTFORSRN_PROPERTY_BINDINGS, getStudEnquiriesCountForSRN, "getStudEnquiriesCountForSRN", false, false);
		return getStudEnquiriesCountForSRN;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquiriesforsrn_wsd.GetStudEnquiriesForSRN_WSC getGetStudEnquiriesForSRN() {
		if (getStudEnquiriesForSRN == null) {
			getStudEnquiriesForSRN = (com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquiriesforsrn_wsd.GetStudEnquiriesForSRN_WSC) resolveExpression(
					"#{GetStudEnquiriesForSRN}");
		}

		resolveDataBinding(GETSTUDENQUIRIESFORSRN_PROPERTY_BINDINGS, getStudEnquiriesForSRN, "getStudEnquiriesForSRN", false, false);
		return getStudEnquiriesForSRN;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.SetEnquiryViewed_WSC getSetEnquiryViewed() {
		if (setEnquiryViewed == null) {
			setEnquiryViewed = (com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.SetEnquiryViewed_WSC) resolveExpression("#{SetEnquiryViewed}");
		}

		resolveDataBinding(SETENQUIRYVIEWED_PROPERTY_BINDINGS, setEnquiryViewed, "setEnquiryViewed", false, false);
		return setEnquiryViewed;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquirysupportinfo_wsd.GetStudEnquirySupportInfo_WSC getGetStudEnquirySupportInfo() {
		if (getStudEnquirySupportInfo == null) {
			getStudEnquirySupportInfo = (com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquirysupportinfo_wsd.GetStudEnquirySupportInfo_WSC) resolveExpression(
					"#{GetStudEnquirySupportInfo}");
		}

		resolveDataBinding(GETSTUDENQUIRYSUPPORTINFO_PROPERTY_BINDINGS, getStudEnquirySupportInfo, "getStudEnquirySupportInfo", false, false);
		return getStudEnquirySupportInfo;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getEnquiryOptionsDDProvider() {
		if (enquiryOptionsDDProvider == null) {
			enquiryOptionsDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{EnquiryOptionsDDProvider}");
		}

		resolveDataBinding(ENQUIRYOPTIONSDDPROVIDER_PROPERTY_BINDINGS, enquiryOptionsDDProvider, "enquiryOptionsDDProvider", false, false);
		return enquiryOptionsDDProvider;
	}

	private transient com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.updatestudentenquiry_wsd.UpdateStudentEnquiry_WSC updateStudentEnquiry = null;

	public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.updatestudentenquiry_wsd.UpdateStudentEnquiry_WSC getUpdateStudentEnquiry() {
		if (updateStudentEnquiry == null) {
			updateStudentEnquiry = (com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.updatestudentenquiry_wsd.UpdateStudentEnquiry_WSC) resolveExpression(
					"#{UpdateStudentEnquiry}");
		}

		resolveDataBinding(UPDATESTUDENTENQUIRY_PROPERTY_BINDINGS, updateStudentEnquiry, "updateStudentEnquiry", false, false);
		return updateStudentEnquiry;
	}

	public java.lang.String getSelectedEnquiryText() {
		return selectedEnquiryText;
	}

	public void setSelectedEnquiryText(java.lang.String selectedEnquiryText) {
		this.selectedEnquiryText = selectedEnquiryText;
	}

	public java.lang.String getSelectedEnquiryType() {
		return selectedEnquiryType;
	}

	public void setSelectedEnquiryType(java.lang.String selectedEnquiryType) {
		this.selectedEnquiryType = selectedEnquiryType;
	}

	public java.lang.String getSelectedSessionCode() {

		return selectedSessionCode;
	}

	public void setSelectedSessionCode(java.lang.String selectedSessionCode) {
		this.selectedSessionCode = selectedSessionCode;
	}

	public java.lang.Boolean getShowEditStudEnquiryDialog() {

		return showEditStudEnquiryDialog;
	}

	public void setShowEditStudEnquiryDialog(java.lang.Boolean showEditStudEnquiryDialog) {
		this.showEditStudEnquiryDialog = showEditStudEnquiryDialog;
	}

	public java.lang.Integer getNoOfStudentEnquiries() {

		return noOfStudentEnquiries;
	}

	public void setNoOfStudentEnquiries(java.lang.Integer noOfStudentEnquiries) {
		this.noOfStudentEnquiries = noOfStudentEnquiries;
	}

	public java.lang.Boolean getIsStudentEnquiries() {

		return isStudentEnquiries;
	}

	public void setIsStudentEnquiries(java.lang.Boolean isStudentEnquiries) {
		this.isStudentEnquiries = isStudentEnquiries;
	}

	public java.lang.Boolean getIsViewClicked() {

		return isViewClicked;
	}

	public void setIsViewClicked(java.lang.Boolean isViewClicked) {
		this.isViewClicked = isViewClicked;
	}

	private static final String[][] UPDATESTUDENTENQUIRY_PROPERTY_BINDINGS = new String[][] { { "#{updateStudentEnquiry.authCredentials.authenticationMethod}", "1" },
			{ "#{updateStudentEnquiry.authCredentials.requiresAuth}", "true" }, { "#{updateStudentEnquiry.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updateStudentEnquiry.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{updateStudentEnquiry.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentEnquiry.WSD:updateStudentEnquiry_WSD" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.getstudenquiriescountforsrn_wsd.GetStudEnquiriesCountForSRN_WSC getStudEnquiriesCountForSRN = null;
	private static final String[][] GETSTUDENQUIRIESFORSRN_PROPERTY_BINDINGS = new String[][] { { "#{getStudEnquiriesForSRN.authCredentials.authenticationMethod}", "1" },
			{ "#{getStudEnquiriesForSRN.authCredentials.requiresAuth}", "true" },
			{ "#{getStudEnquiriesForSRN.parameters.getStudEnquiriesForSRN.stud_ref_no}", "#{Edmdefaultviewview.stud_ref_no}" },
			{ "#{getStudEnquiriesForSRN.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudEnquiriesForSRN.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudEnquiriesForSRN.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentEnquiry.WSD:getStudEnquiriesForSRN_WSD" },
			{ "#{getStudEnquiriesForSRN.autoRefresh}", "false" }, };
	private static final String[][] GETSTUDENQUIRIESCOUNTFORSRN_PROPERTY_BINDINGS = new String[][] { { "#{getStudEnquiriesCountForSRN.authCredentials.authenticationMethod}", "1" },
			{ "#{getStudEnquiriesCountForSRN.authCredentials.requiresAuth}", "true" }, { "#{getStudEnquiriesCountForSRN.autoRefresh}", "true" },
			{ "#{getStudEnquiriesCountForSRN.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudEnquiriesCountForSRN.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudEnquiriesCountForSRN.endpointAddress}",
					"#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentEnquiry.WSD:getStudEnquiriesCountForSRN_WSD" },
			{ "#{getStudEnquiriesCountForSRN.parameters.getStudEnquiriesCountForSRN.stud_ref_no}", "#{Edmdefaultviewview.stud_ref_no}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getstudentmessage_wsd.GetStudentMessage_WSC getStudentMessage = null;
	private static final String[][] GETSTUDENTMESSAGE_PROPERTY_BINDINGS = new String[][] { { "#{getStudentMessage.authCredentials.authenticationMethod}", "1" },
			{ "#{getStudentMessage.authCredentials.requiresAuth}", "true" }, { "#{getStudentMessage.autoRefresh}", "false" },
			{ "#{getStudentMessage.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentMessages.WSD:getStudentMessage_WSD" },
			{ "#{getStudentMessage.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentMessage.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentMessage.parameters.getStudentMessage.stud_ref_no_in}", "#{Edmdefaultviewview.stud_ref_no}" }, };
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider studentMessagesProvider = null;
	private static final String[][] STUDENTMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{StudentMessagesProvider.rowType}", "com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getstudentmessage_wsd.StudentMessages" },
			{ "#{StudentMessagesProvider.rowVariable}", "studentMessage" }, { "#{StudentMessagesProvider.rowIdBinding}", "#{studentMessage.stud_ref_no}" },
			{ "#{StudentMessagesProvider.array}", "#{Edmdefaultviewview.getStudentMessage.result.studentMessages}" }, };
	private java.lang.Boolean showMessageTable;
	private transient com.webmethods.caf.EditSelectedMessage editSelectedMessage = null;
	private static final String[][] EDITSELECTEDMESSAGE_PROPERTY_BINDINGS = new String[][] {};
	private transient com.webmethods.caf.Transaction transaction = null;
	private static final String[][] TRANSACTION_PROPERTY_BINDINGS = new String[][] {};
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage_WSC updateStudentMessage = null;
	private static final String[][] UPDATESTUDENTMESSAGE_PROPERTY_BINDINGS = new String[][] { { "#{updateStudentMessage.authCredentials.authenticationMethod}", "1" },
			{ "#{updateStudentMessage.authCredentials.requiresAuth}", "true" }, { "#{updateStudentMessage.autoRefresh}", "false" },
			{ "#{updateStudentMessage.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentMessages.WSD:updateStudentMessage" },
			{ "#{updateStudentMessage.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updateStudentMessage.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private transient com.webmethods.caf.SelectedMsg selectedMsg = null;
	private static final String[][] SELECTEDMSG_PROPERTY_BINDINGS = new String[][] {};
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.GetMessageMenuInfo_WSC getMessageMenuInfo = null;
	private static final String[][] GETMESSAGEMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getMessageMenuInfo.authCredentials.authenticationMethod}", "1" },
			{ "#{getMessageMenuInfo.authCredentials.requiresAuth}", "true" }, { "#{getMessageMenuInfo.autoRefresh}", "false" },
			{ "#{getMessageMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentMessages.WSD:getMessageMenuInfo_WSD" },
			{ "#{getMessageMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getMessageMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider messageSubjectDDProvider = null;
	private static final String[][] MESSAGESUBJECTDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{messageSubjectDDProvider.rowVariable}", "messageSubjectDD" },
			{ "#{messageSubjectDDProvider.valueBinding}", "#{messageSubjectDD.value}" }, { "#{messageSubjectDDProvider.labelBinding}", "#{messageSubjectDD.label}" },
			{ "#{messageSubjectDDProvider.array}", "#{Edmdefaultviewview.getMessageMenuInfo.result.messageSubjectDD}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.addstudentmessage.AddStudentMessage_WSC addStudentMessage = null;
	private static final String[][] ADDSTUDENTMESSAGE_PROPERTY_BINDINGS = new String[][] { { "#{addStudentMessage.authCredentials.authenticationMethod}", "1" },
			{ "#{addStudentMessage.authCredentials.requiresAuth}", "true" }, { "#{addStudentMessage.autoRefresh}", "false" },
			{ "#{addStudentMessage.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentMessages.WSD:addStudentMessage" },
			{ "#{addStudentMessage.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addStudentMessage.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

	/**
	 * Action Event Handler for the control with id='viewEnquiryLink'
	 */
	public String viewEnquiryLink() {
		String paramSelectedEnquiryText = PortalServlet.getCurrentRequest().getParameter("enquiryText");
		setSelectedEnquiryText(paramSelectedEnquiryText);
		String enquiryId = getEnquiryId();
		String userId = getUserId();
		this.isViewClicked = true;
		logger.logDebug("Selected enquiry id is: " + enquiryId);
		this.getSetEnquiryViewed().getParameters().getSetViewed().setEnquiry_id_in(enquiryId);
		this.getSetEnquiryViewed().getParameters().getSetViewed().setUser_id_in(userId);
		this.getSetEnquiryViewed().refresh();
		this.getGetStudEnquiriesForSRN().refresh();
		return null;
	}

	private String getUserId() {
		String userId = "";
		if (this.getFacesContext() != null && this.getFacesContext().getExternalContext() != null && this.getFacesContext().getExternalContext().getUserPrincipal() != null
				&& this.getFacesContext().getExternalContext().getUserPrincipal().getName() != null) {
			userId = this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase();
		}
		return userId;
	}

	/**
	 * Action Event Handler for the control with id='editEnquiryLink'
	 */
	public String editEnquiryLink() {
		paramSelectedEnquiryId = PortalServlet.getCurrentRequest().getParameter("enquiryId");
		paramSelectedEnquiryType = PortalServlet.getCurrentRequest().getParameter("enquiryType");
		paramSelectedSessionCode = PortalServlet.getCurrentRequest().getParameter("sessionYear");
		logger.logDebug("Selected enquiry id is: " + paramSelectedEnquiryId);
		logger.logDebug("Selected enquiry type is: " + paramSelectedEnquiryType);
		logger.logDebug("Selected session code is: " + paramSelectedSessionCode);
		this.setShowEditStudEnquiryDialog(true);
		this.selectedEnquiryType = paramSelectedEnquiryType;
		this.selectedSessionCode = paramSelectedSessionCode;
		return null;
	}

	/**
	 * Action Event Handler for the control with id='applyStudEnquiryUpdatesButton'
	 */
	public String applyStudEnquiryUpdatesButton() {
		logger.logDebug("Selected enquiry type is: " + this.getSelectedEnquiryType());
		logger.logDebug("Selected session code adjustment is: " + this.getSelectedSessionCode());
		logger.logDebug("Current session code is: " + this.getGetStudEnquirySupportInfo().getResult().getCurrentSession());
		Integer currentSession = Integer.parseInt(this.getGetStudEnquirySupportInfo().getResult().getCurrentSession());
		Integer selectedSessionCodeAdjustment = Integer.parseInt(this.getSelectedSessionCode());
		Integer selectedSession = currentSession + selectedSessionCodeAdjustment;
		String userId = getUserId();
		logger.logDebug("Selected session is: " + selectedSession);
		logger.logDebug("Selected enquiry Id is: " + paramSelectedEnquiryId);
		this.getUpdateStudentEnquiry().getParameters().getUpdateStudentEnquiry().setEnquiry_id_in(paramSelectedEnquiryId);
		this.getUpdateStudentEnquiry().getParameters().getUpdateStudentEnquiry().setEnquiry_option_id_in(this.getSelectedEnquiryType());
		this.getUpdateStudentEnquiry().getParameters().getUpdateStudentEnquiry().setSession_code_in(selectedSession.toString());
		this.getUpdateStudentEnquiry().getParameters().getUpdateStudentEnquiry().setUser_id_in(userId);
		this.getUpdateStudentEnquiry().refresh();
		this.getStudEnquiriesForSRN.refresh();
		return null;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getstudentmessage_wsd.GetStudentMessage_WSC getGetStudentMessage() {
		if (getStudentMessage == null) {
			getStudentMessage = (com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getstudentmessage_wsd.GetStudentMessage_WSC) resolveExpression(
					"#{GetStudentMessage}");
		}

		resolveDataBinding(GETSTUDENTMESSAGE_PROPERTY_BINDINGS, getStudentMessage, "getStudentMessage", false, false);
		return getStudentMessage;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getStudentMessagesProvider() {
		if (studentMessagesProvider == null) {
			studentMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{StudentMessagesProvider}");
		}

		resolveDataBinding(STUDENTMESSAGESPROVIDER_PROPERTY_BINDINGS, studentMessagesProvider, "studentMessagesProvider", false, false);
		return studentMessagesProvider;
	}

	public java.lang.Boolean getShowMessageTable() {

		return showMessageTable;
	}

	public void setShowMessageTable(java.lang.Boolean showMessageTable) {
		this.showMessageTable = showMessageTable;
	}

	public com.webmethods.caf.EditSelectedMessage getEditSelectedMessage() {
		if (editSelectedMessage == null) {
			editSelectedMessage = (com.webmethods.caf.EditSelectedMessage) resolveExpression("#{editSelectedMessage}");
		}

		resolveDataBinding(EDITSELECTEDMESSAGE_PROPERTY_BINDINGS, editSelectedMessage, "editSelectedMessage", false, false);
		return editSelectedMessage;
	}

	public com.webmethods.caf.Transaction getTransaction() {
		if (transaction == null) {
			transaction = (com.webmethods.caf.Transaction) resolveExpression("#{transaction}");
		}

		resolveDataBinding(TRANSACTION_PROPERTY_BINDINGS, transaction, "transaction", false, false);
		return transaction;
	}

}