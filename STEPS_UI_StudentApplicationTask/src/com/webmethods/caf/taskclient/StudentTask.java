package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'Student Task' task.
 */
public class StudentTask extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 5946575651025227776L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "2F833062-F1E1-75CF-F8A4-D8E322E50B9F";

	/**
	 * Default constructor
	 */
	public StudentTask() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 2234479564610931712L;
		
		private com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Student_Data student_Data = null;

		public static String[][] FIELD_NAMES = new String[][] {{"student_Data", "Student_Data"},{"task_Data", "Task_Data"},
		};

		private com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Task_Data task_Data = null;

		public static final String[] INPUTS = new String[] {"student_Data", "task_Data", };

		public static final String[] OUTPUTS = new String[] {"student_Data", "task_Data", };

		public TaskData() {
		}

		public com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Student_Data getStudent_Data()  {
			if (student_Data == null) {
				student_Data = new com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Student_Data();
			}
			return student_Data;
		}

		public void setStudent_Data(com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Student_Data student_Data)  {
			this.student_Data = student_Data;
		}

		public com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Task_Data getTask_Data()  {
			if (task_Data == null) {
				task_Data = new com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Task_Data();
			}
			return task_Data;
		}

		public void setTask_Data(com.webmethods.caf.is.document.StEPS_Common_documents_StudentApplication_Task_Data task_Data)  {
			this.task_Data = task_Data;
		}
		
	}
	
	/**
	 * Return current task data object
	 * @return current task data
	 */
	public TaskData getTaskData() {
		return (TaskData)getValue(PROPERTY_KEY_TASKDATA);
	}

	/**
	 * Creates new task data object
	 * @return newly created task data object
	 */	
	protected ITaskData newTaskData() throws ContentProviderException {
		return new TaskData();
	}

}