/**
 * 
 */
package com.webmethods.caf.dropalllockslogout;

import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.IContextProvider;
import com.webmethods.portal.bizPolicy.impl.ContextProvider;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.portal.system.PortalSystem;

/**
 * @author Neil
 *
 */

public class DropAllLocksLogoutDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.dropalllockslogout.DropAllLocksLogout dropAllLocksLogout = null;
	private static final String[][] DROPALLLOCKSWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{dropAllLocksWSC.authCredentials.requiresAuth}", "true"},
		{"#{dropAllLocksWSC.parameters.dropAllLocks.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private com.webmethods.caf.recordlock.RecordLockDefaultviewView recordLockDefaultviewView = null;
	private static final String[][] RECORDLOCKDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{recordLockDefaultviewView.expireWithPageFlow}", "true"},
	};
	private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.dropalllocks_wsd.DropAllLocks_WSC dropAllLocks = null;
	private static final String[][] DROPLOCKSANDLOGOUT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DROPALLLOCKS_PROPERTY_BINDINGS = new String[][] {
		{"#{dropAllLocks.authCredentials.requiresAuth}", "true"},
		{"#{dropAllLocks.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{dropAllLocks.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{dropAllLocks.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:dropAllLocks_WSD"},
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

	public com.webmethods.caf.dropalllockslogout.DropAllLocksLogout getDropAllLocksLogout()  {
		if (dropAllLocksLogout == null) {
		    dropAllLocksLogout = (com.webmethods.caf.dropalllockslogout.DropAllLocksLogout)resolveExpression("#{DropAllLocksLogout}");
		}
		return dropAllLocksLogout;
	}

	public com.webmethods.caf.recordlock.RecordLockDefaultviewView getRecordLockDefaultviewView()  {
		if (recordLockDefaultviewView == null) {
		    recordLockDefaultviewView = (com.webmethods.caf.recordlock.RecordLockDefaultviewView)resolveExpression("#{RecordLockDefaultviewView}");
		}
	
	    resolveDataBinding(RECORDLOCKDEFAULTVIEWVIEW_PROPERTY_BINDINGS, recordLockDefaultviewView, "recordLockDefaultviewView", false, false);
		return recordLockDefaultviewView;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.dropalllocks_wsd.DropAllLocks_WSC getDropAllLocks()  {
		if (dropAllLocks == null) {
		    dropAllLocks = (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.dropalllocks_wsd.DropAllLocks_WSC)resolveExpression("#{DropAllLocks}");
		}
	
	    resolveDataBinding(DROPALLLOCKS_PROPERTY_BINDINGS, dropAllLocks, "dropAllLocks", false, false);
		return dropAllLocks;
	}

	/**
	 * Action method
	 * This method drops all locks associated with the user and resets url parameters back to
	 * default values
	 * 
	 * Modified on advice from Paddy Grace to resolve Ghosting issue
	 * 
	 * J. Wynne 05/03/2014
	 * 
	 * @return OUTCOME_OK
	 */
	public String dropLocksAndLogout() {
	    try
	    {
			this.getDropAllLocks().refresh();
			HttpServletResponse httpservletresponse = (HttpServletResponse)this.getFacesContext().getExternalContext().getResponse();
			IPortletURL logoutURL = createRenderUrl();
			logoutURL.clearState();
			logoutURL.setBaseURL("steps.pages.application.studentrecord.inbox");
			logoutURL.setPortlet("steps.pages.application.studentrecord.inbox.studenttaskinboxbar");
			logoutURL.setParameter("TaskType", "NOTSPECIFIED");
			logoutURL.setParameter("requestSource", "NAVIGATIONBAR");
			logoutURL.setParameter("HeaderTitle", "My");
			this.getFacesContext().getExternalContext().redirect(logoutURL.toString());
			this.getRecordLockDefaultviewView().resetPortletPreferences();
			// Get the list of all sessions on MWS, by accessing the contexts as session is stored inside the context.
			IContextProvider contextProvider = (IContextProvider)PortalSystem.getContextProvider();
			List sessionList  = contextProvider.getContexts();
			// Iterate over all context until a condition is met
			for (Object o: sessionList) {
				IContext context = (IContext)o;
				// Kill session for a particular user
				if (context.getUserID().equals(this.getFacesContext().getExternalContext().getUserPrincipal().getName())){
					HttpSession session = (HttpSession)context.getAttribute(ContextProvider.HTTP_SESSION, IContext.SCOPE_SESSION); 
					if (session != null) {
						session.invalidate();
					}
				}
			}
			httpservletresponse.sendRedirect("/?method=logout&returnUrl=/");
	    }
	    catch(Exception e)
	    {
	    	log("Exception thrown in DropAllLockslogoutDefaultViewview.dropAllLocksLogout()");
	    	log(e.toString());
	    }
		return OUTCOME_OK;
	}		
}