package com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.IfindExistingJACase_WSD_PortType.findExistingJACase.
 */
public class FindExistingJACase_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 481878740973409280L;

	/**
	 * Default constructor
	 */
	public FindExistingJACase_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.IfindExistingJACase_WSD_PortType.class, // port type proxy class
			"findExistingJACase", // method to invoke
			new String[] { "findExistingJACase", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACase.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:findExistingJACase_WSD.wsdl");
		setMapUrls(new String[] { "classpath:findExistingJACase_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACaseResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 116938568163336192L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACase findExistingJACase  = new  com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACase() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACase getFindExistingJACase() {
			return findExistingJACase;
		}

		public void setFindExistingJACase(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACase findExistingJACase) {
			this.findExistingJACase = findExistingJACase;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACaseResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.findExistingJACaseResponse)result;
	}
	

		
}