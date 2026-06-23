package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.IvalidateFeeLoan_WSD_PortType.validateFeeLoan.
 */
public class ValidateFeeLoan_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5449323126069073920L;

	/**
	 * Default constructor
	 */
	public ValidateFeeLoan_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.IvalidateFeeLoan_WSD_PortType.class, // port type proxy class
			"validateFeeLoan", // method to invoke
			new String[] { "validateFeeLoan", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoan.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateFeeLoan_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateFeeLoan_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoanResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1680469249619359744L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoan validateFeeLoan  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoan() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoan getValidateFeeLoan() {
			return validateFeeLoan;
		}

		public void setValidateFeeLoan(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoan validateFeeLoan) {
			this.validateFeeLoan = validateFeeLoan;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoanResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.validateFeeLoanResponse)result;
	}
	

		
}