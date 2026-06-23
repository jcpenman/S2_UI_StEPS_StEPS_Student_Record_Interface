package com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.IinsertDocumentRegister_WSD_PortType.insertDocumentRegister.
 */
public class Ins_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4061472032998118400L;

	/**
	 * Default constructor
	 */
	public Ins_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.IinsertDocumentRegister_WSD_PortType.class, // port type proxy class
			"insertDocumentRegister", // method to invoke
			new String[] { "insertDocumentRegister", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegister.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertDocumentRegister_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertDocumentRegister_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegisterResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7852408306931050496L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegister insertDocumentRegister  = new  com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegister() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegister getInsertDocumentRegister() {
			return insertDocumentRegister;
		}

		public void setInsertDocumentRegister(com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegister insertDocumentRegister) {
			this.insertDocumentRegister = insertDocumentRegister;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegisterResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.insertdocumentregister_wsd.insertDocumentRegisterResponse)result;
	}
	

		
}