package com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.IgetLpg_WSD_PortType.getLpg.
 */
public class GetLpg_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4239036113616977920L;

	/**
	 * Default constructor
	 */
	public GetLpg_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.IgetLpg_WSD_PortType.class, // port type proxy class
			"getLpg", // method to invoke
			new String[] { "getLpg", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpg.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLpg_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLpg_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpgResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3813615979901550592L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpg getLpg  = new  com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpg() ;

		public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpg getGetLpg() {
			return getLpg;
		}

		public void setGetLpg(com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpg getLpg) {
			this.getLpg = getLpg;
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
	public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpgResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getlpg_wsd.getLpgResponse)result;
	}
	

		
}