package com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.IvalidateDocumentEntry_WSD_PortType.validateDocumentEntry.
 */
public class Val_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2703357955250713600L;

	/**
	 * Default constructor
	 */
	public Val_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.IvalidateDocumentEntry_WSD_PortType.class, // port type proxy class
			"validateDocumentEntry", // method to invoke
			new String[] { "validateDocumentEntry", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntry.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateDocumentEntry_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateDocumentEntry_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 573187041687844864L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntry validateDocumentEntry  = new  com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntry() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntry getValidateDocumentEntry() {
			return validateDocumentEntry;
		}

		public void setValidateDocumentEntry(com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntry validateDocumentEntry) {
			this.validateDocumentEntry = validateDocumentEntry;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.documentregister.wsd.validatedocumententry_wsd.validateDocumentEntryResponse)result;
	}
	

		
}