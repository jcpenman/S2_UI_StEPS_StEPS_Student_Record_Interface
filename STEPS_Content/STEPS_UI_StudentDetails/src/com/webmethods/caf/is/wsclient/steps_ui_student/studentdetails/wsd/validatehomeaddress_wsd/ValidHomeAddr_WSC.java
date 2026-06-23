package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.IvalidateHomeAddress_WSD_PortType.validateHomeAddress.
 */
public class ValidHomeAddr_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5007341531547329536L;

	/**
	 * Default constructor
	 */
	public ValidHomeAddr_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.IvalidateHomeAddress_WSD_PortType.class, // port type proxy class
			"validateHomeAddress", // method to invoke
			new String[] { "validateHomeAddress", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddress.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateHomeAddress_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateHomeAddress_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddressResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3212294693351160832L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddress validateHomeAddress  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddress() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddress getValidateHomeAddress() {
			return validateHomeAddress;
		}

		public void setValidateHomeAddress(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddress validateHomeAddress) {
			this.validateHomeAddress = validateHomeAddress;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddressResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.validateHomeAddressResponse)result;
	}
	

		
}