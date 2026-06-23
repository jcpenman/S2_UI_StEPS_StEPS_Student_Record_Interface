package com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.Iget_configData_WSD_PortType.get_configData.
 */
public class Get_configData_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1883473164857520128L;

	/**
	 * Default constructor
	 */
	public Get_configData_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.Iget_configData_WSD_PortType.class, // port type proxy class
			"get_configData", // method to invoke
			new String[] { "get_configData", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configData.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:get_configData_WSD.wsdl");
		setMapUrls(new String[] { "classpath:get_configData_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configDataResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4496886269803752448L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configData get_configData  = new  com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configData() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configData getGet_configData() {
			return get_configData;
		}

		public void setGet_configData(com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configData get_configData) {
			this.get_configData = get_configData;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configDataResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.get_configDataResponse)result;
	}
	

		
}