package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.IvalidateTermAddress_WSD_PortType.validateTermAddress.
 */
public class ValidTermAddr_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8845322097179180032L;

	/**
	 * Default constructor
	 */
	public ValidTermAddr_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.IvalidateTermAddress_WSD_PortType.class, // port type proxy class
			"validateTermAddress", // method to invoke
			new String[] { "validateTermAddress", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddress.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateTermAddress_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateTermAddress_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddressResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4606850557764545536L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddress validateTermAddress  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddress() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddress getValidateTermAddress() {
			return validateTermAddress;
		}

		public void setValidateTermAddress(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddress validateTermAddress) {
			this.validateTermAddress = validateTermAddress;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddressResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.validateTermAddressResponse)result;
	}
	

		
}