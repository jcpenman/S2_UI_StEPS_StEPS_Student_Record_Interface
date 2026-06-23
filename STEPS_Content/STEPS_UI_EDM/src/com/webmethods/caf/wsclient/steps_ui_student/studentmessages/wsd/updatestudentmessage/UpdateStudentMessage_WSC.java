package com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.IupdateStudentMessage_PortType.UpdateStudentMessage.
 */
public class UpdateStudentMessage_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4801162128355482624L;

	/**
	 * Default constructor
	 */
	public UpdateStudentMessage_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.IupdateStudentMessage_PortType.class, // port type proxy class
			"UpdateStudentMessage", // method to invoke
			new String[] { "updateStudentMessage", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateStudentMessage.wsdl");
		setMapUrls(new String[] { "classpath:updateStudentMessage.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessageResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6326097597180472320L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage updateStudentMessage  = new  com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage() ;

		public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage getUpdateStudentMessage() {
			return updateStudentMessage;
		}

		public void setUpdateStudentMessage(com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessage updateStudentMessage) {
			this.updateStudentMessage = updateStudentMessage;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessageResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.updatestudentmessage.UpdateStudentMessageResponse)result;
	}
	

		
}