package com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.IgetInstalments_WSD_PortType.getInstalments.
 */
public class GetInstalments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6019420468769442816L;

	/**
	 * Default constructor
	 */
	public GetInstalments_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.IgetInstalments_WSD_PortType.class, // port type proxy class
			"getInstalments", // method to invoke
			new String[] { "getInstalments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getInstalments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getInstalments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalmentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3808524088927102976L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalments getInstalments  = new  com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalments() ;

		public com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalments getGetInstalments() {
			return getInstalments;
		}

		public void setGetInstalments(com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalments getInstalments) {
			this.getInstalments = getInstalments;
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
	public com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalmentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalmentsResponse)result;
	}
	

		
}