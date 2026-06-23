package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.IgetTaskTypes_PortType.getTaskTypes.
 */
public class GetTaskTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7328950964073841664L;

	/**
	 * Default constructor
	 */
	public GetTaskTypes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.IgetTaskTypes_PortType.class, // port type proxy class
			"getTaskTypes", // method to invoke
			new String[] { "getAppTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTaskTypes.wsdl");
		setMapUrls(new String[] { "classpath:getTaskTypes.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4746107182419666944L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes getAppTypes  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes getGetAppTypes() {
			return getAppTypes;
		}

		public void setGetAppTypes(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes getAppTypes) {
			this.getAppTypes = getAppTypes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypesResponse)result;
	}
	

		
}