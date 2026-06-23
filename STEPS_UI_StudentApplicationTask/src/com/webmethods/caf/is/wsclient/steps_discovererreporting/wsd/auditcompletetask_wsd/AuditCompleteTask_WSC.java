package com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.IauditCompleteTask_WSD_PortType.auditCompleteTask.
 */
public class AuditCompleteTask_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9145238223013280768L;

	/**
	 * Default constructor
	 */
	public AuditCompleteTask_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.IauditCompleteTask_WSD_PortType.class, // port type proxy class
			"auditCompleteTask", // method to invoke
			new String[] { "auditCompleteTask", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:auditCompleteTask_WSD.wsdl");
		setMapUrls(new String[] { "classpath:auditCompleteTask_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTaskResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1833773843348656128L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask auditCompleteTask  = new  com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask() ;

		public com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask getAuditCompleteTask() {
			return auditCompleteTask;
		}

		public void setAuditCompleteTask(com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask auditCompleteTask) {
			this.auditCompleteTask = auditCompleteTask;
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
	public com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTaskResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTaskResponse)result;
	}
	

		
}