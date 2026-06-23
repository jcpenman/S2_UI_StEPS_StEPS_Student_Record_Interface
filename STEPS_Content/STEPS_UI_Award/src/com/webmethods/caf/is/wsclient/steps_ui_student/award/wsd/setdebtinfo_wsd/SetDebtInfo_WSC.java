package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.IsetDebtInfo_WSD_PortType.setDebtInfo.
 */
public class SetDebtInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8650960812048963584L;

	/**
	 * Default constructor
	 */
	public SetDebtInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.IsetDebtInfo_WSD_PortType.class, // port type proxy class
			"setDebtInfo", // method to invoke
			new String[] { "setDebtInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setDebtInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setDebtInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8406342235457254400L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfo setDebtInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfo getSetDebtInfo() {
			return setDebtInfo;
		}

		public void setSetDebtInfo(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfo setDebtInfo) {
			this.setDebtInfo = setDebtInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.setDebtInfoResponse)result;
	}
	

		
}