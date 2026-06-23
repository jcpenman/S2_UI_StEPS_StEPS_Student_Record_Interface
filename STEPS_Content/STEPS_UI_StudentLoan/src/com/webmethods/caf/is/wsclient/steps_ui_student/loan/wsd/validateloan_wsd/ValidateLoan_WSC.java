package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.IvalidateLoan_WSD_PortType.validateLoan.
 */
public class ValidateLoan_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2617602372952264704L;

	/**
	 * Default constructor
	 */
	public ValidateLoan_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.IvalidateLoan_WSD_PortType.class, // port type proxy class
			"validateLoan", // method to invoke
			new String[] { "validateLoan", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoan.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateLoan_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateLoan_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoanResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8309741418119505920L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoan validateLoan  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoan() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoan getValidateLoan() {
			return validateLoan;
		}

		public void setValidateLoan(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoan validateLoan) {
			this.validateLoan = validateLoan;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoanResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.validateLoanResponse)result;
	}
	

		
}