package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IincrementFailedQA_WSD_PortType.incrementFailedQA.
 */
public class IncrementFailedQA_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7424011823393403904L;

	/**
	 * Default constructor
	 */
	public IncrementFailedQA_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IincrementFailedQA_WSD_PortType.class, // port type proxy class
			"incrementFailedQA", // method to invoke
			new String[] { "incFailedQA", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:incrementFailedQA_WSD.wsdl");
		setMapUrls(new String[] { "classpath:incrementFailedQA_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQAResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6931269437000882176L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA incFailedQA  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA getIncFailedQA() {
			return incFailedQA;
		}

		public void setIncFailedQA(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA incFailedQA) {
			this.incFailedQA = incFailedQA;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQAResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQAResponse)result;
	}
	

		
}