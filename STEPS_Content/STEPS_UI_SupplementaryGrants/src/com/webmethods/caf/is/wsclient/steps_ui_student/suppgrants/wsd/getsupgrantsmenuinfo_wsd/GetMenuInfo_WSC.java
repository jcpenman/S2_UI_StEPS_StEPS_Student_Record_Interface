package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.IgetSupGrantsMenuInfo_WSD_PortType.getSupGrantsMenuInfo.
 */
public class GetMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 640568789385379840L;

	/**
	 * Default constructor
	 */
	public GetMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.IgetSupGrantsMenuInfo_WSD_PortType.class, // port type proxy class
			"getSupGrantsMenuInfo", // method to invoke
			new String[] { "getSupGrantsMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSupGrantsMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSupGrantsMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2400805886052448256L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfo getSupGrantsMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfo getGetSupGrantsMenuInfo() {
			return getSupGrantsMenuInfo;
		}

		public void setGetSupGrantsMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfo getSupGrantsMenuInfo) {
			this.getSupGrantsMenuInfo = getSupGrantsMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getsupgrantsmenuinfo_wsd.getSupGrantsMenuInfoResponse)result;
	}
	

		
}