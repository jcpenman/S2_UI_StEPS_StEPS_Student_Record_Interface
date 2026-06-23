package com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.IgetDocumentRegister_WSD_PortType.getDocumentRegister.
 */
public class Get_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3604891726012476416L;

	/**
	 * Default constructor
	 */
	public Get_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.IgetDocumentRegister_WSD_PortType.class, // port type proxy class
			"getDocumentRegister", // method to invoke
			new String[] { "getDocumentRegister", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegister.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDocumentRegister_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDocumentRegister_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegisterResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1782909602200223744L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegister getDocumentRegister  = new  com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegister() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegister getGetDocumentRegister() {
			return getDocumentRegister;
		}

		public void setGetDocumentRegister(com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegister getDocumentRegister) {
			this.getDocumentRegister = getDocumentRegister;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegisterResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.getdocumentregister_wsd.getDocumentRegisterResponse)result;
	}
	

		
}