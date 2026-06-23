package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.IreassignToTLQ_WSD_PortType.reassignToTLQ.
 */
public class ReassignToTLQ_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4444265569802679296L;

	/**
	 * Default constructor
	 */
	public ReassignToTLQ_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.IreassignToTLQ_WSD_PortType.class, // port type proxy class
			"reassignToTLQ", // method to invoke
			new String[] { "reassignToTLQ", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:reassignToTLQ_WSD.wsdl");
		setMapUrls(new String[] { "classpath:reassignToTLQ_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3239619802250247168L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ reassignToTLQ  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ getReassignToTLQ() {
			return reassignToTLQ;
		}

		public void setReassignToTLQ(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ reassignToTLQ) {
			this.reassignToTLQ = reassignToTLQ;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQResponse)result;
	}
	

		
}