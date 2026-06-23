package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.IreassignToUser_WSD_PortType.reassignToUser.
 */
public class ReassignToUser_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7925602805917241344L;

	/**
	 * Default constructor
	 */
	public ReassignToUser_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.IreassignToUser_WSD_PortType.class, // port type proxy class
			"reassignToUser", // method to invoke
			new String[] { "reassignToUser", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:reassignToUser_WSD.wsdl");
		setMapUrls(new String[] { "classpath:reassignToUser_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUserResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 422409732542279680L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser reassignToUser  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser getReassignToUser() {
			return reassignToUser;
		}

		public void setReassignToUser(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser reassignToUser) {
			this.reassignToUser = reassignToUser;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUserResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUserResponse)result;
	}
	

		
}