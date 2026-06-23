package com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.IsetSuspendSession_WSD_PortType.setSuspendSession.
 */
public class SetSuspendSess_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3792354159952556032L;

	/**
	 * Default constructor
	 */
	public SetSuspendSess_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.IsetSuspendSession_WSD_PortType.class, // port type proxy class
			"setSuspendSession", // method to invoke
			new String[] { "setSuspendSession", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setSuspendSession_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setSuspendSession_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8713385062745440256L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSession setSuspendSession  = new  com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSession() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSession getSetSuspendSession() {
			return setSuspendSession;
		}

		public void setSetSuspendSession(com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSession setSuspendSession) {
			this.setSuspendSession = setSuspendSession;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSessionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.setsuspendsession_wsd.setSuspendSessionResponse)result;
	}
	

		
}