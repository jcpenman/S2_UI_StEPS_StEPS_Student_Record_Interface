/**
 * 
 */
package com.webmethods.caf.portletnavigation;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.IContextProvider;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.portal.bizPolicy.impl.ContextProvider;
import com.webmethods.portal.system.PortalSystem;

/**
 * @author Paddy
 *
 */

public class PortletNavigationDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.portletnavigation.PortletNavigation portletNavigation = null;
	private com.webmethods.caf.portletnavigation.StudentData studentData = null;
	private com.webmethods.caf.portletnavigation.ContentTabs contentTabs = null;
	private com.webmethods.caf.portletnavigation.Timer timer = null;
	private static final String DisplayPortletAlias = "steps.pages.application.studentrecord.navigation.displayportlet";
	private java.lang.Boolean isDatabaseChanged;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentdata_wsd.GetStudentData_WSC getStudentData = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.GetContentPortlets_WSC getContentPortlets = null;
	private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.dropalllocks_wsd.DropLocks_WSC dropLocks = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TIMER_PROPERTY_BINDINGS = new String[][] {
	};
/*	private static final String[][] CHANGECONTENTPORTLET_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REDIRECTTOLOGOUT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REFRESHPORTLETS_PROPERTY_BINDINGS = new String[][] {
	};

*/	private static final String[][] CONTENTTABS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETCONTENTPORTLETS_PROPERTY_BINDINGS = new String[][] {
		{"#{getContentPortlets.authCredentials.requiresAuth}", "true"},
		{"#{getContentPortlets.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getContentPortlets.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getContentPortlets.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getContentPortlets_WSD"},
	};
	private static final String[][] GETSTUDENTDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentData.authCredentials.requiresAuth}", "true"},
		{"#{getStudentData.autoRefresh}", "false"},
		{"#{getStudentData.parameters.getStudentData.studCrseYearId}", "#{PortletNavigationDefaultviewView.portletNavigation.stud_crse_year_id}"},
		{"#{getStudentData.parameters.getStudentData.db}", "#{PortletNavigationDefaultviewView.portletNavigation.db}"},
		{"#{getStudentData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Navigation.WSD:getStudentData_WSD"},
	};
	private static final String[][] DROPLOCKS_PROPERTY_BINDINGS = new String[][] {
		{"#{dropLocks.authCredentials.requiresAuth}", "true"},
		{"#{dropLocks.autoRefresh}", "false"},
		{"#{dropLocks.parameters.dropAllLocks.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{dropLocks.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:dropAllLocks_WSD"},
	};
	private static final String[][] STUDENTDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{studentData.scheme}", "#{PortletNavigationDefaultviewView.getStudentData.result.schemeType}"},
		{"#{studentData.name}", "#{PortletNavigationDefaultviewView.getStudentData.result.studentName}"},
		{"#{studentData.debtOnlyMessage}", "#{PortletNavigationDefaultviewView.getStudentData.result.debtOnlyMessage}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.setIsDatabaseChanged(true);
		    this.getContentTabs().release();
		    this.refreshContentPortlets();
			this.getStudentData().release();
		    this.getTimer().release();
		} catch (Exception e) {
			error(e);
			log(e);
		}
	    return null;
	}

	public com.webmethods.caf.portletnavigation.PortletNavigation getPortletNavigation()  {
		if (portletNavigation == null) {
		    portletNavigation = (com.webmethods.caf.portletnavigation.PortletNavigation)resolveExpression("#{PortletNavigation}");
		}
		return portletNavigation;
	}

	public com.webmethods.caf.portletnavigation.StudentData getStudentData()  {
		if (studentData == null) {
		    studentData = (com.webmethods.caf.portletnavigation.StudentData)resolveExpression("#{StudentData}");
		}
	
	    resolveDataBinding(STUDENTDATA_PROPERTY_BINDINGS, studentData, "studentData", false, false);
		return studentData;
	}

	public com.webmethods.caf.portletnavigation.ContentTabs getContentTabs()  {
		if (contentTabs == null) {
		    contentTabs = (com.webmethods.caf.portletnavigation.ContentTabs)resolveExpression("#{ContentTabs}");
		}
	
	    resolveDataBinding(CONTENTTABS_PROPERTY_BINDINGS, contentTabs, "contentTabs", false, false);
		return contentTabs;
	}

	public com.webmethods.caf.portletnavigation.Timer getTimer()  {
		if (timer == null) {
		    timer = (com.webmethods.caf.portletnavigation.Timer)resolveExpression("#{Timer}");
		}
	
	    resolveDataBinding(TIMER_PROPERTY_BINDINGS, timer, "timer", false, false);
		return timer;
	}

	public java.lang.Boolean getIsDatabaseChanged()  {
		
		return isDatabaseChanged;
	}

	public void setIsDatabaseChanged(java.lang.Boolean isDatabaseChanged)  {
		this.isDatabaseChanged = isDatabaseChanged;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.GetContentPortlets_WSC getGetContentPortlets()  {
		if (getContentPortlets == null) {
		    getContentPortlets = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.GetContentPortlets_WSC)resolveExpression("#{GetContentPortlets}");
		}
	
	    resolveDataBinding(GETCONTENTPORTLETS_PROPERTY_BINDINGS, getContentPortlets, "getContentPortlets", false, false);
		return getContentPortlets;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentdata_wsd.GetStudentData_WSC getGetStudentData()  {
		if (getStudentData == null) {
		    getStudentData = (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getstudentdata_wsd.GetStudentData_WSC)resolveExpression("#{GetStudentData}");
		}
	
	    resolveDataBinding(GETSTUDENTDATA_PROPERTY_BINDINGS, getStudentData, "getStudentData", false, false);
		return getStudentData;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.dropalllocks_wsd.DropLocks_WSC getDropLocks()  {
		if (dropLocks == null) {
		    dropLocks = (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.dropalllocks_wsd.DropLocks_WSC)resolveExpression("#{DropLocks}");
		}
	
	    resolveDataBinding(DROPLOCKS_PROPERTY_BINDINGS, dropLocks, "dropLocks", false, false);
		return dropLocks;
	}

	public String refreshPortlets() {
	    this.getContentTabs().refreshRelevantPortlets();
		if (this.getIsDatabaseChanged()) {
			this.setInitialContentPortlet();
		}
		return null;
	}

	public String changeContentPortlet() {
		try {
	    	this.getPortletNavigation().setPortletProvide(this.getContentTabs().getChosenContentPortlet());
	    } catch (Exception e) {
	    	log(e);
	    }
	    
		return null;
	}

	/**
	 * Added on the advice of Paddy Grace to resolve the Ghosting issue 
	 * 
	 * J Wynne 05/03/2014
	 */
	public String redirectToLogOut() {
		try {
			this.getDropLocks().refresh();
			// Get the list of all sessions on MWS, by accessing the contexts as session is stored inside the context.
			IContextProvider contextProvider = (IContextProvider)PortalSystem.getContextProvider();
			List<?> sessionList  = contextProvider.getContexts();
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
			HttpServletResponse httpservletresponse = (HttpServletResponse) this.getFacesContext().getExternalContext().getResponse();
			httpservletresponse.sendRedirect("/?method=logout&returnUrl=/");
		} catch (Exception e) {
			log(e);
		}

		return null;
	}	
	
	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();

		try {
			if(this.checkIsPageEntry()) {
				this.resetPortletData();
			}
			this.refreshStudentData();
			this.synchContentTabs();
			this.checkPortletProvide();
			if(this.getIsDatabaseChanged()) {
				this.setInitialContentPortlet();
			}
			this.checkRefreshDisplayPortletScript();
			this.updateLastRequestTime();
			this.updateInactivityTime();
		} catch (Exception e) {
			log(e);
		}
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.setIsDatabaseChanged(false);
	}

	/**
	 * 
	 */
	private boolean checkIsPageEntry() throws Exception {
		String source = ""; 
		IContext context = null;
		try {
			context = ContextFactory.acquireContext(false);
			source = (String) context.getAttribute("sourcepn", IContext.SCOPE_SESSION); // Defect 327
			
			// If source is null then check if request originated from business console
			source = (source == null || source.isEmpty() ? this.getPortletNavigation().getBusConsole() : source);

		} catch (PortalException e) {
			log(e);
		}
		if(source != null || "".equalsIgnoreCase(source)) {
			if(source.length() > 1) {
				context.setAttribute("sourcepn", "", IContext.SCOPE_SESSION);
				this.getPortletNavigation().setBusConsole(""); // Reset the business console preference
				return true;
			}
		}
		
		return false;
	}

	/**
	 * 
	 */
	private void resetPortletData() {
		this.getStudentData().release();
		this.getContentTabs().release();
		this.setInitialContentPortlet();
	}

	private void refreshContentPortlets() {
		this.getGetContentPortlets().refresh();
		com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.ContentPortlet[] cps = this.getGetContentPortlets().getResult().getContentPortlets();
		ArrayList<String[]> contentPortlets = new ArrayList<String[]>();
		for(com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.ContentPortlet cp : cps) {
			String[] contentPortlet = new String[] {cp.getPortalAlias(), cp.getDisplayLabel(), cp.getRelevantDatabase()};
			contentPortlets.add(contentPortlet);
		}
		this.getContentTabs().setContentPortlets(contentPortlets);
		this.getContentTabs().refreshRelevantPortlets();
	}

	private void refreshStudentData() {
		this.getGetStudentData().refresh();
		this.getStudentData().setName(this.getGetStudentData().getResult().getStudentName());
		this.getStudentData().setScheme(this.getGetStudentData().getResult().getSchemeType());

	}

	private void synchContentTabs() throws Exception {
		this.getContentTabs().setScheme(this.getStudentData().getScheme());
		this.checkDatabaseViewed();
		this.getContentTabs().setChosenDatabase(this.getPortletNavigation().getDb());
		this.getContentTabs().setSessionCode(this.getPortletNavigation().getSessionCode());
		this.getContentTabs().refreshRelevantPortlets();
	}

	private void checkDatabaseViewed() throws Exception {
		if(this.getContentTabs().getChosenDatabase().equalsIgnoreCase(this.getPortletNavigation().getDb())) {
			this.setIsDatabaseChanged(false);
		} else {
			this.setIsDatabaseChanged(true);
		}
	}

	private void checkPortletProvide() throws Exception {
		this.checkPortletProvidePopulated();
		this.checkCurrentPortletValidForSession();
	}

	/**
	 * @throws Exception
	 */
	private void checkCurrentPortletValidForSession() throws Exception {
		boolean isPortletValidForSession = false;
		for(String [] rp :this.getContentTabs().getRelevantPortlets()) {
			if(rp[0].equalsIgnoreCase(this.getPortletNavigation().getPortletProvide())) isPortletValidForSession = true;
		}
		if(!isPortletValidForSession) {
			this.setInitialContentPortlet();
		}
	}

	/**
	 * @throws Exception
	 */
	private void checkPortletProvidePopulated() throws Exception {
		if(this.getPortletNavigation().getPortletProvide() == null || this.getPortletNavigation().getPortletProvide().equalsIgnoreCase("")) {
			this.getPortletNavigation().setPortletProvide("");
			this.setInitialContentPortlet();
		}
	}

	private void checkRefreshDisplayPortletScript() {
		if(this.getContentTabs().getRefreshDisplayPortletScript() == null || this.getContentTabs().getRefreshDisplayPortletScript().equalsIgnoreCase("")) {
			this.createRefreshDisplayPortletScript();
		}
	}

	private String createRefreshDisplayPortletScript() {
		String script = "var displayportletinclude = CAF.model('";
		script += this.getClientIds().getValue(DisplayPortletAlias + "#displayBlockPanel").toString();
		script += "'); if(displayportletinclude!=null){displayportletinclude.refresh();}";
		this.getContentTabs().setRefreshDisplayPortletScript(script);
	
		return null;
	}

	private void setInitialContentPortlet() {
		try {
			if(this.getPortletNavigation().getDb() != null && this.getPortletNavigation().getDb().equals("S")) {
				this.getContentTabs().setChosenContentPortlet("steps.pages.application.studentrecord.content.steps.steps_studentsummary.portlet");
				this.getPortletNavigation().setPortletProvide("steps.pages.application.studentrecord.content.steps.steps_studentsummary.portlet");
			}
			else if(this.getPortletNavigation().getDb() != null && this.getPortletNavigation().getDb().equals("G")) {
				this.getContentTabs().setChosenContentPortlet("steps.pages.application.studentrecord.content.grass.grass_studentdetails.portlet");
				this.getPortletNavigation().setPortletProvide("steps.pages.application.studentrecord.content.grass.grass_studentdetails.portlet");
			} else {
				this.getContentTabs().setChosenContentPortlet("");
				this.getPortletNavigation().setPortletProvide("");
			}
		}
		catch(Exception e) {
			log(e);
		}
	}

	private void updateInactivityTime() {
		int inactivityTime = 0;
		try {
			if(this.getPortletNavigation().getInactiveTime() != null && !(this.getPortletNavigation().getInactiveTime().equalsIgnoreCase("")) && !(Integer.parseInt(this.getPortletNavigation().getInactiveTime()) < 1)) {
				inactivityTime = Integer.parseInt(this.getPortletNavigation().getInactiveTime());
			} else {
				inactivityTime = 1000;
			}
			
		} catch (Exception e) {
			log(e);
		}
		this.getTimer().setInactivityTime(Integer.toString(inactivityTime));
	}

	private void updateLastRequestTime() {
		Date now = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
		String time = formatter.format(now);
		this.getTimer().setLastRequestTime(time);
	}

}