package com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.IgetMessageMenuInfo_WSD_PortType.getMessageMenuInfo.
 */
public class GetMessageMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2338030170609149952L;

	/**
	 * Default constructor
	 */
	public GetMessageMenuInfo_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.IgetMessageMenuInfo_WSD_PortType.class, // port type proxy class
			"getMessageMenuInfo", // method to invoke
			new String[] { "getMessageMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMessageMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMessageMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4720965828829042688L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfo getMessageMenuInfo  = new  com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfo() ;

		public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfo getGetMessageMenuInfo() {
			return getMessageMenuInfo;
		}

		public void setGetMessageMenuInfo(com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfo getMessageMenuInfo) {
			this.getMessageMenuInfo = getMessageMenuInfo;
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
	public com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfoResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.studentmessages.wsd.getmessagemenuinfo_wsd.getMessageMenuInfoResponse)result;
	}
	

		
}