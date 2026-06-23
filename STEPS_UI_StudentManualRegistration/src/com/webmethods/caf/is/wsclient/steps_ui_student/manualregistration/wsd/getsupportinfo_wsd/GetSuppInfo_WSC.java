package com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.IgetSupportInfo_WSD_PortType.getSupportInfo.
 */
public class GetSuppInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6988675751084393472L;

	/**
	 * Default constructor
	 */
	public GetSuppInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.IgetSupportInfo_WSD_PortType.class, // port type proxy class
			"getSupportInfo", // method to invoke
			new String[] { "getManRegMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSupportInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSupportInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5408650868705122304L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfo getManRegMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfo getGetManRegMenuInfo() {
			return getManRegMenuInfo;
		}

		public void setGetManRegMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfo getManRegMenuInfo) {
			this.getManRegMenuInfo = getManRegMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.getManRegMenuInfoResponse)result;
	}
	

		
}