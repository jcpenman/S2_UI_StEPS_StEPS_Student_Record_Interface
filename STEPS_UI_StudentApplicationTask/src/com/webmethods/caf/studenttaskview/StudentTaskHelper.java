/**
 * 
 */
package com.webmethods.caf.studenttaskview;

import java.util.ArrayList;
import java.util.Iterator;

import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectoryRole;
import com.webmethods.sc.directory.IDirectorySession;

/**
 * This bean is used to help determine various attributes of a task or its users
 * @author Paddy
 *
 */
public class StudentTaskHelper extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String taskFamily;
	
	protected void setTaskFamily(String taskFamily) {
		this.taskFamily = taskFamily;
	}

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.setTaskFamily("");
    };
    
	/**
	 * This method establishes if a named user is in a specified role
	 * @param aUser
	 * @param aRole
	 * @return
	 */
	protected boolean isNamedUserInRole(String aUser, String aRole) {
		if (aUser==null||aRole==null) return false;
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(aUser, IDirectoryPrincipal.TYPE_USER);
		if(user!=null) {
			java.util.List<IDirectoryRole> roles = ids.getRoleMembership(user.getID());
			Iterator<IDirectoryRole> iter = roles.iterator();
			while(iter.hasNext()) {
				IDirectoryRole role = iter.next();
				//If a match is found change isUserInRole to true
				if(aRole!=null&&role.getName().equalsIgnoreCase(aRole)) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * This method will determine if a passed user id belongs to a super user(access to more than 1 role)
	 * @param aUser
	 * @return boolean
	 */
	protected boolean isSuperUser(String aUser) {
		String user = aUser;
		int roleCount = this.getCountOfAllTaskRelevantRolesMembership(user);
		if(user!=null&&user.length()>0&&roleCount>1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method checks if the current user is a super user
	 * @return boolean
	 */
	protected boolean isCurrentUserSuperUser() {
		String currentUser = this.getFacesContext().getExternalContext().getUserPrincipal().getName(); 
		if(currentUser!=null&&currentUser.length()>0) {
			return this.isSuperUser(currentUser);
		} else {
			return false;
		}
	}

	/**
	 * This method returns the workQueues and corresponding casework role names in an ArrayList of String arrays.
	 * It is used to determine work queue in the isCaseworkWorkQueue() method used in the routeToWorkQ() and
	 * changeTaskType() methods.  It is also used in the routeToUser() method to reassign the workQueue task data
	 * appropriately depending on caseworker role membership
	 * @return caseworkWorkQueuesAndRoleMappings
	 */
	protected ArrayList<String[]>  getCaseworkWorkQueueAndRoleMappings() {
		ArrayList<String[]>  caseworkWorkQueuesAndRoleMappings = new ArrayList<String[]> ();
		caseworkWorkQueuesAndRoleMappings.add(new String [] {"UG","STEPSUGWQ"});
		caseworkWorkQueuesAndRoleMappings.add(new String [] {"EU","STEPSEUWQ"});
		caseworkWorkQueuesAndRoleMappings.add(new String [] {"DSA","STEPSDSAWQ"});
		caseworkWorkQueuesAndRoleMappings.add(new String [] {"PG","STEPSPGWQ"});
		caseworkWorkQueuesAndRoleMappings.add(new String [] {"RUK","STEPSRUKWQ"});
		caseworkWorkQueuesAndRoleMappings.add(new String [] {"AHP","STEPSAHPWQ"});
		
		return caseworkWorkQueuesAndRoleMappings;
	}

	/**
	 * This method returns an ArrayList of QA or casework and non-casework role names depending on task family
	 * (i.e. CASEWORK or QA) and is used in the releaseToOthersOrPend() method
	 * @return roleNames
	 */
	protected ArrayList<String> getAllTaskRelevantRoleNames() {
		ArrayList<String> nonCaseworkRoleNames = this.getTaskRelevantNonCaseworkRoleNames();
		ArrayList<String> caseworkRoleNames = this.getTaskRelevantCaseworkRoleNames();
		ArrayList<String> roleNames = new ArrayList<String>();
		roleNames.addAll(nonCaseworkRoleNames);
		roleNames.addAll(caseworkRoleNames);
	
		return roleNames;
	}

	/**
	 * This method returns an ArrayList of QA or casework role names depending on task family (CASEWORK or QA)
	 * and is used indirectly in the reassignment releaseToOthersOrPend() method and directly in the routeToWorkQ() method
	 * @return roleNames
	 */
	protected ArrayList<String> getTaskRelevantCaseworkRoleNames() {
		ArrayList<String> roleNames = new ArrayList<String>();
		//Casework including QA role names with task permissions
		if(taskFamily.equalsIgnoreCase("QA")) { //Add QA roles
			roleNames.add("STEPSUGQAQ");
			roleNames.add("STEPSAHPQAQ");
			roleNames.add("STEPSRUKQAQ");
			roleNames.add("STEPSEUQAQ");
			roleNames.add("STEPSPGQAQ");
			roleNames.add("STEPSDSAQAQ");
			roleNames.add("STEPSFinQAQ");
			roleNames.add("STEPSFraudQAQ");
			roleNames.add("STEPSPolicyQAQ");
			roleNames.add("STEPSDebtQAQ");
			roleNames.add("STEPSGEUQAQ");
		} else { //Add casework roles
			roleNames.add("STEPSUGWQ");
			roleNames.add("STEPSAHPWQ");
			roleNames.add("STEPSRUKWQ");
			roleNames.add("STEPSEUWQ");
			roleNames.add("STEPSDSAWQ");			
			roleNames.add("STEPSPGWQ");
		}
	
		return roleNames;
	}

	/**
	 * This method returns an ArrayList of non-casework role names and is indirectly used in the releaseToOthersOrPend() method
	 * @return roleNames
	 */
	protected ArrayList<String> getTaskRelevantNonCaseworkRoleNames() {
		ArrayList<String> roleNames = new ArrayList<String>();
		//Non casework role names with task permissions
		roleNames.add("STEPSFinWQ");
		roleNames.add("STEPSFraudWQ");
		roleNames.add("STEPSPolicyWQ");
		roleNames.add("STEPSDebtWQ");
		roleNames.add("STEPSGEUWQ");
		
		return roleNames;
	}

	/**
	 * This method establishes if the the task is assigned to the current user alone
	 * @param assignedTo
	 * @return boolean
	 */
	protected boolean isAssignedToCurrentUserOnly(String[] assignedTo) {
		try {
			String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
			for(String assignedToEntry : assignedTo) {
				if(assignedToEntry!=null&&assignedToEntry.equalsIgnoreCase(user)) {
					return true;
				}
			}
		} catch(Exception ex) {
			log(ex.toString());
		}
		
		return false;
	}

	/**
	 * This method establishes if the users in a list are in a workQueue casework role
	 * @param workQueue
	 * @param users
	 * @return boolean
	 */
	protected boolean isUsersInWorkQueueCaseworkRole(String workQueue, ArrayList<String> users) {		
		boolean areUsersInWorkQueueCaseworkRole = true; 
		ArrayList<String[]> workQueueArrayList = this.getCaseworkWorkQueueAndRoleMappings();
		if(workQueue==null||users==null||users.size()==0||workQueueArrayList==null||workQueueArrayList.size()==0) return false;		
		int count = 0;
		for(String [] workQueueFromList : workQueueArrayList) {
			if(workQueueFromList[0]!=null&&workQueueFromList[0].equalsIgnoreCase(workQueue)) {
				String caseworkRoleName = workQueueFromList[1];
				for(String userFromUserList : users) {
					if(userFromUserList==null||!this.isNamedUserInRole(userFromUserList, caseworkRoleName))
					{
						areUsersInWorkQueueCaseworkRole = false;
					}
					count++;
				}
			}
		}
		if(count>0) {
			return areUsersInWorkQueueCaseworkRole;
		} else {
			return false;
		}
	}

	/**
	 * This is a utility method which identifies whether a work queue is one which is mapped to a webMethods role
	 * populated by caseworkers who can process and complete tasks.
	 * @param aWorkQueue
	 * @return boolean
	 */
	protected boolean isCaseworkWorkQueue(String aWorkQueue) {
		ArrayList<String[]> caseworkWorkQueues = this.getCaseworkWorkQueueAndRoleMappings();
		for(String [] workQueue : caseworkWorkQueues) {
			if(workQueue[0].equalsIgnoreCase(aWorkQueue)) {
				return true;
			}
		}
		
		return false;
		
	}

	/**
	 * This method returns a count of the roles assigned to a user
	 * @param aUser
	 * @param aRoleList
	 * @return count
	 */
	private int getCountOfRoleMembership(String aUser, ArrayList<String> aRoleList) {
		int count = 0;
		for(String roleName : aRoleList) {
			if(this.isNamedUserInRole(aUser, roleName))
			{
				count++;
			}
		}
		return count;
	}

	/**
	 * This method returns a count of the roles assigned to a user that have a bearing on tasks
	 * @param aUser
	 * @return
	 */
	private int getCountOfAllTaskRelevantRolesMembership(String aUser) {
		ArrayList<String> allTaskRelevantRoles = this.getAllTaskRelevantRoleNames();
		return this.getCountOfRoleMembership(aUser, allTaskRelevantRoles);
	}
}