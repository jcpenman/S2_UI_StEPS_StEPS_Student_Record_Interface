package com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.IgetSuspendInfo_WSD_PortType.getSuspendInfo.
 */
public class GetSuspendInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7087235241410983936L;

	/**
	 * Default constructor
	 */
	public GetSuspendInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.IgetSuspendInfo_WSD_PortType.class, // port type proxy class
			"getSuspendInfo", // method to invoke
			new String[] { "getSuspendInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSuspendInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSuspendInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8866710161857571840L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfo getSuspendInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfo getGetSuspendInfo() {
			return getSuspendInfo;
		}

		public void setGetSuspendInfo(com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfo getSuspendInfo) {
			this.getSuspendInfo = getSuspendInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.getSuspendInfoResponse)result;
	}
	

		
}