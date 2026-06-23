package com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.IgetAwardStatus_WSD_PortType.getAwardStatus.
 */
public class GetAwardStatus_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5740106728516973568L;

	/**
	 * Default constructor
	 */
	public GetAwardStatus_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.IgetAwardStatus_WSD_PortType.class, // port type proxy class
			"getAwardStatus", // method to invoke
			new String[] { "getAwardStatus", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAwardStatus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAwardStatus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1058827416619664384L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatus getAwardStatus  = new  com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatus() ;

		public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatus getGetAwardStatus() {
			return getAwardStatus;
		}

		public void setGetAwardStatus(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatus getAwardStatus) {
			this.getAwardStatus = getAwardStatus;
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
	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatusResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.getAwardStatusResponse)result;
	}
	

		
}