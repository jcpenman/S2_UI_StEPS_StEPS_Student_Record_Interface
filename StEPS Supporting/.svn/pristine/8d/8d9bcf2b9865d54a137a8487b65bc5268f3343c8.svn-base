/**
 * 
 */
package com.webmethods.caf.employeeactivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import com.webmethods.caf.faces.data.dir.UserModel;
import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class EmployeeActivityDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.employeeactivity.EmployeeActivity employeeActivity = null;
	private java.lang.String currentWorkType;
	private java.lang.String inactivityTime;
	private java.lang.String lastRequestTime;
	private com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.EmpActWSC getAdHocEmployeeActivity = null;
	private com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AuditEmpAct_WSC auditEmployeeActivity = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.GenAdhocQA_WSC generateStudentAdhocQAProcess = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider adHocEmpActivitiesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};

	/*****************************************************************************************************************************************************
	private static final String[][] COMPLETEADHOCTASK_PROPERTY_BINDINGS = new String[][] {
		{"#{completeAdhocTask.authCredentials.requiresAuth}", "true"},
		{"#{completeAdhocTask.autoRefresh}", "false"},
		{"#{completeAdhocTask.parameters.completeAdhocTask.stud_ref_no_in}", "#{EmployeeActivityDefaultviewView.employeeActivity.stud_ref_no}"},
		{"#{completeAdhocTask.parameters.completeAdhocTask.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] CONFIRMTASKTYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] COMPLETETASK_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CANCELTASK_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] AUDITEMPLOYEEACTIVITYWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{auditEmployeeActivityWSC.authCredentials.requiresAuth}", "true"},
		{"#{auditEmployeeActivityWSC.autoRefresh}", "false"},
	};
	private static final String[][] GENERATESTUDENTADHOCQAPROCESSWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{generateStudentAdhocQAProcessWSC.authCredentials.requiresAuth}", "true"},
		{"#{generateStudentAdhocQAProcessWSC.parameters.generateStudentAdhocQAProcess.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{generateStudentAdhocQAProcessWSC.parameters.generateStudentAdhocQAProcess.referenceIDtype}", "STUDENT"},
		{"#{generateStudentAdhocQAProcessWSC.autoRefresh}", "false"},
	};
	private static final String[][] GETADHOCEMPACTIVITYWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getAdHocEmpActivityWSC.authCredentials.requiresAuth}", "true"},
		{"#{getAdHocEmpActivityWSC.autoRefresh}", "false"},
	};
	private static final String[][] REFRESHPORTLET_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARSESSIONFROMSEARCH_PROPERTY_BINDINGS = new String[][] {
	};
	*************************************************************************************************************************************************/
	private static final String[][] GENERATESTUDENTADHOCQAPROCESS_PROPERTY_BINDINGS = new String[][] {
		{"#{generateStudentAdhocQAProcess.authCredentials.requiresAuth}", "true"},
		{"#{generateStudentAdhocQAProcess.autoRefresh}", "false"},
		{"#{generateStudentAdhocQAProcess.parameters.generateStudentAdhocQAProcess.referenceIDtype}", "STUDENT"},
		{"#{generateStudentAdhocQAProcess.parameters.generateStudentAdhocQAProcess.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{generateStudentAdhocQAProcess.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{generateStudentAdhocQAProcess.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{generateStudentAdhocQAProcess.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:generateStudentAdhocQAProcess_WSD"},
	};
	private static final String[][] AUDITEMPLOYEEACTIVITY_PROPERTY_BINDINGS = new String[][] {
		{"#{auditEmployeeActivity.authCredentials.requiresAuth}", "true"},
		{"#{auditEmployeeActivity.autoRefresh}", "false"},
		{"#{auditEmployeeActivity.parameters.auditEmployeeActivity.username}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{auditEmployeeActivity.parameters.auditEmployeeActivity.workType}", "#{EmployeeActivityDefaultviewView.currentWorkType}"},
		{"#{auditEmployeeActivity.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{auditEmployeeActivity.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{auditEmployeeActivity.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.EmployeeActivity.WSD:auditEmployeeActivityWSD"},
	};
	private static final String[][] GETADHOCEMPLOYEEACTIVITY_PROPERTY_BINDINGS = new String[][] {
		{"#{getAdHocEmployeeActivity.authCredentials.requiresAuth}", "true"},
		{"#{getAdHocEmployeeActivity.autoRefresh}", "true"},
		{"#{getAdHocEmployeeActivity.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAdHocEmployeeActivity.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAdHocEmployeeActivity.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.EmployeeActivity.WSD:getAdHocEmployeeActivity_WSD"},
	};
	private static final String[][] ADHOCEMPACTIVITIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{adHocEmpActivitiesProvider.rowVariable}", "adHocEmployeeActivitie"},
		{"#{adHocEmpActivitiesProvider.valueBinding}", "#{adHocEmployeeActivitie.value}"},
		{"#{adHocEmpActivitiesProvider.labelBinding}", "#{adHocEmployeeActivitie.label}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.getGetAdHocEmployeeActivity().getParameters().getGetAdHocEmployeeActivity().setActivitySource(this.getEmployeeActivity().getCancelURL());
		    this.getGetAdHocEmployeeActivity().refresh();
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}	
	    return null;
	}

	public com.webmethods.caf.employeeactivity.EmployeeActivity getEmployeeActivity()  {
		if (employeeActivity == null) {
		    employeeActivity = (com.webmethods.caf.employeeactivity.EmployeeActivity)resolveExpression("#{EmployeeActivity}");
		}
		return employeeActivity;
	}

	public java.lang.String getCurrentWorkType()  {
		return currentWorkType;
	}

	public void setCurrentWorkType(java.lang.String currentWorkType)  {
		this.currentWorkType = currentWorkType;
	}

	public java.lang.String getInactivityTime()  {
		
		return inactivityTime;
	}

	public void setInactivityTime(java.lang.String inactivityTime)  {
		this.inactivityTime = inactivityTime;
	}

	public java.lang.String getLastRequestTime()  {
		
		return lastRequestTime;
	}

	public void setLastRequestTime(java.lang.String lastRequestTime)  {
		this.lastRequestTime = lastRequestTime;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AuditEmpAct_WSC getAuditEmployeeActivity()  {
		if (auditEmployeeActivity == null) {
		    auditEmployeeActivity = (com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AuditEmpAct_WSC)resolveExpression("#{AuditEmployeeActivity}");
		}
	
	    resolveDataBinding(AUDITEMPLOYEEACTIVITY_PROPERTY_BINDINGS, auditEmployeeActivity, "auditEmployeeActivity", false, false);
		return auditEmployeeActivity;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.EmpActWSC getGetAdHocEmployeeActivity()  {
		if (getAdHocEmployeeActivity == null) {
		    getAdHocEmployeeActivity = (com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.EmpActWSC)resolveExpression("#{GetAdHocEmployeeActivity}");
		}
	
	    resolveDataBinding(GETADHOCEMPLOYEEACTIVITY_PROPERTY_BINDINGS, getAdHocEmployeeActivity, "getAdHocEmployeeActivity", false, false);
		return getAdHocEmployeeActivity;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.GenAdhocQA_WSC getGenerateStudentAdhocQAProcess()  {
		if (generateStudentAdhocQAProcess == null) {
		    generateStudentAdhocQAProcess = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.GenAdhocQA_WSC)resolveExpression("#{GenerateStudentAdhocQAProcess}");
		}
	
	    resolveDataBinding(GENERATESTUDENTADHOCQAPROCESS_PROPERTY_BINDINGS, generateStudentAdhocQAProcess, "generateStudentAdhocQAProcess", false, false);
		return generateStudentAdhocQAProcess;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAdHocEmpActivitiesProvider()  {
		if (adHocEmpActivitiesProvider == null) {
		    adHocEmpActivitiesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AdHocEmpActivitiesProvider}");
		}
	
	    resolveDataBinding(ADHOCEMPACTIVITIESPROVIDER_PROPERTY_BINDINGS, adHocEmpActivitiesProvider, "adHocEmpActivitiesProvider", false, false);
		return adHocEmpActivitiesProvider;
	}

	public void setAdHocEmpActivitiesProvider(com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider adHocEmpActivitiesProvider)  {
		this.adHocEmpActivitiesProvider = adHocEmpActivitiesProvider;
	}

	/**
	 * Action method
	 * This method is called when the user confirms that the AdHoc Work Type to be logged
	 * @return null
	 */
	public String confirmTaskType() {
		try {
			//Set the portlet preference to record that the work type has been confirmed
	    	this.getEmployeeActivity().setTaskConfirmed(true);
	    	this.getEmployeeActivity().setRenderPortlet("true");
	    	
	    	//Store preferences as they seemed to be getting lost when using the UI
	    	this.getEmployeeActivity().storePreferences();

	    	IPortletURL confirmedTaskURL = createRenderUrl();
			confirmedTaskURL.clearState();
			confirmedTaskURL.clearParameters();
			confirmedTaskURL.setBaseURL("steps.pages.application.studentrecord.navigation");
			
			IPortletURL thisPortlet = confirmedTaskURL.addPortletURL(this.getEmployeeActivity().getMyAlias());
			thisPortlet.setParameter("taskConfirmed", "true");
			thisPortlet.setParameter("renderPortlet", "true");
			
			IPortletURL recordLockPortlet = confirmedTaskURL.addPortletURL(this.getEmployeeActivity().getRecordLockAlias());
			recordLockPortlet.setParameter("executeLock", "true");
			recordLockPortlet.setParameter("showUpdateButton", "false");
			recordLockPortlet.setParameter("referenceIDType", "STUDENT");
			recordLockPortlet.setParameter("referenceID", this.getEmployeeActivity().getStud_ref_no());
			
			IPortletURL sessNavPortlet = confirmedTaskURL.addPortletURL(this.getEmployeeActivity().getNavigationBarAlias());
			sessNavPortlet.setParameter("stud_ref_no", this.getEmployeeActivity().getStud_ref_no());
			
			// Workaround for URL parameters that go missing intermittently
			// Added to session object
			PortalServlet.getCurrentRequest().getSession().setAttribute("executeLock", "true");
			PortalServlet.getCurrentRequest().getSession().setAttribute("editMode", "false");
			PortalServlet.getCurrentRequest().getSession().setAttribute("currentWorkType", "Confirm-"+this.currentWorkType);
			
			//Set the student reference number input to the Generate AdHoc QA Process service and invoke
			String studRefNo = this.getEmployeeActivity().getStud_ref_no();
			this.getGenerateStudentAdhocQAProcess().getParameters().getGenerateStudentAdhocQAProcess().setReferenceID(studRefNo);
			this.getGenerateStudentAdhocQAProcess().refresh();			

			UserModel usrm = new UserModel();
			this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().setUsername(usrm.getPrincipalID());
			this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().setWorkType(this.getCurrentWorkType());
			
			// Redirect
	    	this.getFacesContext().getExternalContext().redirect(confirmedTaskURL.toString());
	    	
	    	
	    } catch (Exception e) {
	    	log(e);
	    }
	    
		return null;
	}

	/**
	 * Action method
	 * This method is called when the user clicks the complete button so that the AdHoc Work Type is logged in the EMPLOYEE_ACTIVITY table
	 * @return null
	 */
	public String completeTask() {
		try {
			boolean isSearch = this.getEmployeeActivity().getCancelURL().toString().contains("search");
			if (isSearch) {
				this.getAuditEmployeeActivity().refresh();
			}
			if (isSearch == false || this.getAuditEmployeeActivity().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    		
		    	//Reset portlet variables before redirect
				this.getEmployeeActivity().setTaskConfirmed(false);
				this.getEmployeeActivity().setRenderPortlet("false");
				this.setCurrentWorkType(null);
				
				//Store preferences as they seemed to be getting lost when using the UI
				this.getEmployeeActivity().storePreferences();
				
				// Workaround for URL parameters that go missing intermittently
				// Added to session object
				PortalServlet.getCurrentRequest().getSession().setAttribute("executeLock", "false");
				PortalServlet.getCurrentRequest().getSession().setAttribute("editMode", "false");
				this.clearSessionFromSearch();
				IPortletURL confirmedTaskURL = createRenderUrl();
				confirmedTaskURL.clearState();
				confirmedTaskURL.clearParameters();
				confirmedTaskURL.setBaseURL(this.getEmployeeActivity().getFinishURL());
		    	
				//redirectUser(this.getEmployeeActivity().getFinishURL());
				redirectUser(confirmedTaskURL.toString());
		    	
			} else {
				log("Error in Employee Activity : " + this.getAuditEmployeeActivity().getResult().getError_text());
				log("Service parameters (" + this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().getUsername() + ", " +
						this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().getWorkType() + ")");
			}
		} catch (Exception e) {
			log(e);
		}

		return null;
	}

	/**
	 * Action method
	 * This method is called when the user clicks the cancel button so that the request is redirected to the search page
	 * @return null
	 */
	
	
	/**
	 * Action method
	 * This method clears the session attribute currentWorkType when the user has come from the search page
	 * @return null
	 */
	public String clearSessionFromSearch() {
	    PortalServlet.getCurrentRequest().getSession().setAttribute("currentWorkType", "");
		this.currentWorkType="";
	
		return null;
	}

	/**
	 * Action method
	 * This method is called to refresh the Inactivity Time when the portlet has been refreshed
	 * @return null
	 */
	public String refreshPortlet() {
	    this.updateInactivityTime();
	    
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		String currentWT = (String) PortalServlet.getCurrentRequest().getSession().getAttribute("currentWorkType");
		if(currentWT != null && !"".equalsIgnoreCase(currentWT)){
			if(currentWT.startsWith("Confirm-")){
				this.currentWorkType=currentWT.substring(8);
			}
		}
		super.beforeRenderResponse();
		getAdHocEmpActivitiesProvider().setArray(getGetAdHocEmployeeActivity().getResult().getAdHocEmployeeActivities());
		this.updateLastRequestTime();
		this.updateInactivityTime();
	}

	/**
	 * A utility method to redirect the request
	 * @param redirectAlias
	 */
	private void redirectUser(String redirectAlias) {
		try {
			IPortletURL portletURL = createRenderUrl();
			portletURL.setBaseURL(redirectAlias);
			portletURL.setTargetView(null);
	    	this.getFacesContext().getExternalContext().redirect(portletURL.toString());
	    } catch (Exception e) {
	    	log(e);
	    }
	}

	/**
	 * This method updates the Inactivity Time
	 */
	private void updateInactivityTime() {
		int inactivityTime = 0;
		try {
			if(this.getEmployeeActivity().getInactiveTime() != null && !(this.getEmployeeActivity().getInactiveTime().equalsIgnoreCase("")) && !(Integer.parseInt(this.getEmployeeActivity().getInactiveTime()) < 1)) {
				inactivityTime = Integer.parseInt(this.getEmployeeActivity().getInactiveTime());
			} else {
				inactivityTime = 1000;
			}
			
		} catch (Exception e) {
			log(e);
		}
		this.setInactivityTime(Integer.toString(inactivityTime));
	}

	/**
	 * This method updates the Last Request Time
	 */
	private void updateLastRequestTime() {
		Date now = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
		String time = formatter.format(now);
		this.setLastRequestTime(time);
	}

	/**
	 * Action method
	 * This method is called when the user clicks the cancel button so that the request is redirected to the search page
	 * @return null
	 */
	public String cancelAndReturnToSearch() {
		try {
			//Reset portlet variables before redirect
	    	this.getEmployeeActivity().setTaskConfirmed(false);
	    	this.getEmployeeActivity().setRenderPortlet("false");
	    	this.setCurrentWorkType(null);
	    	
	    	//Store preferences as they seemed to be getting lost when using the UI
			this.getEmployeeActivity().storePreferences();	
			
			// Workaround for URL parameters that go missing intermittently
			// Added to session object
			PortalServlet.getCurrentRequest().getSession().setAttribute("executeLock", "false");
			this.clearSessionFromSearch();
			redirectUser(this.getEmployeeActivity().getCancelURL());
			
	    } catch (Exception e) {
	    	log(e);
	    }
		return null;
	    
	}

	
}