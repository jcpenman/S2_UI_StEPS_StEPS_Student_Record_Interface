package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.ITriggerSLCJob_WSD_PortType.TriggerSLCJob.
 */
public class TriggerSLCJob_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8291837943143654400L;

	/**
	 * Default constructor
	 */
	public TriggerSLCJob_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.ITriggerSLCJob_WSD_PortType.class, // port type proxy class
			"TriggerSLCJob", // method to invoke
			new String[] { "triggerSLCJob", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:TriggerSLCJob_WSD.wsdl");
		setMapUrls(new String[] { "classpath:TriggerSLCJob_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJobResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6592618415309904896L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob triggerSLCJob  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob getTriggerSLCJob() {
			return triggerSLCJob;
		}

		public void setTriggerSLCJob(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob triggerSLCJob) {
			this.triggerSLCJob = triggerSLCJob;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJobResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJobResponse)result;
	}
	

		
}