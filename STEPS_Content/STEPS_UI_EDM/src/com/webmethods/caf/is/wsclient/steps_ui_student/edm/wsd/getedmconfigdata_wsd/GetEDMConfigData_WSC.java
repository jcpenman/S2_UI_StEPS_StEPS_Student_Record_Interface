package com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.IgetEDMConfigData_WSD_PortType.getEDMConfigData.
 */
public class GetEDMConfigData_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3898309537274259456L;

	/**
	 * Default constructor
	 */
	public GetEDMConfigData_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.IgetEDMConfigData_WSD_PortType.class, // port type proxy class
			"getEDMConfigData", // method to invoke
			new String[] { "getEDMConfigData", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigData.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getEDMConfigData_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getEDMConfigData_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigDataResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7875279098193160192L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigData getEDMConfigData  = new  com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigData() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigData getGetEDMConfigData() {
			return getEDMConfigData;
		}

		public void setGetEDMConfigData(com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigData getEDMConfigData) {
			this.getEDMConfigData = getEDMConfigData;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigDataResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getedmconfigdata_wsd.getEDMConfigDataResponse)result;
	}
	

		
}