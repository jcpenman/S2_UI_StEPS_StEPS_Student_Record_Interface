/**
 * 
 */
package com.webmethods.caf.supplementarygrants;

/**
 * @author SAAS02
 *
 */

public class SupplementaryGrantsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.supplementarygrants.SupplementaryGrants supplementaryGrants = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.GetLpcg_WSC getLpcg = null;
	private com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.GetDep_WSC getDep = null;
	private com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.GetLpg_WSC getLpg = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider dependantsProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider loneParentGrantProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DEPENDANTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DependantsProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.Dependant"},
		{"#{DependantsProvider.rowVariable}", "dependant"},
		{"#{DependantsProvider.array}", "#{SupplementaryGrantsDefaultviewView.getDep.result.dependants}"},
	};
	private static final String[][] LONEPARENTGRANTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{LoneParentGrantProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.LPG"},
		{"#{LoneParentGrantProvider.rowVariable}", "loneParentGrant"},
		{"#{LoneParentGrantProvider.array}", "#{SupplementaryGrantsDefaultviewView.getLpg.result.loneParentGrant}"},
	};
	private static final String[][] GETDEP_PROPERTY_BINDINGS = new String[][] {
		{"#{getDep.authCredentials.requiresAuth}", "true"},
		{"#{getDep.autoRefresh}", "false"},
		{"#{getDep.parameters.getDep.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.stud_session_id}"},
		{"#{getDep.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.SuppGrants.WSD:getDep_WSD"},
		{"#{getDep.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDep.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLPG_PROPERTY_BINDINGS = new String[][] {
		{"#{getLpg.authCredentials.requiresAuth}", "true"},
		{"#{getLpg.autoRefresh}", "false"},
		{"#{getLpg.parameters.getLpg.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.stud_session_id}"},
		{"#{getLpg.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.SuppGrants.WSD:getLpg_WSD"},
		{"#{getLpg.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLpg.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLPCG_PROPERTY_BINDINGS = new String[][] {
		{"#{getLpcg.authCredentials.requiresAuth}", "true"},
		{"#{getLpcg.autoRefresh}", "false"},
		{"#{getLpcg.parameters.getLpcg.stud_session_id_in}", "#{SupplementaryGrantsDefaultviewView.stud_session_id}"},
		{"#{getLpcg.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.SuppGrants.WSD:getLpcg_WSD"},
		{"#{getLpcg.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLpcg.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.supplementarygrants.SupplementaryGrants getSupplementaryGrants()  {
		if (supplementaryGrants == null) {
		    supplementaryGrants = (com.webmethods.caf.supplementarygrants.SupplementaryGrants)resolveExpression("#{SupplementaryGrants}");
		}
		return supplementaryGrants;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id)  {
		this.stud_session_id = stud_session_id;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.GetDep_WSC getGetDep()  {
		if (getDep == null) {
		    getDep = (com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.GetDep_WSC)resolveExpression("#{GetDep}");
		}
	
	    resolveDataBinding(GETDEP_PROPERTY_BINDINGS, getDep, "getDep", false, false);
		return getDep;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.GetLpg_WSC getGetLpg()  {
		if (getLpg == null) {
		    getLpg = (com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.GetLpg_WSC)resolveExpression("#{GetLpg}");
		}
	
	    resolveDataBinding(GETLPG_PROPERTY_BINDINGS, getLpg, "getLpg", false, false);
		return getLpg;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.GetLpcg_WSC getGetLpcg()  {
		if (getLpcg == null) {
		    getLpcg = (com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.GetLpcg_WSC)resolveExpression("#{GetLpcg}");
		}
	
	    resolveDataBinding(GETLPCG_PROPERTY_BINDINGS, getLpcg, "getLpcg", false, false);
		return getLpcg;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getDependantsProvider()  {
		if (dependantsProvider == null) {
		    dependantsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{DependantsProvider}");
		}
	
	    resolveDataBinding(DEPENDANTSPROVIDER_PROPERTY_BINDINGS, dependantsProvider, "dependantsProvider", false, false);
		return dependantsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getLoneParentGrantProvider()  {
		if (loneParentGrantProvider == null) {
		    loneParentGrantProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{LoneParentGrantProvider}");
		}
	
	    resolveDataBinding(LONEPARENTGRANTPROVIDER_PROPERTY_BINDINGS, loneParentGrantProvider, "loneParentGrantProvider", false, false);
		return loneParentGrantProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		this.getGetDep().refresh();
		this.getGetLpcg().refresh();
		this.getGetLpg().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_session_id(this.getSupplementaryGrants().getStud_session_id());
			}
		catch (Exception e) {
			log(e);
		}
	}

	
}