/**
 * 
 */
package com.webmethods.caf.studenttaskview;

/**
 * @author Paddy
 *
 */

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.validator.ValidatorException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;
import com.webmethods.caf.is.document.STEPS_UI_Tasks_Docs_TaskWorkFlowHistory;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.portal.framework.impl.PortalServlet;

public class StudentTaskViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {
	/**
	 * Determines if a de-serialized file is compatible with this class. 
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private String pendErrorDialogScript ;
	public String getPendErrorDialogScript() {
		return pendErrorDialogScript;
	}

	public void setPendErrorDialogScript(String pendErrorDialogScript) {
		this.pendErrorDialogScript = pendErrorDialogScript;
	}

	private com.webmethods.caf.studenttaskview.StudentTaskView studentTaskView = null;
	private com.webmethods.caf.taskclient.StudentTask studentTask = null;
	private com.webmethods.caf.studenttaskview.Timer timer = null;
	private com.webmethods.caf.studenttaskview.Control control = null;
	private com.webmethods.caf.studenttaskview.TaskAttributes taskAttributes = null;
	private com.webmethods.caf.studenttaskview.PendRequest pendRequest = null;
	private com.webmethods.caf.studenttaskview.RouteToRequest routeToRequest = null;
	private java.lang.Boolean renderCompletTaskScriptPanel=true;
	private PrincipalModelList selectedPrincipalList;
	private com.webmethods.caf.faces.data.task.TaskDisplayProvider taskDisplayProvider = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IsApplicationNew_WSC isApplicationNew = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.GetQACount_WSC getQACount = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.SetQACount_WSC setQACount = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IncrementFailedQA_WSC incrementFailedQA = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GetReassignmentReasons_WSC getReassignmentReasons = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.GetWorkQueues_WSC getWorkQueues = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.GetTaskPendStatuses_WSD getTaskPendStatuses = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC getTaskTypeCategories = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.ReassignToTLQ_WSC reassignToTLQ = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.ReassignToWorkQ_WSC reassignToWorkQ = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.ReassignToUser_WSC reassignToUser = null;
	private com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AudEmpA_WSC auditEmployeeActivity = null;
	private com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.AuditCompleteTask_WSC auditCompleteTask = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reassignTLQReasonsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reassignWQReasonsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reassignUserReasonsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider taskPendStatusProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider categoriesByTaskTypeProviderTaskView = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider workQueuesProvider = null;
	private String studcreateID ;
	public String getStudCreateID() {
		return studcreateID;
	}
	public void setStudCreateID(String studentCreationId) {

		log("setter method called to initialize the student creation ID");
		if(studentCreationId!=null){
			this.studcreateID = studentCreationId;
		}
	}


	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};

	private static final String[][] STUDENTTASK_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTask.taskID}", "#{StudentTaskView.taskID}"},
		{"#{StudentTask.autoAccept}", "false"},
		{"#{StudentTask.adhocRouting}", "true"},
	};
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProvider.taskID}", "#{activePreferencesBean.taskID}"},
	};
	private static final String[][] TIMER_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CONTROL_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TASKATTRIBUTES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PENDREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ROUTETOREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETREASSIGNREASON_PROPERTY_BINDINGS = new String[][] {
		{"#{getReassignReason.authCredentials.requiresAuth}", "true"},
		{"#{getReassignReason.autoRefresh}", "false"},
	};
	private static final String[][] ROUTETO_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] FAIL_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RETURNTOINBOX_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] COMPLETE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REFRESHTASK_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CATEGORIESBYTASKTYPEPROVIDERTASKVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{categoriesByTaskTypeProviderTaskView.rowVariable}", "categoriesByTaskType"},
		{"#{categoriesByTaskTypeProviderTaskView.valueBinding}", "#{categoriesByTaskType.categoryName}"},
		{"#{categoriesByTaskTypeProviderTaskView.labelBinding}", "#{categoriesByTaskType.categoryNameDisplayLabel}"},
		{"#{categoriesByTaskTypeProviderTaskView.array}", "#{StudentTaskViewDefaultviewView.getTaskTypeCategories.result.categoriesByTaskType}"},
	};
	private static final String[][] WORKQUEUESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{workQueuesProvider.rowVariable}", "workQueue"},
		{"#{workQueuesProvider.valueBinding}", "#{workQueue.value}"},
		{"#{workQueuesProvider.labelBinding}", "#{workQueue.label}"},
		{"#{workQueuesProvider.array}", "#{StudentTaskViewDefaultviewView.getWorkQueues.result.workQueues}"},
	};
	private static final String[][] APPLICATIONPENDSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{applicationPendStatusProvider.rowVariable}", "applicationPendStatu"},
		{"#{applicationPendStatusProvider.valueBinding}", "#{applicationPendStatu.value}"},
		{"#{applicationPendStatusProvider.labelBinding}", "#{applicationPendStatu.label}"},
		{"#{applicationPendStatusProvider.array}", "#{StudentTaskViewDefaultviewView.getTaskPendStatuses.result.taskPendStatus}"},
	};
	private static final String[][] TASKPENDSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{taskPendStatusProvider.rowVariable}", "taskPendStatu"},
		{"#{taskPendStatusProvider.valueBinding}", "#{taskPendStatu.value}"},
		{"#{taskPendStatusProvider.labelBinding}", "#{taskPendStatu.label}"},
		{"#{taskPendStatusProvider.array}", "#{StudentTaskViewDefaultviewView.getTaskPendStatuses.result.taskPendStatus}"},
	};
	private static final String[][] TASKBUTTONCONTROL_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REASSIGNTLQREASONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReassignTLQReasonsProvider.rowVariable}", "reassignTLQReason"},
		{"#{ReassignTLQReasonsProvider.valueBinding}", "#{reassignTLQReason}"},
		{"#{ReassignTLQReasonsProvider.labelBinding}", "#{reassignTLQReason}"},
		{"#{ReassignTLQReasonsProvider.list}", "#{StudentTaskViewDefaultviewView.routeToRequest.reassignTLQReasons}"},
	};
	private static final String[][] REASSIGNWQREASONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReassignWQReasonsProvider.rowVariable}", "reassignWQReason"},
		{"#{ReassignWQReasonsProvider.valueBinding}", "#{reassignWQReason}"},
		{"#{ReassignWQReasonsProvider.labelBinding}", "#{reassignWQReason}"},
		{"#{ReassignWQReasonsProvider.list}", "#{StudentTaskViewDefaultviewView.routeToRequest.reassignWQReasons}"},
	};
	private static final String[][] REASSIGNUSERREASONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReassignUserReasonsProvider.rowVariable}", "reassignUserReason"},
		{"#{ReassignUserReasonsProvider.valueBinding}", "#{reassignUserReason}"},
		{"#{ReassignUserReasonsProvider.labelBinding}", "#{reassignUserReason}"},
		{"#{ReassignUserReasonsProvider.list}", "#{StudentTaskViewDefaultviewView.routeToRequest.reassignUserReasons}"},
	};
	private static final String[][] REQUESTCHANGETASKTYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CANCELREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DETERMINEWORKQUEUES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETQACOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getQACount.authCredentials.requiresAuth}", "true"},
		{"#{getQACount.autoRefresh}", "false"},
		{"#{getQACount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getQACount_WSD"},
		{"#{getQACount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getQACount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETQACOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{setQACount.authCredentials.requiresAuth}", "true"},
		{"#{setQACount.autoRefresh}", "false"},
		{"#{setQACount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:setQACount_WSD"},
		{"#{setQACount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setQACount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INCREMENTFAILEDQA_PROPERTY_BINDINGS = new String[][] {
		{"#{incrementFailedQA.authCredentials.requiresAuth}", "true"},
		{"#{incrementFailedQA.autoRefresh}", "false"},
		{"#{incrementFailedQA.parameters.incFailedQA.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{incrementFailedQA.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:incrementFailedQA_WSD"},
		{"#{incrementFailedQA.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{incrementFailedQA.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETWORKQUEUES_PROPERTY_BINDINGS = new String[][] {
		{"#{getWorkQueues.authCredentials.requiresAuth}", "true"},
		{"#{getWorkQueues.autoRefresh}", "false"},
		{"#{getWorkQueues.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getWorkQueues_WSD"},
		{"#{getWorkQueues.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getWorkQueues.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETTASKPENDSTATUSES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskPendStatuses.authCredentials.requiresAuth}", "true"},
		{"#{getTaskPendStatuses.autoRefresh}", "false"},
		{"#{getTaskPendStatuses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskPendStatuses_WSD"},
		{"#{getTaskPendStatuses.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskPendStatuses.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETTASKTYPECATEGORIES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskTypeCategories.authCredentials.requiresAuth}", "true"},
		{"#{getTaskTypeCategories.autoRefresh}", "false"},
		{"#{getTaskTypeCategories.parameters.getCategoriesByTaskType.taskType}", "#{StudentTaskViewDefaultviewView.taskAttributes.taskType}"},
		{"#{getTaskTypeCategories.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskTypeCategories_WSD"},
		{"#{getTaskTypeCategories.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskTypeCategories.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETREASSIGNMENTREASONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getReassignmentReasons.authCredentials.requiresAuth}", "true"},
		{"#{getReassignmentReasons.autoRefresh}", "false"},
		{"#{getReassignmentReasons.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getReassignReason_WSD"},
		{"#{getReassignmentReasons.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReassignmentReasons.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REASSIGNTOTLQ_PROPERTY_BINDINGS = new String[][] {
		{"#{reassignToTLQ.authCredentials.requiresAuth}", "true"},
		{"#{reassignToTLQ.autoRefresh}", "false"},
		{"#{reassignToTLQ.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:reassignToTLQ_WSD"},
		{"#{reassignToTLQ.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reassignToTLQ.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REASSIGNTOWORKQ_PROPERTY_BINDINGS = new String[][] {
		{"#{reassignToWorkQ.authCredentials.requiresAuth}", "true"},
		{"#{reassignToWorkQ.autoRefresh}", "false"},
		{"#{reassignToWorkQ.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:reassignToWQ_WSD"},
		{"#{reassignToWorkQ.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reassignToWorkQ.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REASSIGNTOUSER_PROPERTY_BINDINGS = new String[][] {
		{"#{reassignToUser.authCredentials.requiresAuth}", "true"},
		{"#{reassignToUser.autoRefresh}", "false"},
		{"#{reassignToUser.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:reassignToUser_WSD"},
		{"#{reassignToUser.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reassignToUser.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] AUDITEMPLOYEEACTIVITY_PROPERTY_BINDINGS = new String[][] {
		{"#{auditEmployeeActivity.authCredentials.requiresAuth}", "true"},
		{"#{auditEmployeeActivity.autoRefresh}", "false"},
		{"#{auditEmployeeActivity.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.EmployeeActivity.WSD:auditEmployeeActivityWSD"},
		{"#{auditEmployeeActivity.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{auditEmployeeActivity.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] AUDITCOMPLETETASK_PROPERTY_BINDINGS = new String[][] {
		{"#{auditCompleteTask.authCredentials.requiresAuth}", "true"},
		{"#{auditCompleteTask.autoRefresh}", "false"},
		{"#{auditCompleteTask.parameters.auditCompleteTask.taskId}", "#{StudentTaskViewDefaultviewView.studentTask.taskID}"},
		{"#{auditCompleteTask.parameters.auditCompleteTask.employeeId}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{auditCompleteTask.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_DiscovererReporting.WSD:auditCompleteTask_WSD"},
		{"#{auditCompleteTask.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{auditCompleteTask.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] CHECKAPPLICATION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ISAPPLICATIONNEW_PROPERTY_BINDINGS = new String[][] {
		{"#{isApplicationNew.authCredentials.requiresAuth}", "true"},
		{"#{isApplicationNew.autoRefresh}", "false"},
		{"#{isApplicationNew.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:isApplicationNew_WSD"},
		{"#{isApplicationNew.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isApplicationNew.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isApplicationNew.parameters.isApplicationNew.studCrseYearId}", "#{StudentTaskViewDefaultviewView.studentTask.taskData.student_Data.studCrseYearId}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			log("INITIALIZE-----");
			//getIsApplicationNew().refresh();
			this.getTaskAttributes().release();
			this.getPendRequest().release();
			this.getRouteToRequest().release();
			this.getControl().release();
			this.getControl().setIsProcessorUser(this.getFacesContext().getExternalContext().isUserInRole("ProcessingAllRoles"));
			this.getTimer().release();
			this.refreshTimerInfo();



			return OUTCOME_OK;
		} catch (Exception e) {
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.studenttaskview.StudentTaskView getStudentTaskView()  {
		if (studentTaskView == null) {
			studentTaskView = (com.webmethods.caf.studenttaskview.StudentTaskView)resolveExpression("#{StudentTaskView}");
		}
		return studentTaskView;
	}

	public com.webmethods.caf.taskclient.StudentTask getStudentTask()  {
		if (studentTask == null) {
			studentTask = (com.webmethods.caf.taskclient.StudentTask)resolveExpression("#{StudentTask}");
		}

		resolveDataBinding(STUDENTTASK_PROPERTY_BINDINGS, studentTask, "studentTask", false, false);
		return studentTask;
	}

	public com.webmethods.caf.faces.data.task.TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
			taskDisplayProvider = (com.webmethods.caf.faces.data.task.TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}");
		}
		resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "taskDisplayProvider", false, false);
		return taskDisplayProvider;
	}

	public PrincipalModelList getPrincipalList() {
		return selectedPrincipalList;
	}

	public void setPrincipalList(PrincipalModelList value) {
		this.selectedPrincipalList = value;
	}

	public com.webmethods.caf.studenttaskview.Timer getTimer()  {
		if (timer == null) {
			timer = (com.webmethods.caf.studenttaskview.Timer)resolveExpression("#{Timer}");
		}

		resolveDataBinding(TIMER_PROPERTY_BINDINGS, timer, "timer", false, false);
		return timer;
	}

	public com.webmethods.caf.studenttaskview.Control getControl()  {
		if (control == null) {
			control = (com.webmethods.caf.studenttaskview.Control)resolveExpression("#{Control}");
		}

		resolveDataBinding(CONTROL_PROPERTY_BINDINGS, control, "control", false, false);
		return control;
	}

	public com.webmethods.caf.studenttaskview.TaskAttributes getTaskAttributes()  {
		if (taskAttributes == null) {
			taskAttributes = (com.webmethods.caf.studenttaskview.TaskAttributes)resolveExpression("#{TaskAttributes}");
		}

		resolveDataBinding(TASKATTRIBUTES_PROPERTY_BINDINGS, taskAttributes, "taskAttributes", false, false);
		return taskAttributes;
	}

	public com.webmethods.caf.studenttaskview.PendRequest getPendRequest()  {
		if (pendRequest == null) {
			pendRequest = (com.webmethods.caf.studenttaskview.PendRequest)resolveExpression("#{PendRequest}");
		}

		resolveDataBinding(PENDREQUEST_PROPERTY_BINDINGS, pendRequest, "pendRequest", false, false);
		return pendRequest;
	}

	public com.webmethods.caf.studenttaskview.RouteToRequest getRouteToRequest()  {
		if (routeToRequest == null) {
			routeToRequest = (com.webmethods.caf.studenttaskview.RouteToRequest)resolveExpression("#{RouteToRequest}");
		}

		resolveDataBinding(ROUTETOREQUEST_PROPERTY_BINDINGS, routeToRequest, "routeToRequest", false, false);
		return routeToRequest;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IsApplicationNew_WSC getIsApplicationNew()  {
		if (isApplicationNew == null) {
			isApplicationNew = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IsApplicationNew_WSC)resolveExpression("#{IsApplicationNew}");
		}

		resolveDataBinding(ISAPPLICATIONNEW_PROPERTY_BINDINGS, isApplicationNew, "isApplicationNew", false, false);
		return isApplicationNew;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.GetQACount_WSC getGetQACount()  {
		if (getQACount == null) {
			getQACount = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.GetQACount_WSC)resolveExpression("#{GetQACount}");
		}

		resolveDataBinding(GETQACOUNT_PROPERTY_BINDINGS, getQACount, "getQACount", false, false);
		return getQACount;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.SetQACount_WSC getSetQACount()  {
		if (setQACount == null) {
			setQACount = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.SetQACount_WSC)resolveExpression("#{SetQACount}");
		}

		resolveDataBinding(SETQACOUNT_PROPERTY_BINDINGS, setQACount, "setQACount", false, false);
		return setQACount;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IncrementFailedQA_WSC getIncrementFailedQA()  {
		if (incrementFailedQA == null) {
			incrementFailedQA = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IncrementFailedQA_WSC)resolveExpression("#{IncrementFailedQA}");
		}

		resolveDataBinding(INCREMENTFAILEDQA_PROPERTY_BINDINGS, incrementFailedQA, "incrementFailedQA", false, false);
		return incrementFailedQA;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.GetWorkQueues_WSC getGetWorkQueues()  {
		if (getWorkQueues == null) {
			getWorkQueues = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.GetWorkQueues_WSC)resolveExpression("#{GetWorkQueues}");
		}

		resolveDataBinding(GETWORKQUEUES_PROPERTY_BINDINGS, getWorkQueues, "getWorkQueues", false, false);
		return getWorkQueues;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.GetTaskPendStatuses_WSD getGetTaskPendStatuses()  {
		if (getTaskPendStatuses == null) {
			getTaskPendStatuses = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.GetTaskPendStatuses_WSD)resolveExpression("#{GetTaskPendStatuses}");
		}

		resolveDataBinding(GETTASKPENDSTATUSES_PROPERTY_BINDINGS, getTaskPendStatuses, "getTaskPendStatuses", false, false);
		return getTaskPendStatuses;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC getGetTaskTypeCategories()  {
		if (getTaskTypeCategories == null) {
			getTaskTypeCategories = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC)resolveExpression("#{GetTaskTypeCategories}");
		}

		resolveDataBinding(GETTASKTYPECATEGORIES_PROPERTY_BINDINGS, getTaskTypeCategories, "getTaskTypeCategories", false, false);
		return getTaskTypeCategories;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GetReassignmentReasons_WSC getGetReassignmentReasons()  {
		if (getReassignmentReasons == null) {
			getReassignmentReasons = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GetReassignmentReasons_WSC)resolveExpression("#{GetReassignmentReasons}");
		}

		resolveDataBinding(GETREASSIGNMENTREASONS_PROPERTY_BINDINGS, getReassignmentReasons, "getReassignmentReasons", false, false);
		return getReassignmentReasons;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.ReassignToTLQ_WSC getReassignToTLQ()  {
		if (reassignToTLQ == null) {
			reassignToTLQ = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.ReassignToTLQ_WSC)resolveExpression("#{ReassignToTLQ}");
		}

		resolveDataBinding(REASSIGNTOTLQ_PROPERTY_BINDINGS, reassignToTLQ, "reassignToTLQ", false, false);
		return reassignToTLQ;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.ReassignToWorkQ_WSC getReassignToWorkQ()  {
		if (reassignToWorkQ == null) {
			reassignToWorkQ = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.ReassignToWorkQ_WSC)resolveExpression("#{ReassignToWorkQ}");
		}

		resolveDataBinding(REASSIGNTOWORKQ_PROPERTY_BINDINGS, reassignToWorkQ, "reassignToWorkQ", false, false);
		return reassignToWorkQ;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.ReassignToUser_WSC getReassignToUser()  {
		if (reassignToUser == null) {
			reassignToUser = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.ReassignToUser_WSC)resolveExpression("#{ReassignToUser}");
		}

		resolveDataBinding(REASSIGNTOUSER_PROPERTY_BINDINGS, reassignToUser, "reassignToUser", false, false);
		return reassignToUser;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AudEmpA_WSC getAuditEmployeeActivity()  {
		if (auditEmployeeActivity == null) {
			auditEmployeeActivity = (com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AudEmpA_WSC)resolveExpression("#{AuditEmployeeActivity}");
		}

		resolveDataBinding(AUDITEMPLOYEEACTIVITY_PROPERTY_BINDINGS, auditEmployeeActivity, "auditEmployeeActivity", false, false);
		return auditEmployeeActivity;
	}

	public com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.AuditCompleteTask_WSC getAuditCompleteTask()  {
		if (auditCompleteTask == null) {
			auditCompleteTask = (com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.AuditCompleteTask_WSC)resolveExpression("#{AuditCompleteTask}");
		}

		resolveDataBinding(AUDITCOMPLETETASK_PROPERTY_BINDINGS, auditCompleteTask, "auditCompleteTask", false, false);
		return auditCompleteTask;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCategoriesByTaskTypeProviderTaskView()  {
		if (categoriesByTaskTypeProviderTaskView == null) {
			categoriesByTaskTypeProviderTaskView = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CategoriesByTaskTypeProviderTaskView}");
		}

		resolveDataBinding(CATEGORIESBYTASKTYPEPROVIDERTASKVIEW_PROPERTY_BINDINGS, categoriesByTaskTypeProviderTaskView, "categoriesByTaskTypeProviderTaskView", false, false);
		return categoriesByTaskTypeProviderTaskView;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getWorkQueuesProvider()  {
		if (workQueuesProvider == null) {
			workQueuesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{WorkQueuesProvider}");
		}

		resolveDataBinding(WORKQUEUESPROVIDER_PROPERTY_BINDINGS, workQueuesProvider, "workQueuesProvider", false, false);
		return workQueuesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTaskPendStatusProvider()  {
		if (taskPendStatusProvider == null) {
			taskPendStatusProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TaskPendStatusProvider}");
		}

		resolveDataBinding(TASKPENDSTATUSPROVIDER_PROPERTY_BINDINGS, taskPendStatusProvider, "taskPendStatusProvider", false, false);
		return taskPendStatusProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReassignTLQReasonsProvider()  {
		if (reassignTLQReasonsProvider == null) {
			reassignTLQReasonsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReassignTLQReasonsProvider}");
		}

		resolveDataBinding(REASSIGNTLQREASONSPROVIDER_PROPERTY_BINDINGS, reassignTLQReasonsProvider, "reassignTLQReasonsProvider", false, false);
		return reassignTLQReasonsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReassignWQReasonsProvider()  {
		if (reassignWQReasonsProvider == null) {
			reassignWQReasonsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReassignWQReasonsProvider}");
		}

		resolveDataBinding(REASSIGNWQREASONSPROVIDER_PROPERTY_BINDINGS, reassignWQReasonsProvider, "reassignWQReasonsProvider", false, false);
		return reassignWQReasonsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReassignUserReasonsProvider()  {
		if (reassignUserReasonsProvider == null) {
			reassignUserReasonsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReassignUserReasonsProvider}");
		}

		resolveDataBinding(REASSIGNUSERREASONSPROVIDER_PROPERTY_BINDINGS, reassignUserReasonsProvider, "reassignUserReasonsProvider", false, false);
		return reassignUserReasonsProvider;
	}

	/**
	 * Action method
	 * This method changes the tasks task type on request of user
	 * @return OUTCOME_OK
	 */
	public String requestChangeTaskType() {
		String taskType = this.getTaskType();
		this.updateWorkQueues(taskType);

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method handles change of work item type from DSACORRESPONDENCE to STUDENTCORRESPONDENCE and visa-versa
	 * and NMSBAPPLICATION and STUDENTAPPLICATION and visa-versa
	 * @return OUTCOME_OK
	 */
	public String changeTaskType() {
		this.refreshTask();
		this.updateReassignToWorkQueueParameters();	    
		this.getReassignToWorkQ().refresh();
		String reassignmentErrorBoolean = this.getReassignToWorkQ().getResult().getError_boolean();	    
		if(reassignmentErrorBoolean!=null&&!reassignmentErrorBoolean.equals("true")) {
			//Refresh the task
			this.getStudentTask().refresh();
			this.updateTaskData();
			this.removeQARelationshipDetails();
			this.auditTaskWorkFlow("REASSIGNED:CHANGED WORK ITEM TYPE");
			this.getStudentTask().applyChanges();
			this.getStudentTask().unacceptTask();
			this.cancelView();      		
		} else {
			String errorDialogScript = "Event.waitUntilLoaded(function(){showChangeTaskTypeErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);	
		}

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a user to request the task be reassigned to another queue or user
	 * @return OUTCOME_OK
	 */
	public String routeTo() {
		String routeTo = this.getRouteTo();
		if(routeTo.equalsIgnoreCase("TL")) {
			this.routeToTL();
		} else if(routeTo.equalsIgnoreCase("WQ")) {
			this.routeToWorkQ();
		} else if(routeTo.equalsIgnoreCase("OWQ")) {
			this.routeToOriginalWorkQ();
		} else if(routeTo.equalsIgnoreCase("U")) {
			this.routeToUser();
		} else if(routeTo.equalsIgnoreCase("WQS")) {
			this.updateRouteToWorkQueue();
		} else {
			log("Invalid Route To destination for task by user " + this.getFacesContext().getExternalContext().getUserPrincipal().getName());
		}

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a user to Pend a task
	 * @return
	 */
	public String pend() {
		this.releaseToOthersOrPend(true);
		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a QA user to Pass a QA task
	 * @return OUTCOME_OK
	 */
	public String pass() {
		this.refreshTask();
		this.updateQACount();
		this.getStudentTask().getTaskData().getTask_Data().setStatus("Complete");
		this.getStudentTask().getTaskData().getTask_Data().setReturnCaseWork("false");
		this.resetRouting();
		this.auditTaskWorkFlow("QA:PASSED");
		this.submitTask();
		this.completeTask();

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a QA user to Fail a QA task
	 * @return OUTCOME_OK
	 */
	public String fail() {
		String action = this.getFailAction();
		String auditTaskWorkFlowEntry = "";
		String returnCaseWork = "";
		this.refreshTask();
		this.getStudentTask().getTaskData().getTask_Data().setStatus("Complete");

		if(action.equalsIgnoreCase("RETURN")) {
			auditTaskWorkFlowEntry = "QA:FAILED AND RETURNED";
			returnCaseWork = "true";
		} else if(action.equalsIgnoreCase("PROGRESS")) {
			this.updateQAFailedRecorded();
			this.updateQACount();
			auditTaskWorkFlowEntry = "QA:FAILED AND PROGRESSED";
			returnCaseWork = "false";
		}
		this.getStudentTask().getTaskData().getTask_Data().setReturnCaseWork(returnCaseWork);
		this.resetRouting();
		this.auditTaskWorkFlow(auditTaskWorkFlowEntry);
		if(action.equalsIgnoreCase("RETURN")) {
			this.getStudentTask().applyChanges();
		} else if(action.equalsIgnoreCase("PROGRESS")) {
			this.submitTask();
		}
		this.completeTask();

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a user to return a task back to the work flow keeping their task acceptance
	 * @return OUTCOME_OK
	 */
	public String returnToInbox() {
		this.auditTaskWorkFlow("RETURNED");
		this.submitTask();
		this.cancelView();
		this.removeRowID();

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows users to return a task to the work flow without their task acceptance
	 * @return OUTCOME_OK
	 * @throws PortalException 
	 */
	public String releaseToOthers() throws PortalException {

		this.releaseToOthersOrPend(false);
		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method updates the work queues available to a task depending on their type
	 * @return OUTCOME_OK
	 */
	public String determineWorkQueues() {
		this.updateWorkQueues(this.getStudentTask().getTaskData().getTask_Data().getTaskType());

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a user to cancel a request of Pending or Routing To
	 * @return OUTCOME_OK
	 */
	public String cancelRequest() {
		String cancelRequest = this.getCancelRequest();
		if(cancelRequest.equalsIgnoreCase("PEND")) {
			this.getPendRequest().release();
		} else if(cancelRequest.equalsIgnoreCase("ROUTETO")) {
			this.getRouteToRequest().release();
		}

		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method allows a user to Complete a task
	 * @return OUTCOME_OK
	 * @throws Exception 
	 */
	public String complete() throws Exception {

		this.refreshTask();
		
		if("completed".equalsIgnoreCase(this.getStudentTask().getTaskInfo().getStatus())||"Complete".equalsIgnoreCase(this.getStudentTask().getTaskInfo().getStatus())){
			String url = this.getStudentTaskView().getFinishUrl(); 
			if (url != null && url.length() > 0) {
				this.getFacesContext().getExternalContext().redirect(url);
				//releaseToOthersOrPend(false);
			} else {
				getFacesContext().getExternalContext().redirect("/user.current.start.page");
				this.removeRowID();
			}
		}
		else{
					
			// StEPSDefect 352 
			// The validation in the Javascript should have already prevented this scenario from occurring but there appears to be an undetermined set of circumstances that leads to this logic being executed.
			// Therefore a further check is being added here to ensure that application with status of 'NEW' is not set to 'Complete'.			
			this.getIsApplicationNew().refresh();
			
			String taskTypeValue = "";
			if (this.getStudentTask().getTaskData().getTask_Data().getTaskType() != null) {
				taskTypeValue = this.getStudentTask().getTaskData().getTask_Data().getTaskType().toString();
			}			
			log("Task Type is: " + taskTypeValue);			
			
			if(this.getIsApplicationNew().getResult().isApplicationNew()==false || taskTypeValue.trim().equalsIgnoreCase("STUDENTENQUIRY") ) {
				log("Setting task to complete");
				this.getStudentTask().getTaskData().getTask_Data().setStatus("Complete");
				this.resetRouting();
				this.auditTaskWorkFlow("COMPLETED");
				this.submitTask();
				this.auditEmployeeActivity();
				this.completeTask();
			}
			else {
				String url = this.getStudentTaskView().getFinishUrl(); 
				if (url != null && url.length() > 0) {
					this.getFacesContext().getExternalContext().redirect(url);
					this.removeRowID();

				} else {
					getFacesContext().getExternalContext().redirect("/user.current.start.page");
				}
			}				
		}
		
		return OUTCOME_OK;
	}

	/**
	 * Action method
	 * This method forces the task engine to refresh the task data
	 * @return OUTCOME_OK
	 */
	public String refreshTask() {
		//this.getStudentTask().acceptTask();
		this.getStudentTask().refresh();

		return OUTCOME_OK;
	}

	/**
	 * Submit button action handler
	 */
	public String submitTask() {
		try {
			if( !getStudentTask().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}
			getStudentTask().applyChanges();

			return OUTCOME_OK;
		} catch (Exception e) {
			log(e);
			return OUTCOME_ERROR; 
		}
	}

	/**
	 * Cancel button action handler
	 */
	public String cancelView() {
		try {
			// just redirect to return (finish) url
			String url = getStudentTaskView().getFinishUrl();
			if (url != null && url.length() > 0) {
				getFacesContext().getExternalContext().redirect(url);
			} else {
				getFacesContext().getExternalContext().redirect("/user.current.start.page");
			}
			
			return OUTCOME_OK;
		} catch (Exception e) {
			log(e);
			return OUTCOME_ERROR; 
		}
	}

	/**
	 * Complete button action handler
	 */
	public String completeTask() {
		try {
			if( !this.getStudentTask().isUpdateable() ){

				String errMsg = (String)this.getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}
			this.getAuditCompleteTask().refresh();
			this.getStudentTask().completeTask(); 
			String url = this.getStudentTaskView().getFinishUrl(); 
			if (url != null && url.length() > 0) {
				this.getFacesContext().getExternalContext().redirect(url);

			} else {
				getFacesContext().getExternalContext().redirect("/user.current.start.page");
			}
			return OUTCOME_OK;
		} catch (Exception e) {
			log(e);
			return OUTCOME_ERROR; 
		}
	}

	/**
	 * Action Event Handler for the control with id='dialogPrincipalAssignTo'
	 */
	public String assignToPrincipals() {
		try {
			TaskContentProvider tp = getStudentTask();
			List<String> currentPrincipalList = new ArrayList<String>();
			String[] currentPrincipalIDs = tp.getTaskInfo().getAssignedToList();
			if (currentPrincipalIDs != null && currentPrincipalIDs.length > 0) {
				for (int ix = 0; ix < currentPrincipalIDs.length; ix++) {
					String principalID = currentPrincipalIDs[ix];
					currentPrincipalList.add( principalID );
				}
			}
			if (selectedPrincipalList != null && selectedPrincipalList.size() > 0) {
				for (int ix = 0; ix < selectedPrincipalList.size(); ix++) {
					PrincipalModel principalModel = (PrincipalModel) selectedPrincipalList.get(ix);
					String principalID = principalModel.getPrincipalID(); 
					if( !currentPrincipalList.contains( principalID)) {
						currentPrincipalList.add( principalID );
					}
				}
			}
			currentPrincipalIDs = currentPrincipalList.toArray( currentPrincipalIDs);
			tp.getTaskInfo().setAssignedToList(currentPrincipalIDs);
			tp.applyChangesNoAccept();
		} catch (Exception e) {
			log(e);
			return OUTCOME_ERROR;
		}		
		return OUTCOME_OK;
	}

	/**
	 * Validator method for Pend Due Date control
	 * @param context
	 * @param component
	 * @param value
	 */
	@SuppressWarnings("deprecation")
	public void pendDateDueInput_validator(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.Object value) {
		java.util.Date dateInput = (Date)value;
		java.util.Date today = new Date();
		//The date should be at least one day in the future
		if(dateInput.before(today)||(dateInput.getYear()==today.getYear()&&dateInput.getMonth()==today.getMonth()&&dateInput.getDate()==today.getDate())) {
			//Redisplay the pend modal dialog on page load
			String errorDialogScript = "Event.waitUntilLoaded(function(){showModalDialogPendDisplay();});";
			this.getControl().setErrorDialogScript(errorDialogScript);
			throw new ValidatorException(new FacesMessage("The pend date must be a date in the future."));	  
		}
	}

	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();

		try {
			if(this.isValidTask()) {
				this.refreshReassignmentReasons();
				HttpServletRequest request = (HttpServletRequest)this.getFacesContext().getExternalContext().getRequest();
				String taskAction = (String)request.getParameter("taskAction");
				if(taskAction!=null&&taskAction.length()>0) {
					this.auditTaskWorkFlow(taskAction);
				}
				this.refreshTask();
				this.getStudentTask().applyChanges();		
				this.updateTaskAttributes();
				this.getControl().getButtonGroupController().updateButtonGroups(this.getTaskAttributes(), this.getStudentTaskView().getEditMode());
				this.updateVariables();
				this.refreshMenuInfo();
				this.refreshTimerInfo();
				this.refreshTask();




			}
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method is responsible for resetting the shared messaging data and clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getControl().setErrorDialogScript("");
		//this.getControl().setRequestComplete(false);
	}

	/**
	 * This method checks if the user is in the Student Record Interface to process a task
	 * and display/hide the portlet appropriately
	 * @return validTask
	 */
	private boolean isValidTask() {
		boolean validTask = false;
		try {
			String taskID = this.getStudentTask().getTaskInfo().getTaskID();
			Boolean renderPortlet = this.getStudentTaskView().getRenderPortlet();
			if(taskID!=null&&taskID.length()>0&&renderPortlet!=null&&renderPortlet) {
				validTask = true;
			}
		} catch(Exception ex) {
			log(ex.toString());
		}
		return validTask;
	}

	/**
	 * Get passed control parameter from current request
	 * @return routeTo
	 */
	private String getRouteTo() {
		return PortalServlet.getCurrentRequest().getParameter("routeTo");
	}

	/**
	 * Get passed control parameter from current request
	 * @return taskType
	 */
	private String getTaskType() {
		return PortalServlet.getCurrentRequest().getParameter("taskType");
	}

	/**
	 * Get passed control parameter from current request
	 * @return failAction
	 */
	private String getFailAction() {
		return PortalServlet.getCurrentRequest().getParameter("failAction");
	}

	/**
	 * Get passed control parameter from current request
	 * @return cancelRequest
	 */
	private String getCancelRequest() {
		return PortalServlet.getCurrentRequest().getParameter("cancelRequest");
	}

	/**
	 * This method performs the tasks required to route a task to the appropriate team leader queue
	 */
	private void routeToTL() {
		//Call the reassign to TL queue service
		this.getReassignToTLQ().getParameters().getReassignToTLQ().setTaskID(this.getStudentTask().getTaskID());
		this.getReassignToTLQ().getParameters().getReassignToTLQ().setWorkQueue(this.getStudentTask().getTaskData().getTask_Data().getWorkQueue());
		this.getReassignToTLQ().refresh();
		if(this.getReassignToTLQ().getResult().getError_boolean()!=null&&!this.getReassignToTLQ().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo("Team Leader Queue");
			this.getStudentTask().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard(this.getRouteToRequest().getRouteToTLQReason());
			this.updateReleaseToOthers();
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTask().applyChanges();
			this.getStudentTask().unacceptTask();
			this.cancelView();
		} else {
			//Display the error dialog and cancel changes to task data
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignTLQueueErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}		
	}

	/**
	 * This method performs the tasks required to route a task to the appropriate work queue
	 */
	private void routeToWorkQ() {
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskID(this.getStudentTask().getTaskID());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType(this.getTaskAttributes().getTaskType());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(this.getRouteToRequest().getRouteTo());
		this.getReassignToWorkQ().refresh();

		if(this.getReassignToWorkQ().getResult().getError_boolean()!=null&&!this.getReassignToWorkQ().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo(this.getRouteToRequest().getRouteTo() + " Work Queue");
			this.getStudentTask().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard(this.getRouteToRequest().getRouteToWQReason());
			this.updateRouteToWorkQueue();
			if(this.getTaskAttributes().getStudentTaskHelper().isCaseworkWorkQueue(this.getRouteToRequest().getRouteTo())) {
				this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");			
				this.removeQARelationshipDetails();			
			} else {
				this.recordQARelationship();					
				this.updateReleaseToOthers();
				this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("true");
			}
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTask().applyChanges();
			this.getStudentTask().unacceptTask();
			this.cancelView();
		} else {
			//Display the error dialog and cancel changes to task data
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignWorkQueueErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}		
	}

	/**
	 * This method performs the tasks required to route a task  back to the appropriate work queue
	 */
	private void routeToOriginalWorkQ() {
		String workQueue = this.getStudentTask().getTaskData().getTask_Data().getWorkQueue();
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskID(this.getStudentTask().getTaskID());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType(this.getTaskAttributes().getTaskType());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(workQueue);
		this.getReassignToWorkQ().refresh();

		if(this.getReassignToWorkQ().getResult().getError_boolean()!=null&&!this.getReassignToWorkQ().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo(workQueue+" Work Queue (original work queue)");
			this.getStudentTask().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard("The work item was released back to the casework work queue by non-casework user.");
			this.reinstateQARelationship();			
			this.updateReleaseToOthers();
			this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTask().applyChanges();
			this.getStudentTask().unacceptTask();
			this.cancelView();
		} else {
			//Display the error dialog			
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignWorkQueueErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}		
	}

	/**
	 * This method performs the tasks required to route a task to another user
	 */
	private void routeToUser() {
		this.getReassignToUser().getParameters().getReassignToUser().setTaskID(this.getStudentTask().getTaskID());
		this.getReassignToUser().getParameters().getReassignToUser().setUserID(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom());
		this.getReassignToUser().refresh();

		if(this.getReassignToUser().getResult().getError_boolean()!=null&&!this.getReassignToUser().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom());
			this.getStudentTask().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard(this.getRouteToRequest().getRouteToUserReason());

			if(!this.getTaskAttributes().getIsAssignedToNonCaseworkRole()) {
				ArrayList<String> users = new ArrayList<String>();
				users.add(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
				users.add(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom());		
				if(this.getTaskAttributes().getStudentTaskHelper().isUsersInWorkQueueCaseworkRole(this.getStudentTask().getTaskData().getTask_Data().getWorkQueue(), users)) {
					this.updateReleaseToOthers();
					this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");							
				} else if(!this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom(), "STEPSCWRole")) {
					this.recordQARelationship();
					this.updateReleaseToOthers();
					this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("true");						
				} else {
					this.setWorkQueueFromCaseworkRoleMembership(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom());						
					this.removeQARelationshipDetails();						
					this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
				}
			} else if(this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom(), "STEPSCWRole")) {
				this.setWorkQueueFromCaseworkRoleMembership(this.getStudentTask().getTaskData().getTask_Data().getRouteFrom());					
				this.updateReleaseToOthers();
				this.reinstateQARelationship();
				this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
			} else {
				this.updateReleaseToOthers();
				this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("true");
			}
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTask().applyChanges();
			this.getStudentTask().unacceptTask();
			this.cancelView(); 
		} else {
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignUserErrorDialog();});"; 
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}
	}

	/**
	 * Clear route to, route from and routing reason related task data.  This is required so that
	 * if a task is completed the reassignment relationship does not persist in the pipeline of the BPM
	 */
	private void resetRouting() {
		this.getStudentTask().getTaskData().getTask_Data().setRouteFrom("");
		this.getStudentTask().getTaskData().getTask_Data().setRouteTo("");
		this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard("");
	}

	/**
	 * This method assigns the task to the role the current user is a member of
	 * @throws Exception
	 */
	private void assignToUsersRole() throws Exception {
		String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		ArrayList<String> roleNamesArrayList = this.getTaskAttributes().getStudentTaskHelper().getAllTaskRelevantRoleNames();
		for(String roleName : roleNamesArrayList) {
			if(this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(user, roleName)) {
				String [] roleArray = new String [] {roleName};
				this.getStudentTask().getTaskInfo().setAssignedToList(roleArray);
			}
		}
	}

	/**
	 * This method handles the Release To Others or Pend of a task which are very similar functions
	 * @param isPendRequest
	 * @return OUTCOME_OK
	 */
	private String releaseToOthersOrPend(boolean isPendRequest) {
		this.refreshTask();
		//If the task is assigned to a specific user rather than a role releasing the task by unaccepting it
		//will not make it available to others.  In this case we need to assign it back to the appropriate role
		//by examining role membership and updating the assignedToList
		try {
			if(this.getTaskAttributes().getStudentTaskHelper().isAssignedToCurrentUserOnly(this.getStudentTask().getTaskInfo().getAssignedToList())) {
				this.assignToUsersRole();
			} else {
				// Defect 358 - Task assigned to role therefore do not remove link on Search page
				this.removeRowID();
			}
		} catch(Exception ex) {
			log(ex.toString());				
		}

		//Amend QA relationship and change status
		this.updateReleaseToOthers();
		//If this is a Pend request the call the pendSetter method and audit the event
		if(isPendRequest) {
			this.updatePendDetails();
			this.auditTaskWorkFlow("PENDED");
		} else {
			//Audit the event
			this.auditTaskWorkFlow("RELEASED");			
		}
		//Remove any existing reassignment relationship
		this.resetRouting();
		
		this.getStudentTask().applyChanges();
		this.getStudentTask().unacceptTask();
		this.cancelView();

		return OUTCOME_OK;
	}

	/**
	 * A helper method to record the QA relationship when assigning to a non-caseworker role
	 */
	private void recordQARelationship() {
		String qaID = this.getStudentTask().getTaskData().getTask_Data().getQaID();
		String userID = this.getStudentTask().getTaskData().getTask_Data().getUserID();
		if(qaID!=null&&qaID.length()>0) {
			//Save the qaID if this is a QA task as this will be overwritten when the task is accepted after reassignment
			this.getStudentTask().getTaskData().getTask_Data().setPreviousQAID(qaID.toLowerCase());			
		}
		if(userID!=null&&userID.length()>0) {
			//Save the userID if this is a CASEWORK task as this will be overwritten when the task is accepted after reassignment
			this.getStudentTask().getTaskData().getTask_Data().setPreviousUserID(userID.toLowerCase());			
		}
	}	

	/**
	 * This method removes all previous details of a user and QA users details and sets the status of the task accordingly
	 */
	private void removeQARelationshipDetails() {
		String taskFamily = this.getTaskAttributes().getTaskFamily();
		if(taskFamily!=null&&taskFamily.equalsIgnoreCase("QA")) {
			//This is a QA task therefore we need to set Status to 'In QA' when it is released
			this.getStudentTask().getTaskData().getTask_Data().setStatus("In QA");
		} else if(taskFamily!=null&&taskFamily.equalsIgnoreCase("CASEWORK")) {
			//If it's a casework task set status accordingly
			if(this.getTaskAttributes().getIsInQA()) {
				this.getStudentTask().getTaskData().getTask_Data().setStatus("In QA");	    		
			} else {
				this.getStudentTask().getTaskData().getTask_Data().setStatus("Available");	    		
			}	    	
		}
		this.getStudentTask().getTaskData().getTask_Data().setQaID("system");	     	
		this.getStudentTask().getTaskData().getTask_Data().setUserID("system");
	}

	/**
	 * A helper method to reinstate the QA relationship when assigning to a non-caseworker role	
	 */
	private void reinstateQARelationship() {
		this.getStudentTask().getTaskData().getTask_Data().setUserID(this.getStudentTask().getTaskData().getTask_Data().getPreviousUserID());
		this.getStudentTask().getTaskData().getTask_Data().setPreviousUserID("");
		this.getStudentTask().getTaskData().getTask_Data().setQaID(this.getStudentTask().getTaskData().getTask_Data().getPreviousQAID());
		this.getStudentTask().getTaskData().getTask_Data().setPreviousQAID("");
	}

	/**
	 * Assigns a tasks work queue from the caseworkers role membership
	 * @param aAssignToUser
	 */
	private void setWorkQueueFromCaseworkRoleMembership(String aAssignToUser) {
		ArrayList<String[]> caseworkWorkQueueAndRoles = this.getTaskAttributes().getStudentTaskHelper().getCaseworkWorkQueueAndRoleMappings();
		for(String [] caseworkWorkQueueAndRoleArrayMapping : caseworkWorkQueueAndRoles) {
			if(this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(aAssignToUser, caseworkWorkQueueAndRoleArrayMapping[1].toString())) {
				this.getStudentTask().getTaskData().getTask_Data().setWorkQueue(caseworkWorkQueueAndRoleArrayMapping[0]);
			}
		}		
	}

	/**
	 * This method invokes the service that updates the users Employee Activity stats 
	 */
	private void auditEmployeeActivity() {
		String workType = "";
		String taskType = this.getTaskAttributes().getTaskType();
		if(taskType!=null&&taskType.equalsIgnoreCase("STUDENTAPPLICATIONNMSB")) {
			//This is an NMSB Application non-QA related task
			workType = "NMSB_APPS";
		} else if(taskType!=null&&taskType.equalsIgnoreCase("STUDENTAPPLICATION")) {
			//This is an Student Application non-QA related task
			workType = "APPLICATIONS";
		} else if(taskType!=null&&taskType.equalsIgnoreCase("STUDENTLOANAPPLICATION")) {
			//This is an Student Application non-QA related task
			workType = "LOANAPPLICATIONS";
		} else if(taskType!=null&&taskType.equalsIgnoreCase("STUDENTCORRESPONDENCE")) {
			//This is an Student Correspondence non-QA related task
			workType = "GENERAL_CORRES";
		}
		String username = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		if(username!=null&&username.length()>0&&workType!=null&&workType.length()>0)
		{
			this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().setUsername(username);
			this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().setWorkType(workType);
			this.getAuditEmployeeActivity().refresh();
		}
	}

	/**
	 * This method is used to record all audit events regarding task:
	 *(a)release,
	 *(b)pending,
	 *(c)completion,
	 *(d)reassignment and changing correspondence type,
	 *(e)QA actions,
	 *(f)return,
	 *(g)viewing and
	 *(h)acceptance
	 *
	 * @param workFlowActionType
	 */
	private void auditTaskWorkFlow(String workFlowActionType) {
		//We want to record when a task has been manipulated by a user so caseworkers cannot cherry pick.
		STEPS_UI_Tasks_Docs_TaskWorkFlowHistory taskWorkFlowHistoryItem = createTaskWorkFlowHistoryItem(workFlowActionType);

		//For reassignment and QA actions set the recipient or the caseworker id
		if(workFlowActionType!=null&&workFlowActionType.indexOf("REASSIGNED")>-1) {
			taskWorkFlowHistoryItem.setClient(this.getStudentTask().getTaskData().getTask_Data().getRouteTo());
		} else if(workFlowActionType!=null&&workFlowActionType.indexOf("QA")!=-1) {
			taskWorkFlowHistoryItem.setClient(this.getStudentTask().getTaskData().getTask_Data().getUserID());
		}

		//Get the existing array of documents from the task data
		STEPS_UI_Tasks_Docs_TaskWorkFlowHistory [] taskWorkFlowArray = this.getStudentTask().getTaskData().getTask_Data().getTaskWorkFlowHistory();

		//Copy the array into a new one which is one larger and add the current release event
		STEPS_UI_Tasks_Docs_TaskWorkFlowHistory [] increasedTaskWorkFlowArray;
		if(taskWorkFlowArray!=null) {
			increasedTaskWorkFlowArray = new STEPS_UI_Tasks_Docs_TaskWorkFlowHistory [taskWorkFlowArray.length+1];
			System.arraycopy(taskWorkFlowArray, 0, increasedTaskWorkFlowArray, 0, taskWorkFlowArray.length);
			increasedTaskWorkFlowArray[taskWorkFlowArray.length] = taskWorkFlowHistoryItem;
		} else {
			increasedTaskWorkFlowArray = new STEPS_UI_Tasks_Docs_TaskWorkFlowHistory [1];
			increasedTaskWorkFlowArray[0] = taskWorkFlowHistoryItem;
		}

		//Set the task data with the new array
		this.getStudentTask().getTaskData().getTask_Data().setTaskWorkFlowHistory(increasedTaskWorkFlowArray);			
	}

	/**
	 * This method reates a TaskWorkFlowHistory object for the appropriate action performed
	 * @param workFlowActionType
	 * @return taskWorkFlowHistoryItem
	 */
	private STEPS_UI_Tasks_Docs_TaskWorkFlowHistory createTaskWorkFlowHistoryItem(
			String workFlowActionType) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		//Set up a new STEPS_UI_Tasks_Docs_TaskWorkFlowHistory document, populate it and add it to the list
		STEPS_UI_Tasks_Docs_TaskWorkFlowHistory taskWorkFlowHistoryItem = new STEPS_UI_Tasks_Docs_TaskWorkFlowHistory();
		String userID = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		String taskID = this.getStudentTask().getTaskID();
		String taskType = this.getStudentTask().getTaskData().getTask_Data().getTaskTypeDisplayLabel();
		String date = sdf.format(new java.util.Date());
		taskWorkFlowHistoryItem.setAction(workFlowActionType);		
		taskWorkFlowHistoryItem.setDate(date);
		taskWorkFlowHistoryItem.setTask_id(taskID);
		taskWorkFlowHistoryItem.setTask_type(taskType);
		taskWorkFlowHistoryItem.setUser(userID);
		return taskWorkFlowHistoryItem;
	}

	/**
	 * This method updates various parts of the task data depending on the type of task 
	 */
	private void updateTaskData() {
		//Set routeFrom task data
		this.getStudentTask().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());

		//If this is a DSA related Correspondence task we need to assign to the work queue selected on dropdown and change
		//taskType to STUDENTCORRESPONDENCE
		if(this.getTaskAttributes().getIsDSATask()&&this.getTaskAttributes().getIsCorrespondenceTask()) {
			//Set routingReasonStandard task data
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard("The Correspondence work item type was changed to Student Correspondence.");
			//Set workQueue task data to that chosen in the dropdown
			this.updateTaskTypeWorkQueue();
			//Set routeTo task data
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo(this.getRouteToRequest().getChangeTaskTypeRouteTo()+" Work Queue");
			//Set the taskType and taskTypeDisplayLabel task data
			this.getStudentTask().getTaskData().getTask_Data().setTaskType("STUDENTCORRESPONDENCE");
			this.getStudentTask().getTaskData().getTask_Data().setTaskTypeDisplayLabel("Student Correspondence");
		} else if(!this.getTaskAttributes().getIsDSATask()&&this.getTaskAttributes().getIsCorrespondenceTask()){ //If this is non-DSA related Correspondence task we need to assign to the DSA work queue and change taskType to DSACORRESPONDENCE
			//Set routingReasonStandard task data
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard("The Correspondence work item type was changed to DSA Correspondence.");
			//Set routeTo task data
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo("DSA Work Queue");
			//Set workQueue task data so subsequent reassignments go to the same queue
			this.getStudentTask().getTaskData().getTask_Data().setWorkQueue("DSA");
			//Set taskType, taskTypeDisplayLabel, category and categoryDisplayLabel task data 
			this.getStudentTask().getTaskData().getTask_Data().setTaskType("DSACORRESPONDENCE");
			this.getStudentTask().getTaskData().getTask_Data().setTaskTypeDisplayLabel("DSA Correspondence");
		} else if(this.getTaskAttributes().getIsNMSBTask()&&this.getTaskAttributes().getIsApplicationTask()){ //This is an NMSBAPPLICATION to STUDENTAPPLICATION change
			//Set routingReasonStandard task data
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard("The Application work item type was changed to Student Application.");
			//Set workQueue task data to that chosen in the dropdown
			this.updateTaskTypeWorkQueue();
			//Set routeTo task data
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo(this.getRouteToRequest().getChangeTaskTypeRouteTo()+" Work Queue");
			//Set taskType, taskTypeDisplayLabel, category and categoryDisplayLabel task data 
			this.getStudentTask().getTaskData().getTask_Data().setTaskType("STUDENTAPPLICATION");
			this.getStudentTask().getTaskData().getTask_Data().setTaskTypeDisplayLabel("Student Application");
		} else if(!this.getTaskAttributes().getIsNMSBTask()&&this.getTaskAttributes().getIsApplicationTask()) { //This is an STUDENTAPPLICATION to NMSBAPPLICATION change
			//Set routingReasonStandard task data
			this.getStudentTask().getTaskData().getTask_Data().setRoutingReasonStandard("The Application work item type was changed to NMSB Application.");
			//Set routeTo task data
			this.getStudentTask().getTaskData().getTask_Data().setRouteTo("NMSB Work Queue");
			//Set workQueue task data so subsequent reassignments go to the same queue
			this.getStudentTask().getTaskData().getTask_Data().setWorkQueue("NMSB");
			//Set taskType, taskTypeDisplayLabel, category and categoryDisplayLabel task data 
			this.getStudentTask().getTaskData().getTask_Data().setTaskType("STUDENTAPPLICATIONNMSB");
			this.getStudentTask().getTaskData().getTask_Data().setTaskTypeDisplayLabel("Student Application NMSB");
		}		    
		this.getStudentTask().getTaskData().getTask_Data().setCategory("NOCATEGORY");
		this.getStudentTask().getTaskData().getTask_Data().setCategoryDisplayLabel("Uncategorised");    		    
		this.getStudentTask().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
	}

	/**
	 * This method updates the parameters of the ReassignToWorkQueue service depending on the type of task
	 */
	private void updateReassignToWorkQueueParameters() {
		if(this.getTaskAttributes().getIsDSATask()&&this.getTaskAttributes().getIsCorrespondenceTask()) { //This is a DSACORRESPONDENCE to STUDENTCORRESPONDENCE change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("STUDENTCORRESPONDENCE");
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(this.getRouteToRequest().getChangeTaskTypeRouteTo());     	    	
		} else if(!this.getTaskAttributes().getIsDSATask()&&this.getTaskAttributes().getIsCorrespondenceTask()) { //This is a STUDENTCORRESPONDENCE to DSACORRESPONDENCE change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("DSACORRESPONDENCE"); 
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole("DSA"); 
		} else if(this.getTaskAttributes().getIsNMSBTask()&&this.getTaskAttributes().getIsApplicationTask()) { //This is a NMSBAPPLICATION to STUDENTAPPLICATION change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("STUDENTAPPLICATION"); 
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(this.getRouteToRequest().getChangeTaskTypeRouteTo()); 
		} else if(!this.getTaskAttributes().getIsNMSBTask()&&this.getTaskAttributes().getIsApplicationTask()) { //This is a STUDENTAPPLICATION to NMSBAPPLICATION change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("STUDENTAPPLICATIONNMSB"); 
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole("NMSB"); 
		}
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskID(this.getStudentTask().getTaskID());
	}

	/**
	 * When changing the Correspondence Type to STUDENTCORRESPONDENCE or STUDENTCORRESPONDENCEQA
	 * we have to reassign the task to the chosen work queue.  We also need to update the task data to reflect
	 * this so that subsequent reassignments are also re to the same work queue
	 */
	private void updateTaskTypeWorkQueue() {
		String routeTo = this.getRouteToRequest().getChangeTaskTypeRouteTo();
		if(routeTo!=null&&!routeTo.equals("")) {
			if(this.getTaskAttributes().getStudentTaskHelper().isCaseworkWorkQueue(routeTo)) {
				this.getStudentTask().getTaskData().getTask_Data().setWorkQueue(routeTo);	    		
			}
		}
	}

	/**
	 * When reassigning a task to a another work queue if the user has chosen to reassign to caseworker
	 * work queue we need to update the task data to reflect this so that subsequent reassignments
	 * are also reassigned to the same work queue
	 */
	private void updateRouteToWorkQueue() {
		String routeTo = this.getRouteToRequest().getRouteTo();
		if(routeTo!=null&&!routeTo.equals("")) {
			if(this.getTaskAttributes().getStudentTaskHelper().isCaseworkWorkQueue(routeTo)) {
				this.getStudentTask().getTaskData().getTask_Data().setWorkQueue(routeTo);	    		
			}
		}
	}

	/**
	 * This method performs the actions required to release a task to other users
	 */
	private void updateReleaseToOthers() {
		String taskFamily = this.getTaskAttributes().getTaskFamily();
		if(taskFamily!=null&&taskFamily.equalsIgnoreCase("QA")) {
			//This is a QA task therefore we need to set Status to 'In QA' when it is released
			//and set the qaID task data to system
			this.getStudentTask().getTaskData().getTask_Data().setStatus("In QA");
			this.getStudentTask().getTaskData().getTask_Data().setQaID("system");	 
		} else {
			//This is CASEWORK task therefore we need to set the Status appropriately
			//when it is released and set the userID task data to system
			if(this.getTaskAttributes().getIsInQA()) {
				this.getStudentTask().getTaskData().getTask_Data().setStatus("In QA");	    		
			} else {
				this.getStudentTask().getTaskData().getTask_Data().setStatus("Available");	    		
			}
			this.getStudentTask().getTaskData().getTask_Data().setUserID("system");	    	
		}
	}

	/**
	 * This method updates the Task_Datas pend details
	 */
	private void updatePendDetails() {
		// Set the status, date due and sortable date due task data to the pend reason and date selected
		this.getStudentTask().getTaskData().getTask_Data().setStatus(this.getPendRequest().getPendStatus());
		StringTokenizer st = new StringTokenizer(this.getPendRequest().getDueDate(),"/");
		String sortableDateDue = "";
		while(st.hasMoreTokens()) {
			String tokenValue = st.nextToken();
			if(tokenValue.length()==1) {
				tokenValue ="0"+tokenValue;
			}
			sortableDateDue = tokenValue+sortableDateDue;
		}
		this.getStudentTask().getTaskData().getTask_Data().setDateDue(this.getPendRequest().getDueDate());    	
		this.getStudentTask().getTaskData().getTask_Data().setSortableDateDue(sortableDateDue);
	}

	/**
	 * This method increments a Students QA count
	 */
	private void updateQACount() {
		this.getGetQACount().getParameters().getGetQACount().setStudRefNo(this.getStudentTask().getTaskData().getStudent_Data().getStudRefNum());
		this.getGetQACount().refresh();
		if (this.getGetQACount().getResult().getError_boolean().equalsIgnoreCase("false")) {
			int qaCount = Integer.parseInt(this.getGetQACount().getResult().getQaCount());
			if(qaCount != 0) {
				qaCount--;
				this.getSetQACount().getParameters().getSetQACount().setQaCount(Integer.toString(qaCount));
				this.getSetQACount().getParameters().getSetQACount().setStudRefNo(this.getStudentTask().getTaskData().getStudent_Data().getStudRefNum());
				this.getSetQACount().refresh();
				if(this.getSetQACount().getResult().getError_boolean().equalsIgnoreCase("true")) {
					log(this.getSetQACount().getResult().getError_text());
				}
			}
		} else {
			log("Error updating QA Count for student " + this.getStudentTask().getTaskData().getStudent_Data().getStudRefNum() + " : " + this.getGetQACount().getResult().getError_text());
		}
	}

	/**
	 * This method invokes the service that increments a users failed QAs
	 */
	private void updateQAFailedRecorded() {
		String qaFailRecorded = this.getStudentTask().getTaskData().getTask_Data().getQaFailRecorded();
		if(qaFailRecorded==null||(qaFailRecorded!=null&&!qaFailRecorded.equalsIgnoreCase("true"))) {
			this.getIncrementFailedQA().getParameters().getIncFailedQA().setUserID(this.getStudentTask().getTaskData().getTask_Data().getUserID());
			this.getIncrementFailedQA().refresh();
		}
	}

	/**
	 * This method copies the value of the portlets preferences to the data items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.getStudentTaskView().setStud_ref_no(this.getStudentTask().getTaskData().getStudent_Data().getStudRefNum());
			this.getStudentTaskView().setStud_crse_year_id(this.getStudentTask().getTaskData().getStudent_Data().getStudCrseYearId());			
		} catch(Exception ex) {
			log(ex.toString());
		}
	}

	/**
	 * This method updates the task attributes bean with the latest information from the Default view bean
	 */
	private void updateTaskAttributes() {
		try {
			this.getTaskAttributes().update(this.getStudentTask().getTaskData().getTask_Data(), this.getStudentTask().getTaskInfo().getAssignedToList());
		} catch (Exception e) {
			log(e);
		}			
	}

	/**
	 * This method returns the valid choices for assigning work queues depending on task type. Note that the options for DSA and NMSB are currently unused in the portlet.
	 * This can be amended at a later date as the getWorkQueues service contains the relevant choices, they just aren't used.
	 * @param taskType
	 */
	private void updateWorkQueues(String taskType) {
		this.getGetWorkQueues().getParameters().getGetWorkQs().setTaskType(taskType);
		this.getGetWorkQueues().refresh();
		this.getGetWorkQueues().getParameters().getGetWorkQs().setTaskType("");
	}

	/**
	 * This method updates the beans that populate the drop down menues in the portlet
	 */
	private void refreshReassignmentReasons() {
		this.getRouteToRequest().getReassignWQReasons().clear();
		this.getRouteToRequest().getReassignTLQReasons().clear();
		this.getRouteToRequest().getReassignUserReasons().clear();
		this.getGetReassignmentReasons().refresh();
		com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GenericDD[] reassignmentReasons = this.getGetReassignmentReasons().getResult().getReassignReason();

		for(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GenericDD reassignReason : reassignmentReasons) {
			if(reassignReason.getValue().equalsIgnoreCase("WQ")) {
				this.getRouteToRequest().getReassignWQReasons().add(reassignReason.getLabel());
			} else if(reassignReason.getValue().equalsIgnoreCase("TLQ")) {
				this.getRouteToRequest().getReassignTLQReasons().add(reassignReason.getLabel());
			} else { // User
				this.getRouteToRequest().getReassignUserReasons().add(reassignReason.getLabel());
			}
		}
	}

	/**
	 * This method invokes the services used to populate the drop down menues in the portlet
	 */
	private void refreshMenuInfo() {
		this.refreshReassignmentReasons();
		this.getGetTaskPendStatuses().refresh();
		this.getGetTaskTypeCategories().refresh();
	}

	/**
	 * This method updates the information for the Timer functionality
	 */
	private void refreshTimerInfo() {
		this.updateLastRequestTime();
		this.updateInactivityTime();
	}

	/**
	 * This method updates the Inactivity Time
	 */
	private void updateInactivityTime() {
		int inactivityTime = 0;
		try {
			if(this.getStudentTaskView().getInactiveTime() != null && !(this.getStudentTaskView().getInactiveTime().equalsIgnoreCase("")) && !(Integer.parseInt(this.getStudentTaskView().getInactiveTime()) < 1)) {
				inactivityTime = Integer.parseInt(this.getStudentTaskView().getInactiveTime());
			} else {
				inactivityTime = 1000;
			}

		} catch (Exception e) {
			log(e);
		}
		this.getTimer().setInactivityTime(Integer.toString(inactivityTime));
	}

	/**
	 * This method updates the Last Request Time
	 */
	private void updateLastRequestTime() {
		Date now = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
		String time = formatter.format(now);
		this.getTimer().setLastRequestTime(time);
	}

	public java.lang.Boolean getRenderPage()  {

		return renderCompletTaskScriptPanel;
	}

	public String checkApplication() throws InterruptedException {

		// String studcrseYearid11=(String)resolveExpression("#{StudentTaskViewDefaultviewView.studentTask.taskData.student_Data.studCrseYearId}");
		//if(studcrseYearid11 != null && this.getIsApplicationNew().getParameters().getIsApplicationNew().getStudCrseYearId()!=null)   {

		//	 getIsApplicationNew().getParameters().getIsApplicationNew().setStudCrseYearId(studcrseYearid11);
		getIsApplicationNew().refresh();
		//	}
		// Thread.sleep(10000); 

/*		this.getControl().setRequestComplete(true);
		Set mapSession=this.getFacesContext().getExternalContext().getSessionMap().keySet();
		for (Iterator iterator = mapSession.iterator(); iterator.hasNext();) {
			Object object = (Object) iterator.next();			

		}

*/		this.getReqCompleteHidden().setValue(true);
		
		/* if(this.getIsApplicationNew().getResult().isApplicationNew()==false)
	    {
	    	this.complete();
	    }*/
		//  Thread.sleep(5000); 
		return OUTCOME_OK;
	}

	/**
	 * Getter method for the control with id='taskViewForm:disjointForm:reqCompleteHidden'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputHidden getReqCompleteHidden()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputHidden)findComponentInRoot("taskViewForm:disjointForm:reqCompleteHidden");
	}
	
	public String removeRowID(){
		IContext context;// Defect 358
		try {
			context = ContextFactory.acquireContext(false);
			context.setAttribute("rowID", "", IContext.SCOPE_SESSION);// Cancel rowId for Search page to refresh - this keeps the link for the task
		} catch (PortalException e) {
			log(e);
		}
		return OUTCOME_OK;

	}
}