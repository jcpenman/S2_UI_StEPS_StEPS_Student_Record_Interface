package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.IgetWorkQueues_WSD_PortType.getWorkQueues.
 */
public class GetWorkQueues_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2008663929485093888L;

	/**
	 * Default constructor
	 */
	public GetWorkQueues_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.IgetWorkQueues_WSD_PortType.class, // port type proxy class
			"getWorkQueues", // method to invoke
			new String[] { "getWorkQs", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getWorkQueues_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getWorkQueues_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7423847169190128640L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs getWorkQs  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs getGetWorkQs() {
			return getWorkQs;
		}

		public void setGetWorkQs(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs getWorkQs) {
			this.getWorkQs = getWorkQs;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQsResponse)result;
	}
	

		
}