package com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.IgetSession_WSD_PortType.getSession.
 */
public class GetSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1723202859927182336L;

	/**
	 * Default constructor
	 */
	public GetSession_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.IgetSession_WSD_PortType.class, // port type proxy class
			"getSession", // method to invoke
			new String[] { "getSession", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSession_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSession_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 9036045002981137408L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSession getSession  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSession() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSession getGetSession() {
			return getSession;
		}

		public void setGetSession(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSession getSession) {
			this.getSession = getSession;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSessionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.getSessionResponse)result;
	}
	

		
}