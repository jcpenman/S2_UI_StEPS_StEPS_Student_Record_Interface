/**
 * 
 */
package com.webmethods.caf.availablecourses;

/**
 * @author Paddy
 *
 */

public class AvailableCoursesDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.availablecourses.AvailableCourses availableCourses = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionCodesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SESSIONCODESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SessionCodesProvider.rowVariable}", "sessionCode"},
		{"#{SessionCodesProvider.valueBinding}", "#{sessionCode.value}"},
		{"#{SessionCodesProvider.labelBinding}", "#{sessionCode.value}"},
		{"#{SessionCodesProvider.array}", "#{AvailableCoursesDefaultviewView.getAvailableCourseSessions.result.sessionCodes}"},
	};
	private static final String[][] REFRESHRESULTS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.is.wsclient.grass_ui.courses.wsd.getcoursetree_wsd.GetCourseTree_WSC getCourseTree = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider courseDetailsTreeProvider = null;
	private static final String[][] COURSEDETAILSTREEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{courseDetailsTreeProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.courses.wsd.getcoursetree_wsd.CourseDetailsTree"},
		{"#{courseDetailsTreeProvider.rowVariable}", "courseDetailsTree"},
		{"#{courseDetailsTreeProvider.rowIdBinding}", "#{courseDetailsTree.rowId}"},
		{"#{courseDetailsTreeProvider.array}", "#{AvailableCoursesDefaultviewView.getCourseTree.result.courseDetailsTree}"},
		{"#{courseDetailsTreeProvider.parentIdBinding}", "#{courseDetailsTree.parentRowId}"},
	};
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.AvailCrseSess_WSC getAvailableCourseSessions = null;
	private static final String[][] GETAVAILABLECOURSESESSIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAvailableCourseSessions.authCredentials.requiresAuth}", "true"},
		{"#{getAvailableCourseSessions.autoRefresh}", "false"},
		{"#{getAvailableCourseSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getAvailableCourseSessions_WSD"},
		{"#{getAvailableCourseSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAvailableCourseSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETCOURSETREE_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseTree.authCredentials.requiresAuth}", "true"},
		{"#{getCourseTree.autoRefresh}", "false"},
		{"#{getCourseTree.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Courses.WSD:getCourseTree_WSD"},
		{"#{getCourseTree.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseTree.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.availablecourses.AvailableCourses getAvailableCourses()  {
		if (availableCourses == null) {
		    availableCourses = (com.webmethods.caf.availablecourses.AvailableCourses)resolveExpression("#{AvailableCourses}");
		}
		return availableCourses;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.AvailCrseSess_WSC getGetAvailableCourseSessions()  {
		if (getAvailableCourseSessions == null) {
		    getAvailableCourseSessions = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.AvailCrseSess_WSC)resolveExpression("#{GetAvailableCourseSessions}");
		}
	
	    resolveDataBinding(GETAVAILABLECOURSESESSIONS_PROPERTY_BINDINGS, getAvailableCourseSessions, "getAvailableCourseSessions", false, false);
		return getAvailableCourseSessions;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.courses.wsd.getcoursetree_wsd.GetCourseTree_WSC getGetCourseTree()  {
		if (getCourseTree == null) {
		    getCourseTree = (com.webmethods.caf.is.wsclient.grass_ui.courses.wsd.getcoursetree_wsd.GetCourseTree_WSC)resolveExpression("#{GetCourseTree}");
		}
	
	    resolveDataBinding(GETCOURSETREE_PROPERTY_BINDINGS, getCourseTree, "getCourseTree", false, false);
		return getCourseTree;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionCodesProvider()  {
		if (sessionCodesProvider == null) {
		    sessionCodesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SessionCodesProvider}");
		}
	
	    resolveDataBinding(SESSIONCODESPROVIDER_PROPERTY_BINDINGS, sessionCodesProvider, "sessionCodesProvider", false, false);
		return sessionCodesProvider;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getCourseDetailsTreeProvider()  {
		if (courseDetailsTreeProvider == null) {
		    courseDetailsTreeProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{CourseDetailsTreeProvider}");
		}
	
	    resolveDataBinding(COURSEDETAILSTREEPROVIDER_PROPERTY_BINDINGS, courseDetailsTreeProvider, "courseDetailsTreeProvider", false, false);
		return courseDetailsTreeProvider;
	}

	/**
	 * Action Method.
	 * This method will invoked the service to refresh the course list and refresh the tree control bean
	 * @return OUTCOME_OK
	 */
	public String refreshResults() {
		this.getGetAvailableCourseSessions().refresh();
	    this.getGetCourseTree().refresh();
	    
		return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.refreshResults();
	}
	
}