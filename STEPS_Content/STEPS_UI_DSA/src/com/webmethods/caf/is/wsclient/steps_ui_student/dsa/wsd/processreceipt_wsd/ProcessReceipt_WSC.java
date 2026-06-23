package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.IprocessReceipt_WSD_PortType.processReceipt.
 */
public class ProcessReceipt_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6839807470407390208L;

	/**
	 * Default constructor
	 */
	public ProcessReceipt_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.IprocessReceipt_WSD_PortType.class, // port type proxy class
			"processReceipt", // method to invoke
			new String[] { "processReceipt", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceipt.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:processReceipt_WSD.wsdl");
		setMapUrls(new String[] { "classpath:processReceipt_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceiptResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1946097009979199488L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceipt processReceipt  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceipt() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceipt getProcessReceipt() {
			return processReceipt;
		}

		public void setProcessReceipt(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceipt processReceipt) {
			this.processReceipt = processReceipt;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceiptResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceiptResponse)result;
	}
	

		
}