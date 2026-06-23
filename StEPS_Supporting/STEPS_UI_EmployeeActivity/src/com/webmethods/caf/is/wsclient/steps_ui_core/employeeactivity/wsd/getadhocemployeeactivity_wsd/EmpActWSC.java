package com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.IgetAdHocEmployeeActivity_WSD_PortType.getAdHocEmployeeActivity.
 */
public class EmpActWSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5840409603849103360L;

	/**
	 * Default constructor
	 */
	public EmpActWSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.IgetAdHocEmployeeActivity_WSD_PortType.class, // port type proxy class
			"getAdHocEmployeeActivity", // method to invoke
			new String[] { "getAdHocEmployeeActivity", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivity.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAdHocEmployeeActivity_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAdHocEmployeeActivity_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivityResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4321891515312451584L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivity getAdHocEmployeeActivity  = new  com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivity() ;

		public com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivity getGetAdHocEmployeeActivity() {
			return getAdHocEmployeeActivity;
		}

		public void setGetAdHocEmployeeActivity(com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivity getAdHocEmployeeActivity) {
			this.getAdHocEmployeeActivity = getAdHocEmployeeActivity;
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
	public com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivityResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_core.employeeactivity.wsd.getadhocemployeeactivity_wsd.getAdHocEmployeeActivityResponse)result;
	}
	

		
}