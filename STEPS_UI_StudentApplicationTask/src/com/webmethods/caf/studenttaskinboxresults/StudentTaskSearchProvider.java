package com.webmethods.caf.studenttaskinboxresults;


/**
 * Task Search bean for 'Student Task' task.
 */
public class StudentTaskSearchProvider extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 4668538495247663104L;
	private static final String TASK_TYPE_ID = "2F833062-F1E1-75CF-F8A4-D8E322E50B9F";
	private com.webmethods.caf.studenttaskinboxresults.StudentTaskSearchProvider taskSearchProvider = null;

	public StudentTaskSearchProvider() {
		super(TASK_TYPE_ID); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
		getSearchQuery().getTaskTypeID().setValue(TASK_TYPE_ID);
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.StudentTask.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.StudentTask.TaskData)getValue(PROPERTY_TASKDATA);
	}

	/**
	 * Typed custom search query
	 */
	public CustomInboxSearchQuery getSearchQuery() {  
		return (CustomInboxSearchQuery)m_searchQuery;
	}

	/**
	 * Custom inbox search query that can be extended
	 **/
	public class CustomInboxSearchQuery extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider.InboxSearchQuery {
		private static final long serialVersionUID = 1937844368159684608L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm studRefNum = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm forenames = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm surname = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm dob = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm slc_ref_no = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm postCode = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm nino = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskType = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskTypeDisplayLabel = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm status = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm instCode = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm instName = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm crseCode = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm crseName = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm category = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm workQueue = null;
		
		public CustomInboxSearchQuery() {
			super();
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getStudRefNum()  {
			if (studRefNum == null) {
				studRefNum = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return studRefNum;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getForenames()  {
			if (forenames == null) {
				forenames = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return forenames;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getSurname()  {
			if (surname == null) {
				surname = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return surname;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getDob()  {
			if (dob == null) {
				dob = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return dob;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getSlc_ref_no()  {
			if (slc_ref_no == null) {
				slc_ref_no = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return slc_ref_no;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getPostCode()  {
			if (postCode == null) {
				postCode = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return postCode;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getNino()  {
			if (nino == null) {
				nino = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return nino;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getTaskType()  {
			if (taskType == null) {
				taskType = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return taskType;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getTaskTypeDisplayLabel()  {
			if (taskTypeDisplayLabel == null) {
				taskTypeDisplayLabel = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return taskTypeDisplayLabel;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getStatus()  {
			if (status == null) {
				status = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return status;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getInstCode()  {
			if (instCode == null) {
				instCode = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return instCode;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getInstName()  {
			if (instName == null) {
				instName = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return instName;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getCrseCode()  {
			if (crseCode == null) {
				crseCode = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return crseCode;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getCrseName()  {
			if (crseName == null) {
				crseName = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return crseName;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getCategory()  {
			if (category == null) {
				category = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return category;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getWorkQueue()  {
			if (workQueue == null) {
				workQueue = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return workQueue;
		}

	}

	public com.webmethods.caf.studenttaskinboxresults.StudentTaskSearchProvider getTaskSearchProvider()  {
		if (taskSearchProvider == null) {
			taskSearchProvider = new com.webmethods.caf.studenttaskinboxresults.StudentTaskSearchProvider();
		}
		return taskSearchProvider;
	}				

}
