package com.webmethods.caf.studenttaskview.control;

import com.webmethods.caf.studenttaskview.TaskAttributes;

/**
 * This bean is responsible for determining which buttons should be enabled/disabled or rendered/hidden
 * @author Paddy
 *
 */
public class ButtonGroupController extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private static final String[][] RESETBUTTONGROUPS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.InfoButtonGroup infoButtonGroup = null;
	private static final String[][] INFOBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.GenericControlButtonGroup genericControlButtonGroup = null;
	private static final String[][] GENERICCONTROLBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.QaControlButtonGroup qaControlButtonGroup = null;
	private static final String[][] QACONTROLBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ReassignButtonGroup reassignButtonGroup = null;
	private static final String[][] REASSIGNBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studenttaskview.control.ChangeTaskTypeButtonGroup changeTaskTypeButtonGroup = null;
	private static final String[][] CHANGETASKTYPEBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getInfoButtonGroup().release();
    	this.getGenericControlButtonGroup().release();
    	this.getQaControlButtonGroup().release();
    	this.getReassignButtonGroup().release();
    	this.getChangeTaskTypeButtonGroup().release();
    }
	public String resetButtonGroups() {
	    this.release();
	    
		return OUTCOME_OK;
	}
	public com.webmethods.caf.studenttaskview.control.InfoButtonGroup getInfoButtonGroup()  {
		if (infoButtonGroup == null) {
			infoButtonGroup = new com.webmethods.caf.studenttaskview.control.InfoButtonGroup();
		}
	
	    resolveDataBinding(INFOBUTTONGROUP_PROPERTY_BINDINGS, infoButtonGroup, "infoButtonGroup", false, false);
		return infoButtonGroup;
	}
	public void setInfoButtonGroup(com.webmethods.caf.studenttaskview.control.InfoButtonGroup infoButtonGroup)  {
		this.infoButtonGroup = infoButtonGroup;
	}
	public com.webmethods.caf.studenttaskview.control.GenericControlButtonGroup getGenericControlButtonGroup()  {
		if (genericControlButtonGroup == null) {
			genericControlButtonGroup = new com.webmethods.caf.studenttaskview.control.GenericControlButtonGroup();
		}
	
	    resolveDataBinding(GENERICCONTROLBUTTONGROUP_PROPERTY_BINDINGS, genericControlButtonGroup, "genericControlButtonGroup", false, false);
		return genericControlButtonGroup;
	}
	public void setGenericControlButtonGroup(com.webmethods.caf.studenttaskview.control.GenericControlButtonGroup genericControlButtonGroup)  {
		this.genericControlButtonGroup = genericControlButtonGroup;
	}
	public com.webmethods.caf.studenttaskview.control.QaControlButtonGroup getQaControlButtonGroup()  {
		if (qaControlButtonGroup == null) {
			qaControlButtonGroup = new com.webmethods.caf.studenttaskview.control.QaControlButtonGroup();
		}
	
	    resolveDataBinding(QACONTROLBUTTONGROUP_PROPERTY_BINDINGS, qaControlButtonGroup, "qaControlButtonGroup", false, false);
		return qaControlButtonGroup;
	}
	public void setQaControlButtonGroup(com.webmethods.caf.studenttaskview.control.QaControlButtonGroup qaControlButtonGroup)  {
		this.qaControlButtonGroup = qaControlButtonGroup;
	}
	public com.webmethods.caf.studenttaskview.control.ReassignButtonGroup getReassignButtonGroup()  {
		if (reassignButtonGroup == null) {
			reassignButtonGroup = new com.webmethods.caf.studenttaskview.control.ReassignButtonGroup();
		}
	
	    resolveDataBinding(REASSIGNBUTTONGROUP_PROPERTY_BINDINGS, reassignButtonGroup, "reassignButtonGroup", false, false);
		return reassignButtonGroup;
	}
	public void setReassignButtonGroup(com.webmethods.caf.studenttaskview.control.ReassignButtonGroup reassignButtonGroup)  {
		this.reassignButtonGroup = reassignButtonGroup;
	}
	public com.webmethods.caf.studenttaskview.control.ChangeTaskTypeButtonGroup getChangeTaskTypeButtonGroup()  {
		if (changeTaskTypeButtonGroup == null) {
			changeTaskTypeButtonGroup = new com.webmethods.caf.studenttaskview.control.ChangeTaskTypeButtonGroup();
		}
	
	    resolveDataBinding(CHANGETASKTYPEBUTTONGROUP_PROPERTY_BINDINGS, changeTaskTypeButtonGroup, "changeTaskTypeButtonGroup", false, false);
		return changeTaskTypeButtonGroup;
	}
	public void setChangeTaskTypeButtonGroup(com.webmethods.caf.studenttaskview.control.ChangeTaskTypeButtonGroup changeTaskTypeButtonGroup)  {
		this.changeTaskTypeButtonGroup = changeTaskTypeButtonGroup;
	};
	
	/**
	 * This button updates the button groups depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	public void updateButtonGroups(TaskAttributes taskAttributes, Boolean editMode) {
		this.updateInfoButtonGroup(taskAttributes, editMode);
		this.updateGenericControlButtonGroup(taskAttributes, editMode);
		this.updateQaControlButtonGroup(taskAttributes, editMode);
		this.updateReassignButtonGroup(taskAttributes, editMode);
		this.updateChangeTaskTypeButtonGroup(taskAttributes, editMode);
	}
	/**
	 * This button updates the Info button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateInfoButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		boolean isQAUser = this.getFacesContext().getExternalContext().isUserInRole("STEPSQARole");
		this.getInfoButtonGroup().getDisplayMessages().setDisabled(false);
		this.getInfoButtonGroup().getDisplayMessages().setRendered(taskAttributes.getIsApplicationTask());
		this.getInfoButtonGroup().getWorkflowHistory().setDisabled(taskAttributes.getIsMyQaId());
		this.getInfoButtonGroup().getWorkflowHistory().setRendered(isQAUser);
	}
	/**
	 * This button updates the generic button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateGenericControlButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		this.getGenericControlButtonGroup().getUpdateWorkItemCategory().setDisabled(taskAttributes.getIsMyQaId() || taskAttributes.getIsAdHocTask());
		this.getGenericControlButtonGroup().getUpdateWorkItemCategory().setRendered(!taskAttributes.getIsAdHocTask());
		this.getGenericControlButtonGroup().getSaveForLater().setDisabled(taskAttributes.getIsMyQaId());
		this.getGenericControlButtonGroup().getSaveForLater().setRendered(true);
		this.getGenericControlButtonGroup().getRelocateToWorkQueue().setDisabled(!editMode);
		this.getGenericControlButtonGroup().getRelocateToWorkQueue().setRendered(!taskAttributes.getIsAdHocTask() && taskAttributes.getIsAssignedToNonCaseworkRole());
		this.getGenericControlButtonGroup().getReturnToWorkflow().setDisabled(taskAttributes.getIsAdHocReworkTask() || !taskAttributes.getIsReleasableAndPendable() || !editMode);
		this.getGenericControlButtonGroup().getReturnToWorkflow().setRendered(true);
		this.getGenericControlButtonGroup().getPend().setDisabled(taskAttributes.getIsAdHocReworkTask() || !taskAttributes.getIsReleasableAndPendable() || taskAttributes.getIsMyQaId() || !editMode);
		this.getGenericControlButtonGroup().getPend().setRendered(true);
		this.getGenericControlButtonGroup().getComplete().setDisabled(taskAttributes.getIsAssignedToNonCaseworkRole() || !editMode || this.getFacesContext().getExternalContext().isUserInRole("SupportAllRoles"));
		this.getGenericControlButtonGroup().getComplete().setRendered(!taskAttributes.getIsQATask());
	}
	/**
	 * This button updates the QA control button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateQaControlButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		boolean isQAUser = this.getFacesContext().getExternalContext().isUserInRole("STEPSQARole");
		boolean myQA = taskAttributes.getIsMyQaId();
		this.getQaControlButtonGroup().getPass().setDisabled(myQA);
		this.getQaControlButtonGroup().getPass().setRendered(taskAttributes.getIsQATask() && isQAUser);
		this.getQaControlButtonGroup().getFail_ReturnToUser().setDisabled(myQA);
		this.getQaControlButtonGroup().getFail_ReturnToUser().setRendered(taskAttributes.getIsQATask() && isQAUser);
		this.getQaControlButtonGroup().getFail_Progress().setDisabled(myQA);
		this.getQaControlButtonGroup().getFail_Progress().setRendered(taskAttributes.getIsQATask() && isQAUser);
	}
	/**
	 * This button updates the reassignment button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateReassignButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		this.getReassignButtonGroup().getReassignToUser().setDisabled(!taskAttributes.getIsReassignableToUser());
		this.getReassignButtonGroup().getReassignToUser().setRendered(taskAttributes.getIsReassignableToUser() && !taskAttributes.getIsAdHocReworkTask() && !taskAttributes.getIsQATask());
		this.getReassignButtonGroup().getReassignToWorkQueue().setDisabled(taskAttributes.getIsNMSBTask() || taskAttributes.getIsDSATask() || taskAttributes.getIsAdHocTask() || taskAttributes.getIsAssignedToNonCaseworkRole() || taskAttributes.getIsMyQaId());
		this.getReassignButtonGroup().getReassignToWorkQueue().setRendered(!taskAttributes.getIsQATask());
		this.getReassignButtonGroup().getReassignToTeamLeader().setDisabled(false);
		this.getReassignButtonGroup().getReassignToTeamLeader().setRendered(!taskAttributes.getIsQATask());
		
	}
	/**
	 * This button updates the change task type button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateChangeTaskTypeButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		boolean isCaseworker = this.getFacesContext().getExternalContext().isUserInRole("STEPSCWRole");
		boolean isNotQAOrRework = (!taskAttributes.getIsInQA() && !taskAttributes.getIsAdHocReworkTask());
		boolean isChangable = isCaseworker && isNotQAOrRework && !taskAttributes.getIsAssignedToNonCaseworkRole();
		this.getChangeTaskTypeButtonGroup().getChangeToStudApp().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToStudApp().setRendered(isChangable && (taskAttributes.getIsApplicationTask() && taskAttributes.getIsNMSBTask()));
		this.getChangeTaskTypeButtonGroup().getChangeToNMSBApp().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToNMSBApp().setRendered(isChangable &&(taskAttributes.getIsApplicationTask() && !taskAttributes.getIsNMSBTask()));
		this.getChangeTaskTypeButtonGroup().getChangeToDSACorres().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToDSACorres().setRendered(isChangable &&(taskAttributes.getIsCorrespondenceTask() && !taskAttributes.getIsDSATask()));
		this.getChangeTaskTypeButtonGroup().getChangeToStudentCorres().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToStudentCorres().setRendered(isChangable &&(taskAttributes.getIsCorrespondenceTask() && taskAttributes.getIsDSATask()));
	}
}