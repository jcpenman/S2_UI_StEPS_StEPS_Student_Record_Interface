package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.IgetReassignReason_WSD_PortType.getReassignmentReasons.
 */
public class GetReassignmentReasons_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2882988606018545664L;

	/**
	 * Default constructor
	 */
	public GetReassignmentReasons_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.IgetReassignReason_WSD_PortType.class, // port type proxy class
			"getReassignmentReasons", // method to invoke
			new String[] { "getReassignReason", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getReassignReason_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getReassignReason_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReasonResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6159372695209096192L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason getReassignReason  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason getGetReassignReason() {
			return getReassignReason;
		}

		public void setGetReassignReason(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason getReassignReason) {
			this.getReassignReason = getReassignReason;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReasonResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReasonResponse)result;
	}
	

		
}