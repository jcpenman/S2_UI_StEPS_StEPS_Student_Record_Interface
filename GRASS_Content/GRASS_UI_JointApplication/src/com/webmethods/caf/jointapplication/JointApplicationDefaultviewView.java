/**
 * 
 */
package com.webmethods.caf.jointapplication;

/**
 * @author SAAS02
 *
 */

public class JointApplicationDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	
	
	 
	
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.jointapplication.JointApplication jointApplication = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointapplication_wsd.GetJointApplication_WSC getJointApplication = null;
	private com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointmembers_wsd.GetJointMembers_WSC getJointMembers = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider jaMembersProvider = null;
	private static final String[][] JAMEMBERSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{JaMembersProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointmembers_wsd.JAMembersList"},
		{"#{JaMembersProvider.rowVariable}", "JAMember"},
		{"#{JaMembersProvider.array}", "#{JointApplicationDefaultviewView.getJointMembers.result.JAMembers}"},
	};
	private static final String[][] GETJOINTAPPLICATION_PROPERTY_BINDINGS = new String[][] {
		{"#{getJointApplication.authCredentials.requiresAuth}", "true"},
		{"#{getJointApplication.autoRefresh}", "false"},
		{"#{getJointApplication.parameters.getJointApplication.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}"},
		{"#{getJointApplication.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.JointApplication.WSD:getJointApplication_WSD"},
		{"#{getJointApplication.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getJointApplication.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETJOINTMEMBERS_PROPERTY_BINDINGS = new String[][] {
		{"#{getJointMembers.authCredentials.requiresAuth}", "true"},
		{"#{getJointMembers.autoRefresh}", "false"},
		{"#{getJointMembers.parameters.getJointMembers.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}"},
		{"#{getJointMembers.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.JointApplication.WSD:getJointMembers_WSD"},
		{"#{getJointMembers.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getJointMembers.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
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

	public com.webmethods.caf.jointapplication.JointApplication getJointApplication()  {
		if (jointApplication == null) {
		    jointApplication = (com.webmethods.caf.jointapplication.JointApplication)resolveExpression("#{JointApplication}");
		}
		return jointApplication;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id)  {
		this.stud_session_id = stud_session_id;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointapplication_wsd.GetJointApplication_WSC getGetJointApplication()  {
		if (getJointApplication == null) {
		    getJointApplication = (com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointapplication_wsd.GetJointApplication_WSC)resolveExpression("#{GetJointApplication}");
		}
	
	    resolveDataBinding(GETJOINTAPPLICATION_PROPERTY_BINDINGS, getJointApplication, "getJointApplication", false, false);
		return getJointApplication;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointmembers_wsd.GetJointMembers_WSC getGetJointMembers()  {
		if (getJointMembers == null) {
		    getJointMembers = (com.webmethods.caf.is.wsclient.grass_ui.jointapplication.wsd.getjointmembers_wsd.GetJointMembers_WSC)resolveExpression("#{GetJointMembers}");
		}
	
	    resolveDataBinding(GETJOINTMEMBERS_PROPERTY_BINDINGS, getJointMembers, "getJointMembers", false, false);
		return getJointMembers;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getJaMembersProvider()  {
		if (jaMembersProvider == null) {
		    jaMembersProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{JaMembersProvider}");
		}
	
	    resolveDataBinding(JAMEMBERSPROVIDER_PROPERTY_BINDINGS, jaMembersProvider, "jaMembersProvider", false, false);
		return jaMembersProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetJointApplication().refresh();
		this.getGetJointMembers().refresh();
	}
	
	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_session_id(this.getJointApplication().getStud_session_id());
		}
		catch (Exception e) {
			log(e);
		}
	}
	
	
}