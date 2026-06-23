package com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.IrequestLock_WSD_PortType.requestLock.
 */
public class RequestLock_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8189278089381574656L;

	/**
	 * Default constructor
	 */
	public RequestLock_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.IrequestLock_WSD_PortType.class, // port type proxy class
			"requestLock", // method to invoke
			new String[] { "requestLock", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:requestLock_WSD.wsdl");
		setMapUrls(new String[] { "classpath:requestLock_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLockResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8535300586234619904L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock requestLock  = new  com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock() ;

		public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock getRequestLock() {
			return requestLock;
		}

		public void setRequestLock(com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock requestLock) {
			this.requestLock = requestLock;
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
	public com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLockResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLockResponse)result;
	}
	

		
}