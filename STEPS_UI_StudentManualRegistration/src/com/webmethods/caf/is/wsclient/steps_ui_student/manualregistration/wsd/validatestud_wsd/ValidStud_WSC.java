package com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.IvalidateStud_WSD_PortType.validateStud.
 */
public class ValidStud_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7330185647187447808L;

	/**
	 * Default constructor
	 */
	public ValidStud_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.IvalidateStud_WSD_PortType.class, // port type proxy class
			"validateStud", // method to invoke
			new String[] { "validateStud", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStud.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateStud_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateStud_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStudResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8359037931580798976L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStud validateStud  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStud() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStud getValidateStud() {
			return validateStud;
		}

		public void setValidateStud(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStud validateStud) {
			this.validateStud = validateStud;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStudResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.validateStudResponse)result;
	}
	

		
}