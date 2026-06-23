package com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.IgetManualPaymentsInfo_WSD_PortType.getManualPaymentsInfo.
 */
public class GetInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1474060273517340672L;

	/**
	 * Default constructor
	 */
	public GetInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.IgetManualPaymentsInfo_WSD_PortType.class, // port type proxy class
			"getManualPaymentsInfo", // method to invoke
			new String[] { "getManualPaymentsInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getManualPaymentsInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getManualPaymentsInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7365659214836109312L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfo getManualPaymentsInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfo getGetManualPaymentsInfo() {
			return getManualPaymentsInfo;
		}

		public void setGetManualPaymentsInfo(com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfo getManualPaymentsInfo) {
			this.getManualPaymentsInfo = getManualPaymentsInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.getManualPaymentsInfoResponse)result;
	}
	

		
}