package com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.IgetLpcg_WSD_PortType.getLpcg.
 */
public class GetLpcg_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8669249498522910720L;

	/**
	 * Default constructor
	 */
	public GetLpcg_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.IgetLpcg_WSD_PortType.class, // port type proxy class
			"getLpcg", // method to invoke
			new String[] { "getLpcg", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcg.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLpcg_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLpcg_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcgResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1356334264139490304L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcg getLpcg  = new  com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcg() ;

		public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcg getGetLpcg() {
			return getLpcg;
		}

		public void setGetLpcg(com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcg getLpcg) {
			this.getLpcg = getLpcg;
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
	public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcgResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpcg_wsd.getLpcgResponse)result;
	}
	

		
}