package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.IvalidateSLC_WSD_PortType.validateSLC.
 */
public class ValidateSLC_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3457982895539654656L;

	/**
	 * Default constructor
	 */
	public ValidateSLC_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.IvalidateSLC_WSD_PortType.class, // port type proxy class
			"validateSLC", // method to invoke
			new String[] { "validateSLC", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLC.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateSLC_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateSLC_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLCResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7752876952628526080L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLC validateSLC  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLC() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLC getValidateSLC() {
			return validateSLC;
		}

		public void setValidateSLC(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLC validateSLC) {
			this.validateSLC = validateSLC;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLCResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.validateSLCResponse)result;
	}
	

		
}