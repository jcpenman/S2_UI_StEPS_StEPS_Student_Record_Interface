package com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.IgetAwardStatusMessages_WSD_PortType.getAwardStatusMessages.
 */
public class GetAwardStatusMessages_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2810602737084441600L;

	/**
	 * Default constructor
	 */
	public GetAwardStatusMessages_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.IgetAwardStatusMessages_WSD_PortType.class, // port type proxy class
			"getAwardStatusMessages", // method to invoke
			new String[] { "getAwardStatusMessages", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessages.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAwardStatusMessages_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAwardStatusMessages_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessagesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8441321775653417984L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessages getAwardStatusMessages  = new  com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessages() ;

		public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessages getGetAwardStatusMessages() {
			return getAwardStatusMessages;
		}

		public void setGetAwardStatusMessages(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessages getAwardStatusMessages) {
			this.getAwardStatusMessages = getAwardStatusMessages;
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
	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessagesResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.getAwardStatusMessagesResponse)result;
	}
	

		
}