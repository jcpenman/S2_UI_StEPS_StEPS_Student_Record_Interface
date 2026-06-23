package com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.IgetJAMenuInfo_WSD_PortType.getJAMenuInfo.
 */
public class GetJAMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6977202078063400960L;

	/**
	 * Default constructor
	 */
	public GetJAMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.IgetJAMenuInfo_WSD_PortType.class, // port type proxy class
			"getJAMenuInfo", // method to invoke
			new String[] { "getJAMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getJAMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getJAMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8960385391150397440L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfo getJAMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfo getGetJAMenuInfo() {
			return getJAMenuInfo;
		}

		public void setGetJAMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfo getJAMenuInfo) {
			this.getJAMenuInfo = getJAMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.getJAMenuInfoResponse)result;
	}
	

		
}