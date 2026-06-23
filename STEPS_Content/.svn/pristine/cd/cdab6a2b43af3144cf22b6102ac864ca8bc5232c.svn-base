package com.webmethods.caf.shellletters;

import java.util.ArrayList;

import com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.shellLetters;
import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectorySession;
import com.webmethods.sc.directory.IDirectoryUser;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */

@ManagedBean(name = "ShellLettersDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "ShellLetters/default", beanType = BeanType.PAGE)
public class ShellLettersDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.shellletters.ShellLetters shellLetters = null;
	private com.webmethods.caf.shellletters.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.shellletters.MyFilesBean myFilesBean = null;
	private java.lang.Boolean myFilesPresent;
	private java.lang.String stud_ref_no;
	private java.lang.String stud_session_id;
	private java.lang.String stud_crse_year_id;
	private java.lang.String userName;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC getLatestStudAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.GetShellConfig_WSC getShellConfig = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshelllist_wsd.GetShellList_WSC getShellList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.GetCatShellList_WSC getCatShellList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.AttachShellEDM_WSC attachShellEDM = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.UnattachedFiles_WSC unattachedFiles = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.DeleteFile_WSC deleteFile = null;
	private java.util.ArrayList<com.webmethods.caf.shellletters.CatShellList> shellLetterList = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider letterListProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider myfilesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MYFILESBEAN_PROPERTY_BINDINGS = new String[][] { { "#{myFilesBean.fullName}", "#{myfile.fullName}" } };
	private static final String[][] SHELLLETTERLIST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DELETEFILE_REFRESHMYFILES_PROPERTY_BINDINGS = new String[][] { { "#{ShellLettersDefaultviewView.deleteFile.refresh}", null },
			{ "#{ShellLettersDefaultviewView.refreshMyFiles}", null } };
	private static final String[][] LETTERLISTPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{letterListProvider.rowType}", "com.webmethods.caf.shellletters.CatShellList" },
			{ "#{letterListProvider.rowVariable}", "shellLetterList" }, { "#{letterListProvider.rowIdBinding}", "#{shellLetterList.row_id}" },
			{ "#{letterListProvider.list}", "#{ShellLettersDefaultviewView.shellLetterList}" }, { "#{letterListProvider.parentIdBinding}", "#{shellLetterList.parentId}" }, };
	private static final String[][] MYFILESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{myfilesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.MyFile" },
			{ "#{myfilesProvider.rowVariable}", "myfile" }, { "#{myfilesProvider.rowIdBinding}", "#{myfile.fullName}" },
			{ "#{myfilesProvider.array}", "#{ShellLettersDefaultviewView.unattachedFiles.result.myfiles}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETLATESTSTUDADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{getLatestStudAddress.authCredentials.requiresAuth}", "true" },
			{ "#{getLatestStudAddress.autoRefresh}", "false" },
			{ "#{getLatestStudAddress.parameters.getLatestStudAddress.stud_ref_no_in}", "#{ShellLettersDefaultviewView.stud_ref_no}" },
			{ "#{getLatestStudAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getLatestStudAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getLatestStudAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getLatestStudAddress_WSD" }, };
	private static final String[][] GETSHELLCONFIG_PROPERTY_BINDINGS = new String[][] { { "#{getShellConfig.authCredentials.requiresAuth}", "true" },
			{ "#{getShellConfig.useCache}", "false" }, { "#{getShellConfig.autoRefresh}", "false" },
			{ "#{getShellConfig.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getShellConfig.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getShellConfig.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:getShellConfig_WSD" }, };
	private static final String[][] GETSHELLLIST_PROPERTY_BINDINGS = new String[][] { { "#{getShellList.authCredentials.requiresAuth}", "true" },
			{ "#{getShellList.useCache}", "false" }, { "#{getShellList.autoRefresh}", "false" },
			{ "#{getShellList.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getShellList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getShellList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:getShellList_WSD" }, };
	private static final String[][] GETCATSHELLLIST_PROPERTY_BINDINGS = new String[][] { { "#{getCatShellList.authCredentials.requiresAuth}", "true" },
			{ "#{getCatShellList.autoRefresh}", "false" }, { "#{getCatShellList.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getCatShellList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCatShellList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:getShellCatList_WSD" }, };
	private static final String[][] ATTACHSHELLEDM_PROPERTY_BINDINGS = new String[][] { { "#{attachShellEDM.authCredentials.requiresAuth}", "true" },
			{ "#{attachShellEDM.autoRefresh}", "false" }, { "#{attachShellEDM.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{attachShellEDM.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{attachShellEDM.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:attachShellEDM_WSD" }, };
	private static final String[][] UNATTACHEDFILES_PROPERTY_BINDINGS = new String[][] { { "#{unattachedFiles.authCredentials.requiresAuth}", "true" },
			{ "#{unattachedFiles.parameters.unattachedFiles.directory_in}",
					"#{ShellLettersDefaultviewView.getShellConfig.result.shellconfig.shell_server_target_out}#{facesContext.externalContext.userPrincipal.name}/shells/" },
			{ "#{unattachedFiles.parameters.unattachedFiles.stud_ref_no_in}", "#{ShellLettersDefaultviewView.stud_ref_no}" }, { "#{unattachedFiles.useCache}", "false" },
			{ "#{unattachedFiles.autoRefresh}", "false" }, { "#{unattachedFiles.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{unattachedFiles.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{unattachedFiles.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:unattachedFiles_WSD" }, };
	private static final String[][] DELETEFILE_PROPERTY_BINDINGS = new String[][] { { "#{deleteFile.authCredentials.requiresAuth}", "true" },
			{ "#{deleteFile.parameters.deleteFile.filename}", "#{myfile.fullName}" }, { "#{deleteFile.useCache}", "false" },
			{ "#{deleteFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{deleteFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{deleteFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:deleteFile_WSD" }, };
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.GetCESBFlags_WSC getCESBFlags = null;
	private static final String[][] GETCESBFLAGS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCESBFlags.authCredentials.authenticationMethod}", "1"},
		{"#{getCESBFlags.authCredentials.requiresAuth}", "true"},
		{"#{getCESBFlags.autoRefresh}", "false"},
		{"#{getCESBFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getCESBFlags_WSD"},
		{"#{getCESBFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCESBFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCESBFlags.parameters.getCESBFlags.stud_ref_no_in}", "#{ShellLettersDefaultviewView.stud_ref_no}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC getPersonalDetails = null;
	private static final String[][] GETPERSONALDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPersonalDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getPersonalDetails.authCredentials.requiresAuth}", "true"},
		{"#{getPersonalDetails.autoRefresh}", "false"},
		{"#{getPersonalDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getPersonalDetails_WSD"},
		{"#{getPersonalDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPersonalDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPersonalDetails.parameters.getPersonalDetails.stud_session_id}", "#{ShellLettersDefaultviewView.stud_session_id}"},
	};
	private transient caf.war.STEPS_UI_ShellLetters.CesbFlags cesbFlags = null;
	private static final String[][] CESBFLAGS_PROPERTY_BINDINGS = new String[][] {
	};
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	/*********************************************************************************************************************************************
	 * private static final String[][] SHELLLETTERLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
	 * {"#{shellLetterListProvider.rowType}", "com.webmethods.caf.shellletters.CatShellList"},
	 * {"#{shellLetterListProvider.rowIdBinding}", "#{shellLetterList.row_id}"}, {"#{shellLetterListProvider.list}",
	 * "#{ShellLettersDefaultviewView.shellLetterList}"}, {"#{shellLetterListProvider.parentIdBinding}",
	 * "#{shellLetterList.parentId}"}, {"#{shellLetterListProvider.rowVariable}", "ShellLetterList"},
	 * {"#{shellLetterListProvider.list.list}", "#{ShellLettersDefaultviewView.shellLetterList}"}, };
	 */

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.setMyFilesPresent(true);
			this.getGetShellConfig().refresh();
			this.getGetShellList().refresh();
			this.updateVariables();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.shellletters.ShellLetters getShellLetters() {
		if (shellLetters == null) {
			shellLetters = (com.webmethods.caf.shellletters.ShellLetters) resolveExpression("#{ShellLetters}");
		}
		return shellLetters;
	}

	public com.webmethods.caf.shellletters.MyFilesBean getMyFilesBean() {
		if (myFilesBean == null) {
			myFilesBean = (com.webmethods.caf.shellletters.MyFilesBean) resolveExpression("#{myFilesBean}");
		}

		resolveDataBinding(MYFILESBEAN_PROPERTY_BINDINGS, myFilesBean, "myFilesBean", false, false);
		return myFilesBean;
	}

	public java.lang.Boolean getMyFilesPresent() {

		return myFilesPresent;
	}

	public void setMyFilesPresent(java.lang.Boolean myFilesPresent) {
		this.myFilesPresent = myFilesPresent;
	}

	public com.webmethods.caf.shellletters.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.shellletters.ClientSideError) resolveExpression("#{ClientSideError}");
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

	public java.lang.String getUserName() {

		return userName;
	}

	public void setUserName(java.lang.String userName) {
		this.userName = userName;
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

	public java.util.ArrayList<com.webmethods.caf.shellletters.CatShellList> getShellLetterList() {
		if (shellLetterList == null) {
			shellLetterList = new java.util.ArrayList<com.webmethods.caf.shellletters.CatShellList>();
		}

		resolveDataBinding(SHELLLETTERLIST_PROPERTY_BINDINGS, shellLetterList, "shellLetterList", false, false);
		return shellLetterList;
	}

	public void setShellLetterList(java.util.ArrayList<com.webmethods.caf.shellletters.CatShellList> shellLetterList) {
		this.shellLetterList = shellLetterList;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC getGetLatestStudAddress() {
		if (getLatestStudAddress == null) {
			getLatestStudAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC) resolveExpression(
					"#{GetLatestStudAddress}");
		}

		resolveDataBinding(GETLATESTSTUDADDRESS_PROPERTY_BINDINGS, getLatestStudAddress, "getLatestStudAddress", false, false);
		return getLatestStudAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.GetShellConfig_WSC getGetShellConfig() {
		if (getShellConfig == null) {
			getShellConfig = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.GetShellConfig_WSC) resolveExpression("#{GetShellConfig}");
		}

		resolveDataBinding(GETSHELLCONFIG_PROPERTY_BINDINGS, getShellConfig, "getShellConfig", false, false);
		return getShellConfig;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshelllist_wsd.GetShellList_WSC getGetShellList() {
		if (getShellList == null) {
			getShellList = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshelllist_wsd.GetShellList_WSC) resolveExpression("#{GetShellList}");
		}

		resolveDataBinding(GETSHELLLIST_PROPERTY_BINDINGS, getShellList, "getShellList", false, false);
		return getShellList;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.GetCatShellList_WSC getGetCatShellList() {
		if (getCatShellList == null) {
			getCatShellList = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.GetCatShellList_WSC) resolveExpression("#{GetCatShellList}");
		}

		resolveDataBinding(GETCATSHELLLIST_PROPERTY_BINDINGS, getCatShellList, "getCatShellList", false, false);
		return getCatShellList;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.AttachShellEDM_WSC getAttachShellEDM() {
		if (attachShellEDM == null) {
			attachShellEDM = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.AttachShellEDM_WSC) resolveExpression("#{AttachShellEDM}");
		}

		resolveDataBinding(ATTACHSHELLEDM_PROPERTY_BINDINGS, attachShellEDM, "attachShellEDM", false, false);
		return attachShellEDM;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.UnattachedFiles_WSC getUnattachedFiles() {
		if (unattachedFiles == null) {
			unattachedFiles = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.UnattachedFiles_WSC) resolveExpression("#{UnattachedFiles}");
		}

		resolveDataBinding(UNATTACHEDFILES_PROPERTY_BINDINGS, unattachedFiles, "unattachedFiles", false, false);
		return unattachedFiles;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.DeleteFile_WSC getDeleteFile() {
		if (deleteFile == null) {
			deleteFile = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.DeleteFile_WSC) resolveExpression("#{DeleteFile}");
		}

		resolveDataBinding(DELETEFILE_PROPERTY_BINDINGS, deleteFile, "deleteFile", false, false);
		return deleteFile;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getLetterListProvider() {
		if (letterListProvider == null) {
			letterListProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider) resolveExpression("#{LetterListProvider}");
		}

		resolveDataBinding(LETTERLISTPROVIDER_PROPERTY_BINDINGS, letterListProvider, "letterListProvider", false, false);
		return letterListProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getMyfilesProvider() {
		if (myfilesProvider == null) {
			myfilesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{MyfilesProvider}");
		}

		resolveDataBinding(MYFILESPROVIDER_PROPERTY_BINDINGS, myfilesProvider, "myfilesProvider", false, false);
		return myfilesProvider;
	}

	public String createClientSideMessage() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;
	}

	public String attachShell() {
		String userDirectoryName = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		String serverTargetDirectory = this.getGetShellConfig().getResult().getShellconfig().getShell_server_target_out();
		String fileExt = this.getGetShellConfig().getResult().getShellconfig().getShell_type_out();
		String filename = this.getMyFilesBean().getFullName().substring(serverTargetDirectory.length() + userDirectoryName.length() + "shells/".length() + 1,
				this.getMyFilesBean().getFullName().length() - (fileExt.length() + 1));
		this.getAttachShellEDM().getParameters().getAttachShellEDM().setEistreamUser(userDirectoryName);
		this.getAttachShellEDM().getParameters().getAttachShellEDM().setFileExtension(fileExt);
		this.getAttachShellEDM().getParameters().getAttachShellEDM().setFileName(filename);
		this.getAttachShellEDM().getParameters().getAttachShellEDM().setStud_ref_no_in(this.getStud_ref_no());
		this.getAttachShellEDM().getParameters().getAttachShellEDM().setStud_session_id_in(this.getStud_session_id());
		this.getAttachShellEDM().refresh();
		this.getMyFilesBean().setFullName("");
		this.refreshMyFiles();
		return null;
	}

	public String deleteFile_refreshMyFiles() {
		resolveDataBinding(DELETEFILE_REFRESHMYFILES_PROPERTY_BINDINGS, this, "deleteFile_refreshMyFiles.this", true, false);
		return null;
	}

	public String refreshMyFiles() {
		this.getUnattachedFiles().refresh();
		this.checkMyFiles();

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
		updateVariables();
		if (this.isNotAsyncCall()) {
			this.getGetShellConfig().refresh();
			this.getGetShellList().refresh();
			this.getGetLatestStudAddress().refresh();
			this.getGetCatShellList().refresh(); // New
			this.getGetCESBFlags().refresh();
			this.getGetPersonalDetails().refresh();
			this.updateCESBVariables();
			createShellLetterList();
			
			log("*****************Printing Address Details***************");
			log("Address 1 " + this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L1());
			log("Address 2 " + this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L2());
			log("Address 3 " + this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L3());
			log("Address 4 " + this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L4());
			
			refreshMyFiles();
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
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.getGetShellConfig().getResult().setError_boolean("false");
		this.getGetShellConfig().getResult().setError_text("");
		this.getGetShellList().getResult().setError_boolean("false");
		this.getGetShellList().getResult().setError_text("");
		this.getGetLatestStudAddress().getResult().setError_boolean("false");
		this.getGetLatestStudAddress().getResult().setError_text("");
		this.getAttachShellEDM().getResult().setError_boolean("false");
		this.getAttachShellEDM().getResult().setError_text("");
		this.getUnattachedFiles().getResult().setError_boolean("false");
		this.getUnattachedFiles().getResult().setError_text("");
	}

	private void createShellLetterList() {

		shellLetters[] letters = this.getGetCatShellList().getResult().getShellLetters();
		int letLen = letters.length;

		ArrayList<CatShellList> shellArrayList = new ArrayList<CatShellList>();

		for (int i = 0; i < letLen; i++) {
			CatShellList shellList = new com.webmethods.caf.shellletters.CatShellList();

			shellList.setParentId(Integer.parseInt(letters[i].getParentRowId()));
			shellList.setRow_id(Integer.parseInt(letters[i].getRowId()));
			shellList.setCat_code(letters[i].getCat_code());
			shellList.setCat_description(letters[i].getCat_description());
			shellList.setDoc_description(letters[i].getDoc_desc());
			shellList.setDocName(letters[i].getDoc_name());

			shellArrayList.add(shellList);

			shellList = null;
		}

		this.setShellLetterList(shellArrayList);
	}

	private void checkMyFiles() {
		com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.MyFile mf[] = this.getUnattachedFiles().getResult().getMyfiles();
		if (mf[0] == null || mf[0].getFullName() == null || mf[0].getFullName().length() == 0) {
			this.setMyFilesPresent(false);
		} else {
			this.setMyFilesPresent(true);
		}
	}

	private void updateVariables() {
		try {
			this.setStud_ref_no(this.getShellLetters().getStud_ref_no());
			this.setStud_session_id(this.getShellLetters().getStud_session_id());
			this.setStud_crse_year_id(this.getShellLetters().getStud_crse_year_id());
			this.updateUserName();
		} catch (Exception e) {
			log(e);
		}
	}

	private void updateCESBVariables() {
		try {
			
			if(this.getGetCESBFlags().getResult().getCESBFlags().getForster_care()==true){
				this.getCesbFlags().setCare_exp_foster("Yes");}
			else{
				this.getCesbFlags().setCare_exp_foster("");}
			
			if(this.getGetCESBFlags().getResult().getCESBFlags().getRes_care()==true){
				this.getCesbFlags().setCare_exp_res("Yes");}
			else{
				this.getCesbFlags().setCare_exp_res("");}
			
			if(this.getGetCESBFlags().getResult().getCESBFlags().getKinship_care_la()==true){
				this.getCesbFlags().setCare_exp_kinship_la("Yes");}
			else{
				this.getCesbFlags().setCare_exp_kinship_la("");}
			
			if(this.getGetCESBFlags().getResult().getCESBFlags().getKinship_care_no_la()==true){
				this.getCesbFlags().setCare_exp_kinship_no_la("Yes");}
			else{
				this.getCesbFlags().setCare_exp_kinship_no_la("");}
			
			if(this.getGetCESBFlags().getResult().getCESBFlags().getHome_care() ==true){
				this.getCesbFlags().setCare_exp_home("Yes");}
			else{
				this.getCesbFlags().setCare_exp_home("");}
			
			if(this.getGetCESBFlags().getResult().getCESBFlags().getOther_care()==true){
				this.getCesbFlags().setCare_exp_other("Yes");}
			else{
				this.getCesbFlags().setCare_exp_other("");}
			
		} catch (Exception e) {
			log(e);
		}
//		log("**************Printing Care Exp values**************************");
//		log(this.getCesbFlags().getCare_exp_foster());
//		log(this.getCesbFlags().getCare_exp_res());
//		log(this.getCesbFlags().getCare_exp_kinship_la());
//		log(this.getCesbFlags().getCare_exp_kinship_no_la());
//		log(this.getCesbFlags().getCare_exp_home());
//		log(this.getCesbFlags().getCare_exp_other());
	}
	
	/**
	 * 
	 */
	private void updateUserName() {
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryUser user = (IDirectoryUser) ids.lookupPrincipalByName(this.getFacesContext().getExternalContext().getUserPrincipal().getName(), IDirectoryPrincipal.TYPE_USER);
		this.setUserName(user.getFirstName() + " " + user.getLastName());
	}

	/**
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

	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.GetCESBFlags_WSC getGetCESBFlags()  {
		if (getCESBFlags == null) {
		    getCESBFlags = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.GetCESBFlags_WSC)resolveExpression("#{GetCESBFlags}");
		}
	
	    resolveDataBinding(GETCESBFLAGS_PROPERTY_BINDINGS, getCESBFlags, "getCESBFlags", false, false);
		return getCESBFlags;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC getGetPersonalDetails()  {
		if (getPersonalDetails == null) {
		    getPersonalDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC)resolveExpression("#{GetPersonalDetails}");
		}
	
	    resolveDataBinding(GETPERSONALDETAILS_PROPERTY_BINDINGS, getPersonalDetails, "getPersonalDetails", false, false);
		return getPersonalDetails;
	}

	public caf.war.STEPS_UI_ShellLetters.CesbFlags getCesbFlags()  {
		if (cesbFlags == null) {
		    cesbFlags = (caf.war.STEPS_UI_ShellLetters.CesbFlags)resolveExpression("#{cesbFlags}");
		}
	
	    resolveDataBinding(CESBFLAGS_PROPERTY_BINDINGS, cesbFlags, "cesbFlags", false, false);
		return cesbFlags;
	}
}