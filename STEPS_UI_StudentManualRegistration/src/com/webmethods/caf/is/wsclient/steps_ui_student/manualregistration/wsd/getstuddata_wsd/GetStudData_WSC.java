package com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.IgetStudData_WSD_PortType.getStudData.
 */
public class GetStudData_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4255127993757299712L;

	/**
	 * Default constructor
	 */
	public GetStudData_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.IgetStudData_WSD_PortType.class, // port type proxy class
			"getStudData", // method to invoke
			new String[] { "getStudData", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudData.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudData_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudData_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudDataResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7809058965706667008L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudData getStudData  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudData() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudData getGetStudData() {
			return getStudData;
		}

		public void setGetStudData(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudData getStudData) {
			this.getStudData = getStudData;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudDataResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.getStudDataResponse)result;
	}
	

		
}