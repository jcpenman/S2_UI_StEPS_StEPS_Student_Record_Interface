package com.webmethods.caf.studentquery;

import java.util.ArrayList;

import javax.faces.context.FacesContext;

import com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Benefactors2;
import com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Session;
import com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentSession;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class StudentQueryDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studentquery.StudentQuery studentQuery = null;
	private ArrayList<com.webmethods.caf.studentquery.TimelineTree> studentTimelineTree = null;
	private com.webmethods.caf.studentquery.InfoGroupRendering infoGroupRendering = null;
	private com.webmethods.caf.studentquery.Student student = null;
	private java.lang.String stud_ref_no;
	private java.lang.Boolean hideLowerPanels;
	private final String DEFAULT_WILD_CARD = "*";
	private final String DEFAULT_MAX_RESULTS = "10"; // Defines the default value of the maximum search results that can
														// be returned.
	private java.lang.Boolean isPost2012Structure;
	private java.lang.Boolean isStudentReferencePopulated;
	private java.lang.String showButton;
	private java.lang.String hideButton;

	private com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.StudSearch_WSC createStudSearchqueryInclTasks = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.GetStudentTimeline_WSC getStudentTimeline = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.GetStudent_WSC getStudent = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.GetSession_WSC getSession = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.GetCrseYear_WSC getCrseYear = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC getFileFromEistream = null;
	private com.webmethods.caf.is.wsclient.steps_eistream.wsd.loadfile_wsd.LoadFile_WSC loadFile = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider studentSearchProvider = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider studentTimelineTreeProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider homeAddressesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider termAddressesProvider = null;

	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] STUDENTSEARCHPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{studentSearchProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.StudSearchTS" },
			{ "#{studentSearchProvider.rowVariable}", "studsearcht" }, { "#{studentSearchProvider.rowIdBinding}", "#{studsearcht.rowID}" },
			{ "#{studentSearchProvider.array}", "#{StudentQueryDefaultviewView.createStudSearchqueryInclTasks.result.studsearchts}" },
			{ "#{studentSearchProvider.parentIdBinding}", "#{studsearcht.parentRowID}" }, };
	private static final String[][] STUDENTTIMELINETREE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTTIMELINETREEPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{studentTimelineTreeProvider.rowType}", "com.webmethods.caf.studentquery.TimelineTree" }, { "#{studentTimelineTreeProvider.rowVariable}", "studentTimelineTree" },
			{ "#{studentTimelineTreeProvider.rowIdBinding}", "#{studentTimelineTree.rowID}" },
			{ "#{studentTimelineTreeProvider.list}", "#{StudentQueryDefaultviewView.studentTimelineTree}" },
			{ "#{studentTimelineTreeProvider.parentIdBinding}", "#{studentTimelineTree.parentRowID}" }, };
	private static final String[][] STUDENT_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] HOMEADDRESSESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{HomeAddressesProvider.rowType}", "com.webmethods.caf.studentquery.HomeAddress" }, { "#{HomeAddressesProvider.rowVariable}", "homeAddresse" },
			{ "#{HomeAddressesProvider.list}", "#{StudentQueryDefaultviewView.student.studentAddresses.homeAddresses}" }, };
	private static final String[][] TERMADDRESSESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{TermAddressesProvider.rowType}", "com.webmethods.caf.studentquery.TermAddress" }, { "#{TermAddressesProvider.rowVariable}", "termAddresse" },
			{ "#{TermAddressesProvider.list}", "#{StudentQueryDefaultviewView.student.studentAddresses.termAddresses}" }, };
	private static final String[][] INFOGROUPRENDERING_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CREATESTUDSEARCHQUERYINCLTASKS_PROPERTY_BINDINGS = new String[][] {
			{ "#{createStudSearchqueryInclTasks.authCredentials.requiresAuth}", "true" },
			{ "#{createStudSearchqueryInclTasks.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createStudSearchqueryInclTasks.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, { "#{createStudSearchqueryInclTasks.endpointAddress}",
					"#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Search.WSD:createStudSearchqueryInclTasks_WSD" }, };
	private static final String[][] GETFILEFROMEISTREAM_PROPERTY_BINDINGS = new String[][] { { "#{getFileFromEistream.authCredentials.requiresAuth}", "true" },
			{ "#{getFileFromEistream.parameters.downloadFileInput.eistreamUser}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{getFileFromEistream.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getFileFromEistream.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getFileFromEistream.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.EDM.WSD:getFileFromEistream_WSD" }, };
	private static final String[][] LOADFILE_PROPERTY_BINDINGS = new String[][] { { "#{loadFile.authCredentials.requiresAuth}", "true" },
			{ "#{loadFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{loadFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{loadFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_EIStream.WSD:loadFile_WSD" }, };
	private static final String[][] GETSTUDENTTIMELINE_PROPERTY_BINDINGS = new String[][] { { "#{getStudentTimeline.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentTimeline.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentTimeline.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentTimeline.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Query.WSD:getStudentTimeline_WSD" }, };
	private static final String[][] GETSTUDENT_PROPERTY_BINDINGS = new String[][] { { "#{getStudent.authCredentials.requiresAuth}", "true" },
			{ "#{getStudent.autoRefresh}", "false" }, { "#{getStudent.parameters.getStudent.studRefNo}", "#{StudentQueryDefaultviewView.stud_ref_no}" },
			{ "#{getStudent.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudent.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudent.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Query.WSD:getStudent_WSD" }, };
	private static final String[][] GETSESSION_PROPERTY_BINDINGS = new String[][] { { "#{getSession.authCredentials.requiresAuth}", "true" },
			{ "#{getSession.autoRefresh}", "false" }, { "#{getSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Query.WSD:getSession_WSD" }, };
	private static final String[][] GETCRSEYEAR_PROPERTY_BINDINGS = new String[][] { { "#{getCrseYear.authCredentials.requiresAuth}", "true" },
			{ "#{getCrseYear.autoRefresh}", "false" }, { "#{getCrseYear.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCrseYear.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getCrseYear.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Query.WSD:getCrseYear_WSD" }, };
	private java.lang.Boolean noRecordFound;

	/*************************************************************************************************************************************
	 private static final String[][] TIMELINETREE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider.array}", "#{StudentQueryDefaultviewView.getStudQuery.result.validationMessages}"},
	};
	private static final String[][] QUERYSESSION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] QUERYCRSEYEAR_PROPERTY_BINDINGS = new String[][] {
	};
		private static final String[][] FAMILYSTUDENTDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SELECTSEARCHEDSTUDENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VIEWDOCUMENT_PROPERTY_BINDINGS = new String[][] {
	};

	 ************************************************************************************************************************************/
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getInfoGroupRendering().release();
			this.getStudent().release();
			this.setHideLowerPanels(true);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.studentquery.StudentQuery getStudentQuery() {
		if (studentQuery == null) {
			studentQuery = (com.webmethods.caf.studentquery.StudentQuery) resolveExpression("#{StudentQuery}");
		}
		return studentQuery;
	}

	/**
	 * Gets the current student reference number
	 * 
	 * @return String stud_ref_no
	 */

	public java.lang.String getStud_ref_no() {
		return stud_ref_no;
	}

	/**
	 * Sets the student reference number
	 * 
	 * @param stud_ref_no
	 */
	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.Boolean getIsPost2012Structure() {

		return isPost2012Structure;
	}

	public void setIsPost2012Structure(java.lang.Boolean isPost2012Structure) {
		this.isPost2012Structure = isPost2012Structure;
	}

	public java.lang.Boolean getHideLowerPanels() {

		return hideLowerPanels;
	}

	public void setHideLowerPanels(Boolean hideLowerPanels) {

		this.hideLowerPanels = hideLowerPanels;
	}

	public java.lang.Boolean getIsStudentReferencePopulated() {

		return isStudentReferencePopulated;
	}

	public void setIsStudentReferencePopulated(java.lang.Boolean isStudentReferencePopulated) {
		this.isStudentReferencePopulated = isStudentReferencePopulated;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.TimelineTree> getStudentTimelineTree() {
		if (studentTimelineTree == null) {
			studentTimelineTree = new java.util.ArrayList<com.webmethods.caf.studentquery.TimelineTree>();
		}

		resolveDataBinding(STUDENTTIMELINETREE_PROPERTY_BINDINGS, studentTimelineTree, "studentTimelineTree", false, false);
		return studentTimelineTree;
	}

	public com.webmethods.caf.studentquery.InfoGroupRendering getInfoGroupRendering() {
		if (infoGroupRendering == null) {
			infoGroupRendering = (com.webmethods.caf.studentquery.InfoGroupRendering) resolveExpression("#{InfoGroupRendering}");
		}

		resolveDataBinding(INFOGROUPRENDERING_PROPERTY_BINDINGS, infoGroupRendering, "infoGroupRendering", false, false);
		return infoGroupRendering;
	}

	public com.webmethods.caf.studentquery.Student getStudent() {
		if (student == null) {
			student = (com.webmethods.caf.studentquery.Student) resolveExpression("#{Student}");
		}

		resolveDataBinding(STUDENT_PROPERTY_BINDINGS, student, "student", false, false);
		return student;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.StudSearch_WSC getCreateStudSearchqueryInclTasks() {
		if (createStudSearchqueryInclTasks == null) {
			createStudSearchqueryInclTasks = (com.webmethods.caf.is.wsclient.steps_ui_student.search.wsd.createstudsearchqueryincltasks_wsd.StudSearch_WSC) resolveExpression(
					"#{CreateStudSearchqueryInclTasks}");
		}

		resolveDataBinding(CREATESTUDSEARCHQUERYINCLTASKS_PROPERTY_BINDINGS, createStudSearchqueryInclTasks, "createStudSearchqueryInclTasks", false, false);
		return createStudSearchqueryInclTasks;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC getGetFileFromEistream() {
		if (getFileFromEistream == null) {
			getFileFromEistream = (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC) resolveExpression(
					"#{GetFileFromEistream}");
		}

		resolveDataBinding(GETFILEFROMEISTREAM_PROPERTY_BINDINGS, getFileFromEistream, "getFileFromEistream", false, false);
		return getFileFromEistream;
	}

	public com.webmethods.caf.is.wsclient.steps_eistream.wsd.loadfile_wsd.LoadFile_WSC getLoadFile() {
		if (loadFile == null) {
			loadFile = (com.webmethods.caf.is.wsclient.steps_eistream.wsd.loadfile_wsd.LoadFile_WSC) resolveExpression("#{LoadFile}");
		}

		resolveDataBinding(LOADFILE_PROPERTY_BINDINGS, loadFile, "loadFile", false, false);
		return loadFile;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.GetStudentTimeline_WSC getGetStudentTimeline() {
		if (getStudentTimeline == null) {
			getStudentTimeline = (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.GetStudentTimeline_WSC) resolveExpression(
					"#{GetStudentTimeline}");
		}

		resolveDataBinding(GETSTUDENTTIMELINE_PROPERTY_BINDINGS, getStudentTimeline, "getStudentTimeline", false, false);
		return getStudentTimeline;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.GetStudent_WSC getGetStudent() {
		if (getStudent == null) {
			getStudent = (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.GetStudent_WSC) resolveExpression("#{GetStudent}");
		}

		resolveDataBinding(GETSTUDENT_PROPERTY_BINDINGS, getStudent, "getStudent", false, false);
		return getStudent;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.GetSession_WSC getGetSession() {
		if (getSession == null) {
			getSession = (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.GetSession_WSC) resolveExpression("#{GetSession}");
		}

		resolveDataBinding(GETSESSION_PROPERTY_BINDINGS, getSession, "getSession", false, false);
		return getSession;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.GetCrseYear_WSC getGetCrseYear() {
		if (getCrseYear == null) {
			getCrseYear = (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.GetCrseYear_WSC) resolveExpression("#{GetCrseYear}");
		}

		resolveDataBinding(GETCRSEYEAR_PROPERTY_BINDINGS, getCrseYear, "getCrseYear", false, false);
		return getCrseYear;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getStudentSearchProvider() {
		if (studentSearchProvider == null) {
			studentSearchProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider) resolveExpression("#{StudentSearchProvider}");
		}

		resolveDataBinding(STUDENTSEARCHPROVIDER_PROPERTY_BINDINGS, studentSearchProvider, "studentSearchProvider", false, false);
		return studentSearchProvider;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getStudentTimelineTreeProvider() {
		if (studentTimelineTreeProvider == null) {
			studentTimelineTreeProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider) resolveExpression("#{StudentTimelineTreeProvider}");
		}

		resolveDataBinding(STUDENTTIMELINETREEPROVIDER_PROPERTY_BINDINGS, studentTimelineTreeProvider, "studentTimelineTreeProvider", false, false);
		return studentTimelineTreeProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getHomeAddressesProvider() {
		if (homeAddressesProvider == null) {
			homeAddressesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{HomeAddressesProvider}");
		}

		resolveDataBinding(HOMEADDRESSESPROVIDER_PROPERTY_BINDINGS, homeAddressesProvider, "homeAddressesProvider", false, false);
		return homeAddressesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTermAddressesProvider() {
		if (termAddressesProvider == null) {
			termAddressesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TermAddressesProvider}");
		}

		resolveDataBinding(TERMADDRESSESPROVIDER_PROPERTY_BINDINGS, termAddressesProvider, "termAddressesProvider", false, false);
		return termAddressesProvider;
	}

	public String setUpSearchDefaults() {
		if (this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getMaxresults().length() == 0) {
			this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setMaxresults(DEFAULT_MAX_RESULTS);
		}

		if (this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getStud_ref_no().length() == 0) {
			this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setStud_ref_no(DEFAULT_WILD_CARD);
		}

		return null;
	}

	public String searchStudents() {
		// Default maximum results returned to a default value if the user has failed to enter a value.
		if (this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getMaxresults().equals("")) {
			this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setMaxresults(DEFAULT_MAX_RESULTS);
		}
		// Check what value has been entered for student reference number. If no value then default to *.
		if (this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getStud_ref_no().length() == 0) {
			this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().setStud_ref_no(DEFAULT_WILD_CARD);
		} else {
			if ((!this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getStud_ref_no().endsWith(DEFAULT_WILD_CARD))
					&& (this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getStud_ref_no().length() < 8)) {
				this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput()
						.setStud_ref_no(this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput().getStud_ref_no() + DEFAULT_WILD_CARD);
			}
		}
		// Set the user id
		this.getCreateStudSearchqueryInclTasks().getParameters().getCreateStudSearchqueryInput()
				.setUserID(FacesContext.getCurrentInstance().getExternalContext().getUserPrincipal().getName());
		this.getCreateStudSearchqueryInclTasks().refresh();

		return null;
	}

	public String selectSearchedStudent() {
		String searchedStudentRefNo = this.getSearchedStudentRefNo();
		this.setStud_ref_no(searchedStudentRefNo);
		this.queryStudent();

		return null;
	}

	public String queryStudent() {
		this.getInfoGroupRendering().release();
		this.setHideLowerPanels(true);
		if (this.getStud_ref_no() != null && !this.getStud_ref_no().equalsIgnoreCase("")) {
			this.setIsStudentReferencePopulated(true);
			
			//if (!this.getStud_ref_no().equalsIgnoreCase(this.getStudent().getStudRefNo())) {
			//This IF condition was removed to query the case each time query button is pressed even if the entered number has not changed. 
			//Previously it will not query entered stud_ref_no if it has not changed from last query.
			
				this.getStudentTimelineTree().clear();
				this.getStudent().release();
				this.getGetStudentTimeline().getParameters().getGetStudentTimeline().setStudRefNo(this.getStud_ref_no());
				this.getGetStudentTimeline().refresh();
				//log("Result set boolean++++++++++++++ " +this.getGetStudentTimeline().getResult().getError_boolean());
				//log("Result set length++++++++++++++ " +this.getGetStudentTimeline().getResult().getTimeline().getStudSessions().length );
				checkSessionExist();

				if(this.noRecordFound==false){
							this.populateStudent();
							this.processSessions();
							this.getStudentTimelineTreeProvider().refresh();
					}
					else{
						//log("**************No record found. Can'd do anything here. Ta Dah!!");
					}
				//}
				
		} else {
			this.setIsStudentReferencePopulated(false);
			this.setNoRecordFound(false);
		}

		return null;
	}
	
	private void checkSessionExist(){
		
		this.noRecordFound=true;
		
		StudentSession[] sessionList = this.getGetStudentTimeline().getResult().getTimeline().getStudSessions().clone();
		try {
				if (sessionList[0].getSessionCode()!=null){
					this.noRecordFound=false;
				}
		} catch (Exception e) {
			
		}
		//log("Value of noMatchinRecord = " + this.noRecordFound);
	}
	
	

	public String querySession() {
		this.releaseSessionAndCourseYear();
		this.setHideLowerPanels(false);
		this.updateSelectedSession();
		this.populateSessionAndCourseYear();

		return null;
	}

	public String queryCrseYear() {
		this.releaseSessionAndCourseYear();
		this.setHideLowerPanels(false);
		this.updateSelectedCrseYear();
		this.populateSessionAndCourseYear();

		return null;
	}

	public String viewDocument() {
		String uniqueId = this.getUniqueId();
		for (com.webmethods.caf.studentquery.EdmImages edmImage : this.getStudent().getEdmImages()) {
			if (edmImage.getUnique_id().equalsIgnoreCase(uniqueId)) {
				this.getGetFileFromEistream().getParameters().getDownloadFileInput().setObjectId(edmImage.getObject_id());
				this.getGetFileFromEistream().getParameters().getDownloadFileInput().setAttachment_type_code(edmImage.getAttachment_type_code());
				this.getGetFileFromEistream().getParameters().getDownloadFileInput().setDocumentName(edmImage.getDocument_name());
			}
		}
		this.getGetFileFromEistream().refresh();
		String reply = this.getGetFileFromEistream().getResult().getOutputDocument().getActionStatus();
		if (reply.equalsIgnoreCase("true")) {
			this.getLoadFile().getParameters().getLoadFile()
					.setAttachmentTypeCode(this.getGetFileFromEistream().getParameters().getDownloadFileInput().getAttachment_type_code().toLowerCase());
			this.getLoadFile().getParameters().getLoadFile().setUserFileName(this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename());
			this.getLoadFile().refresh();
		}

		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			if (this.isNotAsyncCall()) {
				if (this.getStud_ref_no() != null && !this.getStud_ref_no().equalsIgnoreCase("")) {
					if (!this.getStud_ref_no().equalsIgnoreCase(this.getGetStudentTimeline().getParameters().getGetStudentTimeline().getStudRefNo())) {
						this.getGetStudentTimeline().refresh();
					}
				}
			}
		} catch (Exception e) {
			log(e);
		}
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		try {
			this.getLoadFile().getResult().setCustomClientScript("");
		} catch (Exception e) {
			log(e);
		}
	}

	private void populateStudent() {
		this.getGetStudent().refresh();
		this.updateStudentBean();
	}

	private void populateSessionAndCourseYear() {
		this.getGetSession().getParameters().getGetSession().setStudSessionId(this.getStudent().getSession().getStudSessionId());
		this.getGetSession().refresh();
		this.updateSessionBean();
		this.getGetCrseYear().getParameters().getGetCrseYear().setStudCrseYear(this.getStudent().getSession().getCourseYear().getStudCrseYear());
		this.getGetCrseYear().refresh();
		this.updateCourseYearBean();
	}

	/**
	 * This method is responsible for: - Clearing the Student bean of all previously held data - Updating personal
	 * details from the getStudent service to the Student managed bean - Passing the remainder of the results of
	 * getStudent to further methods to process
	 */
	private void updateStudentBean() {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student queriedStudent = this.getGetStudent().getResult().getQueriedStudent();
		this.getStudent().setStudRefNo(this.getStud_ref_no());
		this.getStudent().setNINO(queriedStudent.getNINO());
		this.getStudent().setName(queriedStudent.getName());
		this.getStudent().setDateOfBirth(queriedStudent.getDateOfBirth());
		this.getStudent().setSex(queriedStudent.getSex());
		this.getStudent().setMaritalStatus(queriedStudent.getMaritalStatus());
		this.getStudent().setResidenceStatus(queriedStudent.getResidenceStatus());
		this.getStudent().setCountryOfBirth(queriedStudent.getCountryOfBirth());
		this.getStudent().setCountryOfResidence(queriedStudent.getCountryOfResidence());
		this.getStudent().setNationality(queriedStudent.getNationality());
		this.getStudent().setBirthDistrict(queriedStudent.getBirthDistrict());
		this.updateEDMBean(queriedStudent);
		this.updateCaseNoteBean(queriedStudent);
		this.updateDocumentRegisterBean(queriedStudent);
		this.updateStudentPaymentBean(queriedStudent);
		this.updateHomeAddressBean(queriedStudent);
		this.updateTermAddressBean(queriedStudent);

	}

	/**
	 * This method is responsible for: - Updating session details from the getSession service to the Session managed
	 * bean - Passing the remainder of the results of getSession to further methods to process
	 */
	private void updateSessionBean() {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Session queriedSession = this.getGetSession().getResult().getQueriedSession();
		this.getStudent().getSession().setSessionCode(queriedSession.getSessionCode());
		boolean eu = false;
		if (queriedSession.getEUFlag().equalsIgnoreCase("Y")) {
			eu = true;
		}
		this.getStudent().getSession().setEuFlag(eu);
		Integer sessionCode = Integer.parseInt(queriedSession.getSessionCode());
		if (sessionCode > 2012) {
			this.setIsPost2012Structure(true);
			this.updateFamilyStudentsBean(queriedSession);
			this.updateStudentIncomeBean(queriedSession);
			this.updateBenefactotIncomeBean(queriedSession);
		} else {
			this.setIsPost2012Structure(false);
			this.updateIncomeBean(queriedSession);
			this.updateJointApplicationBean(queriedSession);
		}

	}

	/**
	 * This method is responsible for: - Updating course year details from the getCrseYear service to the CrseYear
	 * managed bean - Passing the remainder of the results of getCrseYear to further methods to process
	 */
	private void updateCourseYearBean() {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCourseYear = this.getGetCrseYear().getResult().getQueriedCrseYear();
		this.updateCourseBean(queriedCourseYear);
		this.updateDSABean(queriedCourseYear);
		this.updateContributionBean(queriedCourseYear);
		this.updateStudyAbroadBean(queriedCourseYear);
		this.updateLoanBean(queriedCourseYear);
		this.updateInstalmentsBean(queriedCourseYear);
		this.updateAttendanceBean(queriedCourseYear);
	}

	/**
	 * This method is responsible for: - Updating edm details from the passed Student object to an ArrayList of EDM
	 * managed beans
	 * 
	 * The method will not try to populate the ArrayList if the Student object contains no EDM objects
	 */
	private void updateEDMBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student student) {
		if (student.getEDM() != null && student.getEDM().length != 0) {
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.EDM[] images = student.getEDM();
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.EDM image : images) {
				com.webmethods.caf.studentquery.EdmImages iteratedImage = new com.webmethods.caf.studentquery.EdmImages();
				iteratedImage.setUnique_id(image.getUnique_id());
				iteratedImage.setSource_db(image.getSource_db());
				iteratedImage.setObject_id(image.getObject_id());
				iteratedImage.setScan_date(image.getScan_date());
				iteratedImage.setSession_code(image.getSession_code());
				iteratedImage.setAttachment_type_code(image.getAttachment_type_code());
				iteratedImage.setBatch_id(image.getBatch_id());
				iteratedImage.setBatch_type_code(image.getBatch_type_code());
				iteratedImage.setDocument_name(image.getDocument_name());
				iteratedImage.setDocument_type_code(image.getDocument_type_code());
				iteratedImage.setDocument_type_name(image.getDocument_type_name());
				iteratedImage.setUpload_date(image.getUpload_date());
				iteratedImage.setViewed_doc(image.getViewed_doc());
				this.getStudent().getEdmImages().add(iteratedImage);
				iteratedImage = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating case note details from the passed Student object to an ArrayList of
	 * CaseNote managed beans
	 * 
	 * The method will not try to populate the ArrayList if the Student object contains no case note objects
	 */
	private void updateCaseNoteBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student student) {
		if (student.getCaseNotes() != null && student.getCaseNotes().length != 0) {
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.CaseNotes[] caseNotes = student.getCaseNotes();
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.CaseNotes caseNote : caseNotes) {
				com.webmethods.caf.studentquery.CaseNotes iteratedCaseNote = new com.webmethods.caf.studentquery.CaseNotes();
				iteratedCaseNote.setNotes_date(caseNote.getNotes_date());
				iteratedCaseNote.setSession_code(caseNote.getSession_code());
				iteratedCaseNote.setCreated_by(caseNote.getCreated_by());
				iteratedCaseNote.setNotes_type(caseNote.getNotes_type());
				iteratedCaseNote.setNotes_text(caseNote.getNotes_text());
				this.getStudent().getCaseNotes().add(iteratedCaseNote);
				iteratedCaseNote = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating document register details from the passed Student object to an
	 * ArrayList of DocumentRegister managed beans
	 * 
	 * The method will not try to populate the ArrayList if the Student object contains no document register objects
	 */
	private void updateDocumentRegisterBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student student) {
		if (student.getDocumentRegister() != null && student.getDocumentRegister().length != 0) {
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.DocumentRegister[] documents = student.getDocumentRegister();
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.DocumentRegister document : documents) {
				com.webmethods.caf.studentquery.DocumentRegister iteratedDocument = new com.webmethods.caf.studentquery.DocumentRegister();
				iteratedDocument.setDoc_type_id(document.getDoc_type_id());
				iteratedDocument.setDocument_type(document.getDocument_type());
				iteratedDocument.setSession_code(document.getSession_code());
				iteratedDocument.setReceived_date(document.getReceived_date());
				iteratedDocument.setReturned_date(document.getReturned_date());
				this.getStudent().getDocumentRegister().add(iteratedDocument);
				iteratedDocument = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating student payment details from the passed Student object to an ArrayList
	 * of StudentPayment managed beans
	 * 
	 * The method will not try to populate the ArrayList if the Student object contains no student payment objects
	 */
	private void updateStudentPaymentBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student student) {
		if (student.getStudentPayments() != null && student.getStudentPayments().length != 0) {
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.StudentPayments[] payments = student.getStudentPayments();
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.StudentPayments payment : payments) {
				com.webmethods.caf.studentquery.StudentPayments iteratedPayment = new com.webmethods.caf.studentquery.StudentPayments();
				iteratedPayment.setPaymentRef(payment.getPaymentRef());
				iteratedPayment.setAccountNumber(payment.getAccountNumber());
				iteratedPayment.setBatchRef(payment.getBatchRef());
				iteratedPayment.setPayeeName(payment.getPayeeName());
				iteratedPayment.setPaymentAmount(payment.getPaymentAmount());
				iteratedPayment.setPaymentDate(payment.getPaymentDate());
				iteratedPayment.setPaymentMethod(payment.getPaymentMethod());
				iteratedPayment.setPaymentRunDate(payment.getPaymentRunDate());
				iteratedPayment.setPaymentStatus(payment.getPaymentStatus());
				iteratedPayment.setReturnedDate(payment.getReturnedDate());
				iteratedPayment.setSortCode(payment.getSortCode());
				iteratedPayment.setPayeeRef(payment.getPayeeRef());
				this.getStudent().getStudentPayments().add(iteratedPayment);
				iteratedPayment = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating home address details from the passed Student object to an ArrayList of
	 * HomeAddress managed beans
	 * 
	 * The method will not try to populate the ArrayList if the Student object contains no home address objects
	 */
	private void updateHomeAddressBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student student) {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.HomeAddress[] homeAddresses = student.getAddresses().getHomeAddresses();
		if (student.getAddresses().getHomeAddresses() != null && student.getAddresses().getHomeAddresses().length != 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.HomeAddress homeAddress : homeAddresses) {
				com.webmethods.caf.studentquery.HomeAddress iteratedHomeAddress = new com.webmethods.caf.studentquery.HomeAddress();
				iteratedHomeAddress.release();
				iteratedHomeAddress.setOutsideUK(homeAddress.getOutsideUK());
				iteratedHomeAddress.getHomeAddressDetails().setStartDate(homeAddress.getHomeAddrDetails().getStartDate());
				iteratedHomeAddress.getHomeAddressDetails().setEndDate(homeAddress.getHomeAddrDetails().getEndDate());
				iteratedHomeAddress.getHomeAddressDetails().setHouseNameNo(homeAddress.getHomeAddrDetails().getHouseNameNo());
				iteratedHomeAddress.getHomeAddressDetails().setAddrL1(homeAddress.getHomeAddrDetails().getAddrL1());
				iteratedHomeAddress.getHomeAddressDetails().setAddrL2(homeAddress.getHomeAddrDetails().getAddrL2());
				iteratedHomeAddress.getHomeAddressDetails().setAddrL3(homeAddress.getHomeAddrDetails().getAddrL3());
				iteratedHomeAddress.getHomeAddressDetails().setAddrL4(homeAddress.getHomeAddrDetails().getAddrL4());
				iteratedHomeAddress.getHomeAddressDetails().setPostCode(homeAddress.getHomeAddrDetails().getPostcode());
				iteratedHomeAddress.getHomeAddressDetails().setTelephoneNumber(homeAddress.getHomeAddrDetails().getTelephoneNumber());
				this.getStudent().getStudentAddresses().getHomeAddresses().add(iteratedHomeAddress);
				iteratedHomeAddress = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating term address details from the passed Student object to an ArrayList of
	 * TermAddress managed beans
	 * 
	 * The method will not try to populate the ArrayList if the Student object contains no term address objects
	 */
	private void updateTermAddressBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.Student student) {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.TermAddress[] termAddresses = student.getAddresses().getTermAddresses();
		if (student.getAddresses().getTermAddresses() != null && student.getAddresses().getTermAddresses().length != 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.TermAddress termAddress : termAddresses) {
				com.webmethods.caf.studentquery.TermAddress iteratedTermAddress = new com.webmethods.caf.studentquery.TermAddress();
				iteratedTermAddress.release();
				iteratedTermAddress.setLocation(termAddress.getLocation());
				iteratedTermAddress.getTermAddressDetails().setStartDate(termAddress.getTermAddrDetails().getStartDate());
				iteratedTermAddress.getTermAddressDetails().setEndDate(termAddress.getTermAddrDetails().getEndDate());
				iteratedTermAddress.getTermAddressDetails().setHouseNameNo(termAddress.getTermAddrDetails().getHouseNameNo());
				iteratedTermAddress.getTermAddressDetails().setAddrL1(termAddress.getTermAddrDetails().getAddrL1());
				iteratedTermAddress.getTermAddressDetails().setAddrL2(termAddress.getTermAddrDetails().getAddrL2());
				iteratedTermAddress.getTermAddressDetails().setAddrL3(termAddress.getTermAddrDetails().getAddrL3());
				iteratedTermAddress.getTermAddressDetails().setAddrL4(termAddress.getTermAddrDetails().getAddrL4());
				iteratedTermAddress.getTermAddressDetails().setPostCode(termAddress.getTermAddrDetails().getPostcode());
				iteratedTermAddress.getTermAddressDetails().setTelephoneNumber(termAddress.getTermAddrDetails().getTelephoneNumber());
				this.getStudent().getStudentAddresses().getTermAddresses().add(iteratedTermAddress);
				iteratedTermAddress = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating income details from the passed Session object to the income related
	 * managed beans - StudentIncome, BenefactorIncome
	 * 
	 * The method will not try to populate any ArrayList if the Session object does not contain the relevant objects
	 */
	private void updateIncomeBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Session queriedSession) {
		com.webmethods.caf.studentquery.Session session = this.getStudent().getSession();
		session.getIncome().getStudentIncome().setNetIncome(queriedSession.getIncome().getStudent().getNetIncome());
		session.getIncome().getStudentIncome().setPensionIncome(queriedSession.getIncome().getStudent().getPensionIncome());
		session.getIncome().getStudentIncome().setTrustIncome(queriedSession.getIncome().getStudent().getTrustIncome());
		session.getIncome().getStudentIncome().setWorkingTaxCredit(queriedSession.getIncome().getStudent().getWorkingTaxCredit());
		session.getIncome().getStudentIncome().setStudHEIBursary(queriedSession.getIncome().getStudent().isStudHEIBursaryConsent());
		session.getIncome().getStudentIncome().setParentalContributionExempt(queriedSession.getIncome().getStudent().isParentalContributionExempt());
		session.getIncome().getStudentIncome().setPayYSB(queriedSession.getIncome().getStudent().isPayYSB());
		session.getIncome().getStudentIncome().setPayISB(queriedSession.getIncome().getStudent().isPayISB());
		session.getIncome().getStudentIncome().setJobseekersAllowance(queriedSession.getIncome().getStudent().isJobseekersAllowance());
		session.getIncome().getStudentIncome().setInvalidityBenefit(queriedSession.getIncome().getStudent().isInvalidityBenefit());
		session.getIncome().getStudentIncome().setIncomeSupport(queriedSession.getIncome().getStudent().isIncomeSupport());
		session.getIncome().getStudentIncome().setIncapacityBenefit(queriedSession.getIncome().getStudent().isIncapacityBenefit());
		session.getIncome().getStudentIncome().setEmploymentSupportBenefit(queriedSession.getIncome().getStudent().isEmploymentSupportAllowance());

		session.getIncome().getBenefactorIncome().setHouseholdIncome(queriedSession.getIncome().getBenefactor().getHouseholdIncome());
		session.getIncome().getBenefactorIncome().setBenefactorDependantCount(queriedSession.getIncome().getBenefactor().getBenefactorDependantCount());

		if (queriedSession.getIncome().getBenefactor().getBenefactors() != null && queriedSession.getIncome().getBenefactor().getBenefactors().length != 0) {
			if (queriedSession.getIncome().getBenefactor().getBenefactors()[0].getName() != null
					&& !queriedSession.getIncome().getBenefactor().getBenefactors()[0].getName().equalsIgnoreCase("")) {
				this.getInfoGroupRendering().setRenderBenefactorTable(true);
				for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Benefactors queriedBenefactor : queriedSession.getIncome().getBenefactor()
						.getBenefactors()) {
					if (queriedBenefactor.getName() != null && !queriedBenefactor.getName().equalsIgnoreCase("")) {
						com.webmethods.caf.studentquery.Benefactor iteratedBenefactor = new com.webmethods.caf.studentquery.Benefactor();
						iteratedBenefactor.setName(queriedBenefactor.getName());
						iteratedBenefactor.setRelationship(queriedBenefactor.getRelationship());
						iteratedBenefactor.setIncomeType(queriedBenefactor.getIncomeType());
						iteratedBenefactor.setIncomeStatus(queriedBenefactor.getIncomeStatus());
						iteratedBenefactor.getPaye().setAmount(queriedBenefactor.getPAYE().getAmount());
						iteratedBenefactor.getPaye().setIsDocumentsRequested(queriedBenefactor.getPAYE().isIsDocsRequested());
						iteratedBenefactor.getSelfEmployment().setAmount(queriedBenefactor.getSelfEmployed().getAmount());
						iteratedBenefactor.getSelfEmployment().setIsDocumentsRequested(queriedBenefactor.getSelfEmployed().isIsDocsRequested());
						iteratedBenefactor.getPension().setAmount(queriedBenefactor.getPension().getAmount());
						iteratedBenefactor.getPension().setIsDocumentsRequested(queriedBenefactor.getPension().isIsDocsRequested());
						iteratedBenefactor.getProperty().setAmount(queriedBenefactor.getProperty().getAmount());
						iteratedBenefactor.getProperty().setIsDocumentsRequested(queriedBenefactor.getProperty().isIsDocsRequested());
						iteratedBenefactor.getBenefit().setAmount(queriedBenefactor.getBenefit().getAmount());
						iteratedBenefactor.getBenefit().setIsDocumentsRequested(queriedBenefactor.getBenefit().isIsDocsRequested());
						iteratedBenefactor.setBankInterest(queriedBenefactor.getBankInterest());
						iteratedBenefactor.setDividends(queriedBenefactor.getDividends());
						iteratedBenefactor.setSavings(queriedBenefactor.getSavings());
						iteratedBenefactor.setWorkingTaxCredit(queriedBenefactor.getWorkingTaxCredit());
						iteratedBenefactor.setOtherIncome(queriedBenefactor.getOtherIncome());
						iteratedBenefactor.setOtherDeductions(queriedBenefactor.getOtherDeductions());
						this.getStudent().getSession().getIncome().getBenefactorIncome().getBenefactors().add(iteratedBenefactor);
						iteratedBenefactor = null;
					}
				}
			} else {
				this.getInfoGroupRendering().setRenderBenefactorTable(false);
			}
		} else {
			this.getInfoGroupRendering().setRenderBenefactorTable(false);
		}
	}

	/**
	 * This method is responsible for: - Updating joint application details from the passed Session object to the
	 * JointApplication managed bean
	 */
	private void updateJointApplicationBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Session queriedSession) {
		com.webmethods.caf.studentquery.Session session = this.getStudent().getSession();
		session.getJointApplication().setIsJACaseMember(queriedSession.getJointApplication().isIsJAMember());
		if (session.getJointApplication().getIsJACaseMember()) {
			this.getInfoGroupRendering().setRenderJointApplicationDetails(true);
			session.getJointApplication().getJaCaseDetails().setJaCaseType(queriedSession.getJointApplication().getJACaseDetails().getJACaseType());
			session.getJointApplication().getJaCaseDetails().setTotalSAASSupported(queriedSession.getJointApplication().getJACaseDetails().getTotalSAASSupported());
			session.getJointApplication().getJaCaseDetails().setTotalNonSAASSupported(queriedSession.getJointApplication().getJACaseDetails().getTotalNonSAASSupported());
			session.getJointApplication().getJaCaseDetails().setIsAllRegistered(queriedSession.getJointApplication().getJACaseDetails().isIsAllRegistered());
		} else {
			this.getInfoGroupRendering().setRenderJointApplicationDetails(false);
		}
	}

	private void updateFamilyStudentsBean(Session queriedSession) {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.FamilyStudents fs = queriedSession.getFamilyStudents();
		for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.Students s : fs.getStudents()) {
			FamilyStudentDetails familyStudent = new FamilyStudentDetails();
			if (s != null) {
				familyStudent.setStudRefNo(s.getStudRefNo());
				familyStudent.setForenames(s.getForenames());
				familyStudent.setSurname(s.getSurname());
				familyStudent.setGender(s.getGender());
				familyStudent.setDob(s.getDateOfBirth());
			}
			this.getStudent().getSession().getFamilyStudents().getFamilyStudents().add(familyStudent);
			familyStudent = null;
		}
	}

	private void updateStudentIncomeBean(Session queriedSession) {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.StudentIncome si = queriedSession.getStudentIncome();

		StudentIncomeFlags sif = this.getStudent().getSession().getStudentIncome().getStudentIncomeFlags();
		sif.setStudentHEIBursaryConsent(si.getStudentIncomeFlags().isStudentHEIBursaryConsent());
		sif.setBenefactorExempt(si.getStudentIncomeFlags().isBenefactorExempt());
		sif.setYsbOverride(si.getStudentIncomeFlags().isYSBOverride());
		sif.setIsbOverride(si.getStudentIncomeFlags().isISBOverride());

		ComplexStudentIncome csi = this.getStudent().getSession().getStudentIncome();
		for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.IncomeTypes it : si.getIncomeTypes()) {
			IncomeTypes incomeType = new IncomeTypes();
			incomeType.setAmount(it.getAmount());
			incomeType.setIncomeType(it.getIncomeType());
			csi.getIncomeTypes().add(incomeType);
			incomeType = null;
		}
	}

	private void updateBenefactotIncomeBean(Session queriedSession) {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getsession_wsd.BenefactorIncome bi = queriedSession.getBenefactorIncome();
		for (Benefactors2 b : bi.getBenefactors()) {
			Post2012BenefactorIncome benIncome = new Post2012BenefactorIncome();
			benIncome.setBankInterest(b.getBankInterest());
			benIncome.setDividends(b.getDividends());
			benIncome.setIncomeStatus(b.getIncomeStatus());
			benIncome.setIncomeType(b.getIncomeType());
			benIncome.setName(b.getName());
			benIncome.setOtherDeductions(b.getOtherDeductions());
			benIncome.setOtherIncome(b.getOtherIncome());
			benIncome.setRelationship(b.getRelationship());
			benIncome.setSavings(b.getSavings());
			benIncome.getPaye().setAmount(b.getPAYE().getAmount());
			benIncome.getPaye().setIsDocumentsRequested(b.getPAYE().isIsDocsRequested());
			benIncome.getPension().setAmount(b.getPension().getAmount());
			benIncome.getPension().setIsDocumentsRequested(b.getPension().isIsDocsRequested());
			benIncome.getProperty().setAmount(b.getProperty().getAmount());
			benIncome.getProperty().setIsDocumentsRequested(b.getProperty().isIsDocsRequested());
			benIncome.getSelfEmployment().setAmount(b.getSelfEmployed().getAmount());
			benIncome.getSelfEmployment().setIsDocumentsRequested(b.getSelfEmployed().isIsDocsRequested());
			benIncome.getWorkingTaxCredits().setAmount(b.getWorkingTaxCredit().getAmount());
			benIncome.getWorkingTaxCredits().setIsDocumentsRequested(b.getWorkingTaxCredit().isIsDocsRequested());
			benIncome.getBenefit().setAmount(b.getBenefit().getAmount());
			benIncome.getBenefit().setIsDocumentsRequested(b.getBenefit().isIsDocsRequested());
			this.getStudent().getSession().getBenefactorIncomes().getIncomes().add(benIncome);
			benIncome = null;
		}
	}

	/**
	 * This method is responsible for: - Updating course details from the passed CrseYear object to the Course managed
	 * bean
	 */
	private void updateCourseBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		crseYear.getCourse().setApplicationStatus(queriedCrseYear.getCourse().getApplication_status());
		crseYear.getCourse().setBursaryDeductions(queriedCrseYear.getCourse().getBursary_deductions());
		crseYear.getCourse().setCoaDate(queriedCrseYear.getCourse().getCoa_date());
		crseYear.getCourse().setCourseChangeDate(queriedCrseYear.getCourse().getCourse_change_date());
		crseYear.getCourse().setCourseCode(queriedCrseYear.getCourse().getCourse_code());
		crseYear.getCourse().setCourseId(queriedCrseYear.getCourse().getCrse_id());
		crseYear.getCourse().setCourseYear(queriedCrseYear.getCourse().getCourse_year());
		crseYear.getCourse().setEducationLevel(queriedCrseYear.getCourse().getEducation_level());
		crseYear.getCourse().setFeeOverrideAmount(queriedCrseYear.getCourse().getFeeOverrideAmount());
		crseYear.getCourse().setGraduationYear(queriedCrseYear.getCourse().getGraduation_year());
		crseYear.getCourse().setHeiPaymentRoute(queriedCrseYear.getCourse().getHei_payment_route());
		crseYear.getCourse().setInstitutionCode(queriedCrseYear.getCourse().getInstitution_code());
		crseYear.getCourse().setIsAttendanceRequired(queriedCrseYear.getCourse().isAttendRequired());
		crseYear.getCourse().setIsCrseSuspended(queriedCrseYear.getCourse().isCrseSuspend());
		crseYear.getCourse().setIsCurrentlyCalculated(queriedCrseYear.getCourse().isIsCurrentlyCalculated());
		crseYear.getCourse().setIsErasmus(queriedCrseYear.getCourse().isIsErasmus());
		crseYear.getCourse().setIsLatestSCY(queriedCrseYear.getCourse().isIsLatestSCY());
		crseYear.getCourse().setIsNonAttendanceActioned(queriedCrseYear.getCourse().isNonAttendanceActioned());
		crseYear.getCourse().setIsPGCE(queriedCrseYear.getCourse().isIsPGCE());
		crseYear.getCourse().setIsPGCertDip(queriedCrseYear.getCourse().isIsPGCertDip());
		crseYear.getCourse().setIsPSASNonFeeLoan(queriedCrseYear.getCourse().isIsPSASNonFeeLoan());
		crseYear.getCourse().setIsPSASPT(queriedCrseYear.getCourse().isIsPsasPT());
		crseYear.getCourse().setIsRepeat(queriedCrseYear.getCourse().isIsRepeat());
		crseYear.getCourse().setIsSandwichPaid(queriedCrseYear.getCourse().isIsSandwichPaid());
		crseYear.getCourse().setIsSandwichUnpaid(queriedCrseYear.getCourse().isIsSandwichUnpaid());
		crseYear.getCourse().setIsSDSDataConsent(queriedCrseYear.getCourse().isIsSDSDataConsent());
		crseYear.getCourse().setIsSelfFunding(queriedCrseYear.getCourse().isIsSelfFunding());
		crseYear.getCourse().setMissingInformation(queriedCrseYear.getCourse().getMissing_information());
		crseYear.getCourse().setNonAttendanceDate(queriedCrseYear.getCourse().getNon_attendance_date());
		crseYear.getCourse().setSchemeType(queriedCrseYear.getCourse().getScheme_type());
		crseYear.getCourse().setStudentInAttendance(Boolean.toString(queriedCrseYear.getCourse().isStudentInAttendance()));
		crseYear.getCourse().setStudentType(queriedCrseYear.getCourse().getStudent_type());
		crseYear.getCourse().setStudyCommencementSession(queriedCrseYear.getCourse().getStudy_commencement_session());
		crseYear.getCourse().setStudyStartDate(queriedCrseYear.getCourse().getStudy_start_date());
		crseYear.getCourse().setSubject(queriedCrseYear.getCourse().getSubject());
		crseYear.getCourse().setWithdrawDate(queriedCrseYear.getCourse().getWithdraw_date());
		crseYear.getCourse().setZCancelledDate(queriedCrseYear.getCourse().getZ_refusal_cancelled_date());
		crseYear.getCourse().setZRefusalDate(queriedCrseYear.getCourse().getZ_refusal_date());
		crseYear.getCourse().setZRefusalStatus(queriedCrseYear.getCourse().getZ_refusal_status());
		crseYear.getCourse().setIsCompletedLearnerJourney(queriedCrseYear.getCourse().isCompletedLearnerJourney());
	}

	/**
	 * This method is responsible for: - Updating dsa details from the passed CrseYear object to the
	 * DisabledStudentsAllowance managed bean
	 */
	private void updateDSABean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		crseYear.getDisabledStudentsAllowance().setAssessmentCentre(queriedCrseYear.getDSA().getAssessmentCentre());
		crseYear.getDisabledStudentsAllowance().setDateApplicationReceived(queriedCrseYear.getDSA().getDateAppRec());
		crseYear.getDisabledStudentsAllowance().setDateReferralAccessCentre(queriedCrseYear.getDSA().getDateReferralAccessCentre());
		crseYear.getDisabledStudentsAllowance().setDisabilityType(queriedCrseYear.getDSA().getDisabilityType());
		crseYear.getDisabledStudentsAllowance().setIsPriorityApplication(queriedCrseYear.getDSA().isIsPriorityApp());
		crseYear.getDisabledStudentsAllowance().setIsReferred(queriedCrseYear.getDSA().isIsReferred());
		crseYear.getDisabledStudentsAllowance().setIsRejected(queriedCrseYear.getDSA().isIsRejected());
		crseYear.getDisabledStudentsAllowance().setReferralReason(queriedCrseYear.getDSA().getReferralReason());
		crseYear.getDisabledStudentsAllowance().setRejectionReason(queriedCrseYear.getDSA().getRejectedReason());
	}

	/**
	 * This method is responsible for: - Updating contribution details from the passed CrseYear object to the
	 * Contribution managed bean
	 */
	private void updateContributionBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		crseYear.getContribution().setParental(queriedCrseYear.getContribution().getParental());
		crseYear.getContribution().setResidual(queriedCrseYear.getContribution().getResidual());
		crseYear.getContribution().setSpouse(queriedCrseYear.getContribution().getSpouse());
		crseYear.getContribution().setStudent(queriedCrseYear.getContribution().getStudent());
		crseYear.getContribution().setTotal(queriedCrseYear.getContribution().getTotal());
	}

	/**
	 * This method is responsible for: - Updating study abroad details from the passed CrseYear object to the
	 * StudyAbroad managed bean
	 */
	private void updateStudyAbroadBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		crseYear.getStudyAbroad().setIsStudyingAbroad(queriedCrseYear.getStudyAbroad().isIsStudyingAbroad());
		if (queriedCrseYear.getStudyAbroad().isIsStudyingAbroad()) {
			this.getInfoGroupRendering().setRenderStudyAbroad(true);
			crseYear.getStudyAbroad().setCountry(queriedCrseYear.getStudyAbroad().getCountry());
			crseYear.getStudyAbroad().setStartDate(queriedCrseYear.getStudyAbroad().getStartDate());
			crseYear.getStudyAbroad().setEndDate(queriedCrseYear.getStudyAbroad().getEndDate());
			crseYear.getStudyAbroad().setIsErasmus(queriedCrseYear.getStudyAbroad().isIsErasmus());
			crseYear.getStudyAbroad().setIsNonErasmus(queriedCrseYear.getStudyAbroad().isIsNonErasmus());
		} else {
			this.getInfoGroupRendering().setRenderStudyAbroad(false);
		}
	}

	/**
	 * This method is responsible for: - Updating loan details from the passed Session object to the loan related
	 * managed beans - Contact, LoanDetails, FeeLoanDetails and LoanAwarded
	 * 
	 * The method will not try to populate any ArrayList if the CrseYear object does not contain the relevant objects
	 */
	private void updateLoanBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		crseYear.getLoan().getContactOne().setContactName(queriedCrseYear.getLoan().getContactOne().getContactName());
		crseYear.getLoan().getContactOne().setAddrL1(queriedCrseYear.getLoan().getContactOne().getAddrL1());
		crseYear.getLoan().getContactOne().setAddrL2(queriedCrseYear.getLoan().getContactOne().getAddrL2());
		crseYear.getLoan().getContactOne().setAddrL3(queriedCrseYear.getLoan().getContactOne().getAddrL3());
		crseYear.getLoan().getContactOne().setPostCode(queriedCrseYear.getLoan().getContactOne().getPostCode());
		crseYear.getLoan().getContactOne().setTeleNo(queriedCrseYear.getLoan().getContactOne().getTeleNo());

		crseYear.getLoan().getContactTwo().setContactName(queriedCrseYear.getLoan().getContactTwo().getContactName());
		crseYear.getLoan().getContactTwo().setAddrL1(queriedCrseYear.getLoan().getContactTwo().getAddrL1());
		crseYear.getLoan().getContactTwo().setAddrL2(queriedCrseYear.getLoan().getContactTwo().getAddrL2());
		crseYear.getLoan().getContactTwo().setAddrL3(queriedCrseYear.getLoan().getContactTwo().getAddrL3());
		crseYear.getLoan().getContactTwo().setPostCode(queriedCrseYear.getLoan().getContactTwo().getPostCode());
		crseYear.getLoan().getContactTwo().setTeleNo(queriedCrseYear.getLoan().getContactTwo().getTeleNo());

		crseYear.getLoan().getLoanDetails().setIsBankrupt(queriedCrseYear.getLoan().getLoanDetails().getIsBankrupt());
		crseYear.getLoan().getLoanDetails().setLoanAmount(queriedCrseYear.getLoan().getLoanDetails().getLoanAmount());
		crseYear.getLoan().getLoanDetails().setLoanGiven(queriedCrseYear.getLoan().getLoanDetails().getLoanGiven());
		crseYear.getLoan().getLoanDetails().setLoanSignatureDate(queriedCrseYear.getLoan().getLoanDetails().getLoanSignDate());
		crseYear.getLoan().getLoanDetails().setMaximumLoan(queriedCrseYear.getLoan().getLoanDetails().getMaximumLoan());
		crseYear.getLoan().getLoanDetails().setNINO(queriedCrseYear.getLoan().getLoanDetails().getNINO());
		crseYear.getLoan().getLoanDetails().setNoNINOReason(queriedCrseYear.getLoan().getLoanDetails().getNoNINOReason());

		crseYear.getLoan().getFeeLoanDetails().setCommenceSession(queriedCrseYear.getLoan().getFeeLoanDetails().getCommenceSession());
		crseYear.getLoan().getFeeLoanDetails().setFeeLoanAmount(queriedCrseYear.getLoan().getFeeLoanDetails().getFeeLoanAmount());
		crseYear.getLoan().getFeeLoanDetails().setFeeLoanCharged(queriedCrseYear.getLoan().getFeeLoanDetails().getFeeLoanCharged());
		crseYear.getLoan().getFeeLoanDetails().setFeeLoanGiven(queriedCrseYear.getLoan().getFeeLoanDetails().getFeeLoanGiven());
		crseYear.getLoan().getFeeLoanDetails().setFeeLoanSignatureDate(queriedCrseYear.getLoan().getFeeLoanDetails().getFeeLoanSignDate());
		crseYear.getLoan().getFeeLoanDetails().setMaximumFeeLoan(queriedCrseYear.getLoan().getFeeLoanDetails().getMaximumFeeLoan());

		if (queriedCrseYear.getLoan().getLoanAwarded() != null && queriedCrseYear.getLoan().getLoanAwarded().length != 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.LoanAwarded loan : queriedCrseYear.getLoan().getLoanAwarded()) {
				com.webmethods.caf.studentquery.LoanAwarded iteratedLoanAwarded = new com.webmethods.caf.studentquery.LoanAwarded();
				iteratedLoanAwarded.setAmount(loan.getAmount());
				iteratedLoanAwarded.setAwardType(loan.getAwardType());
				iteratedLoanAwarded.setContributionAmount(loan.getContribAmount());
				iteratedLoanAwarded.setNetAmount(loan.getNetAmount());
				iteratedLoanAwarded.setUnclaimmedAmount(loan.getUnclaimedAmount());
				crseYear.getLoan().getLoanAwarded().add(iteratedLoanAwarded);
				iteratedLoanAwarded = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating instalments details from the passed CrseYear object to an ArrayList of
	 * Instalment managed beans
	 * 
	 * The method will not try to populate the ArrayList if the CrseYear object contains no instalments objects
	 */
	private void updateInstalmentsBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		if (queriedCrseYear.getInstalments() != null && queriedCrseYear.getInstalments().length != 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.Instalments instalment : queriedCrseYear.getInstalments()) {
				com.webmethods.caf.studentquery.Instalment iteratedInstalment = new com.webmethods.caf.studentquery.Instalment();
				iteratedInstalment.setAmount(instalment.getAmount());
				iteratedInstalment.setAwardTypeDescription(instalment.getAwardTypeDescription());
				iteratedInstalment.setAdhocType(instalment.getAdhocType());
				iteratedInstalment.setContributionAmount(instalment.getContributionAmount());
				iteratedInstalment.setDueDate(instalment.getDueDate());
				iteratedInstalment.setNetAmount(instalment.getNetAmount());
				iteratedInstalment.setPaid(instalment.getPaid());
				iteratedInstalment.setPaymentMethod(instalment.getPaymentMethod());
				iteratedInstalment.setRecoveredAmount(instalment.getRecoveredAmount());
				iteratedInstalment.setReturned(instalment.getReturned());
				crseYear.getInstalments().add(iteratedInstalment);
				iteratedInstalment = null;
			}
		}
	}

	/**
	 * This method is responsible for: - Updating attendance data details from the passed CrseYear object to the income
	 * related managed beans - Received, Message
	 * 
	 * The method will not try to populate any ArrayList if the CrseYear object does not contain the relevant objects
	 */
	private void updateAttendanceBean(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.CrseYear queriedCrseYear) {
		com.webmethods.caf.studentquery.CourseYear crseYear = this.getStudent().getSession().getCourseYear();
		crseYear.getAttendance().setAttendAppliedDate(queriedCrseYear.getAttendance().getATTEND_APPLIED_DATE());
		crseYear.getAttendance().setAttendReceivedDate(queriedCrseYear.getAttendance().getATTEND_RECEIVED_DATE());
		crseYear.getAttendance().setEnrolAppliedDate(queriedCrseYear.getAttendance().getENROL_APPLIED_DATE());
		crseYear.getAttendance().setEnrolReceivedDate(queriedCrseYear.getAttendance().getENROL_RECEIVED_DATE());
		crseYear.getAttendance().setIsEnrolConfirmed(queriedCrseYear.getAttendance().isENROL_CONFIRMED());
		crseYear.getAttendance().setIsEnrolRequired(queriedCrseYear.getAttendance().isENROL_REQUIRED());
		crseYear.getAttendance().setIsOngoingAttendanceConfirmed(queriedCrseYear.getAttendance().isONGOING_ATTENDANCE_CONFIRMED());
		crseYear.getAttendance().setIsOngoingRequired(queriedCrseYear.getAttendance().isONGOING_REQUIRED());
		crseYear.getAttendance().setIsRestrictFeeSupportAttend(queriedCrseYear.getAttendance().isRESTRICT_FEE_SUPPORT_ATTEND());
		crseYear.getAttendance().setIsRestrictSupportAttend(queriedCrseYear.getAttendance().isRESTRICT_SUPPORT_ATTEND());
		crseYear.getAttendance().setIsRestrictSupportEnrol(queriedCrseYear.getAttendance().isRESTRICT_SUPPORT_ENROL());
		crseYear.getAttendance().setReleaseFeeAttend(queriedCrseYear.getAttendance().getRELEASE_FEE_ATTEND());
		crseYear.getAttendance().setReleasePaymentsAttend(queriedCrseYear.getAttendance().getRELEASE_PAYMENTS_ATTEND());
		crseYear.getAttendance().setReleasePaymentsEnrol(queriedCrseYear.getAttendance().getRELEASE_PAYMENTS_ENROL());
		crseYear.getAttendance().setRestrictFeeAttend(queriedCrseYear.getAttendance().getRESTRICT_FEE_ATTEND());
		crseYear.getAttendance().setRestrictPaymentsAttend(queriedCrseYear.getAttendance().getRESTRICT_PAYMENTS_ATTEND());
		crseYear.getAttendance().setRestrictPaymentsEnrol(queriedCrseYear.getAttendance().getRESTRICT_PAYMENTS_ENROL());

		if (queriedCrseYear.getAttendance().getReceived() != null && queriedCrseYear.getAttendance().getReceived().length != 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.Received received : queriedCrseYear.getAttendance().getReceived()) {
				com.webmethods.caf.studentquery.Received iteratedReceived = new com.webmethods.caf.studentquery.Received();
				iteratedReceived.setConfirmedCourseYear(received.getCONFIRMED_CRSE_YEAR());
				iteratedReceived.setCourseCode(received.getCOURSE_CODE());
				iteratedReceived.setCourseTitle(received.getCOURSE_TITLE());
				iteratedReceived.setDateCourseChanged(received.getDATE_COURSE_CHANGED());
				iteratedReceived.setDateRecordCreated(received.getDATE_REC_CREATED());
				iteratedReceived.setDuplicate(received.getDUPLICATE());
				iteratedReceived.setEffectiveDateWithdrawn(received.getEFFECTIVE_DATE_WITHDRAWN());
				iteratedReceived.setFileCreationDate(received.getFILE_CREATION_DATE());
				iteratedReceived.setInstitution(received.getINSTITUTION());
				iteratedReceived.setLoaReason(received.getLOA_REASON());
				iteratedReceived.setProcessed(received.getPROCESSED());
				iteratedReceived.setRepeatYearReason(received.getREPEAT_YEAR_REASON());
				iteratedReceived.setSessionCode(received.getSESSION_CODE());
				iteratedReceived.setStatus(received.getSTATUS());
				crseYear.getAttendance().getReceived().add(iteratedReceived);
				iteratedReceived = null;
			}
		}

		if (queriedCrseYear.getAttendance().getMessage() != null && queriedCrseYear.getAttendance().getMessage().length != 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.Message message : queriedCrseYear.getAttendance().getMessage()) {
				com.webmethods.caf.studentquery.Message iteratedMessage = new com.webmethods.caf.studentquery.Message();
				iteratedMessage.setMessage(message.getMESSAGE());
				iteratedMessage.setSession(message.getSESSION());
				iteratedMessage.setType(message.getTYPE());
				crseYear.getAttendance().getMessage().add(iteratedMessage);
				iteratedMessage = null;
			}
		}
	}

	private void updateSelectedSession() {
		String rowID = this.getRowID();
		com.webmethods.caf.studentquery.TimelineTree timeLine = retrieveTimeLine(rowID);
		this.getStudent().getSession().setStudSessionId(timeLine.getStudSessionId());
		this.getStudent().getSession().getCourseYear().release();
		this.getLatestStudCrseYearTimeline(rowID);
	}

	private void updateSelectedCrseYear() {
		String rowID = this.getRowID();
		com.webmethods.caf.studentquery.TimelineTree timeLine = retrieveTimeLine(rowID);
		this.getStudent().getSession().setStudSessionId(this.getStudentTimelineTree().get(Integer.parseInt(timeLine.getParentRowID())).getStudSessionId());
		this.getStudent().getSession().getCourseYear().setStudCrseYear(timeLine.getStudCrseYearId());
	}

	private void getLatestStudCrseYearTimeline(String rowID) {
		ArrayList<String> childrenCrseYears = new ArrayList<String>();
		for (com.webmethods.caf.studentquery.TimelineTree row : this.getStudentTimelineTree()) {
			if (row.getParentRowID().equalsIgnoreCase(rowID)) {
				childrenCrseYears.add(row.getRowID());
			}
		}
		this.getStudent().getSession().getCourseYear()
				.setStudCrseYear(this.getStudentTimelineTree().get(Integer.parseInt(childrenCrseYears.get(childrenCrseYears.size() - 1))).getStudCrseYearId());
	}

	private com.webmethods.caf.studentquery.TimelineTree retrieveTimeLine(String rowID) {
		com.webmethods.caf.studentquery.TimelineTree timeLine = this.getStudentTimelineTree().get(Integer.parseInt(rowID));
		return timeLine;
	}

	private void processSessions() {
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentSession[] sessions = this.getGetStudentTimeline().getResult().getTimeline()
				.getStudSessions();
		ArrayList<com.webmethods.caf.studentquery.TimelineTree> studTimeline = this.getStudentTimelineTree();
		TimelineTree timeLine = new TimelineTree();
		String nodeName = "";
		int rowID = 0;
		int parentRowID = 0;
		for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentSession session : sessions) {
			timeLine = processSession(nodeName, rowID, session);
			studTimeline.add(timeLine);
			timeLine = null;
			parentRowID = rowID;
			rowID++;
			rowID = this.processCrseYears(studTimeline, nodeName, rowID, parentRowID, session);
		}
	}

	private TimelineTree processSession(String nodeName, int rowID, com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentSession session) {
		TimelineTree timeLine = getNewTimeline();
		nodeName = "Session";
		this.updateSessionTimeLine(nodeName, rowID, session, timeLine);
		return timeLine;
	}

	private void updateSessionTimeLine(String nodeName, int rowID, com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentSession session,
			TimelineTree timeLine) {
		timeLine.setRowID(Integer.toString(rowID));
		timeLine.setNodeName(nodeName);
		timeLine.setStudSessionId(session.getStudSessionId());
		timeLine.setDb(this.toDatabaseName(session.getDb()));
		timeLine.setSessionCode(session.getSessionCode());
	}

	private int processCrseYears(ArrayList<com.webmethods.caf.studentquery.TimelineTree> studTimeline, String nodeName, int rowID, int parentRowID,
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentSession session) {
		TimelineTree timeLine;
		com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentCourseYear[] crseYears = session.getStudCrseYears();
		for (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentCourseYear crseYear : crseYears) {
			timeLine = processCrseYear(nodeName, rowID, parentRowID, crseYear);
			studTimeline.add(timeLine);
			timeLine = null;
			rowID++;
		}
		return rowID;
	}

	private TimelineTree processCrseYear(String nodeName, int rowID, int parentRowID,
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentCourseYear crseYear) {
		TimelineTree timeLine;
		timeLine = getNewTimeline();
		nodeName = "Course Year";
		this.updateCrseYearTimeline(nodeName, rowID, parentRowID, timeLine, crseYear);
		return timeLine;
	}

	private void updateCrseYearTimeline(String nodeName, int rowID, int parentRowID, TimelineTree timeLine,
			com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudenttimeline_wsd.StudentCourseYear crseYear) {
		timeLine.setRowID(Integer.toString(rowID));
		timeLine.setParentRowID(Integer.toString(parentRowID));
		timeLine.setNodeName(nodeName);
		timeLine.setStudCrseYearId(crseYear.getStudCrseyearId());
		timeLine.setInstCode(crseYear.getInstCode());
		timeLine.setInstName(crseYear.getInstName());
		timeLine.setCrseCode(crseYear.getCrseCode());
		timeLine.setCrseName(crseYear.getCrseName());
		timeLine.setCrseYearNo(crseYear.getCrseYearNo());
	}

	private void releaseSessionAndCourseYear() {
		this.getStudent().getSession().release();
		this.getStudent().getSession().getCourseYear().release();
	}

	/**
	 * Utility method that returns a new TImeLine managed bean for population
	 * 
	 * @return timeLine
	 */
	private TimelineTree getNewTimeline() {
		TimelineTree timeLine = new com.webmethods.caf.studentquery.TimelineTree();
		timeLine.release();
		return timeLine;
	}

	/**
	 * This method passes back the rowID parameter from the current request
	 * 
	 * @return rowID
	 */
	private String getRowID() {
		return PortalServlet.getCurrentRequest().getParameter("rowID");
	}

	private String getUniqueId() {
		return PortalServlet.getCurrentRequest().getParameter("uniqueId");
	}

	/**
	 * Get passed control parameter from current request
	 */
	private String getSearchedStudentRefNo() {
		return PortalServlet.getCurrentRequest().getParameter("searchedStudentRefNo");
	}

	/**
	 * Utility method to convert database sting identifier to plain english
	 */
	private String toDatabaseName(String db) {
		if (db != null) {
			if (db.equalsIgnoreCase("S")) {
				return "StEPS";
			} else if (db.equalsIgnoreCase("G")) {
				return "GRASS";
			} else {
				return "";
			}
		} else
			return "";
	}

	/**
	 * Returns Boolean isAsync, used to determine if an async or syncronous request has been made
	 * 
	 * @return isAsync
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	public java.lang.String getShowButton() {

		return showButton;
	}

	public void setShowButton(java.lang.String showButton) {
		this.showButton = showButton;
	}

	public java.lang.String getHideButton() {

		return hideButton;
	}

	public void setHideButton(java.lang.String hideButton) {
		this.hideButton = hideButton;
	}

	public java.lang.Boolean getNoRecordFound()  {
		
		return noRecordFound;
	}

	public void setNoRecordFound(java.lang.Boolean noRecordFound)  {
		this.noRecordFound = noRecordFound;
	}

}