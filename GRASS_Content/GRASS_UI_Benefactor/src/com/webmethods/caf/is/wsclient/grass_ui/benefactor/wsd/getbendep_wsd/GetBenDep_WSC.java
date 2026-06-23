package com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.IgetBenDep_WSD_PortType.getBenDep.
 */
public class GetBenDep_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2613554900746074112L;

	/**
	 * Default constructor
	 */
	public GetBenDep_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.IgetBenDep_WSD_PortType.class, // port type proxy class
			"getBenDep", // method to invoke
			new String[] { "getBenDep", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDep.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBenDep_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBenDep_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDepResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6016185708498741248L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDep getBenDep  = new  com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDep() ;

		public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDep getGetBenDep() {
			return getBenDep;
		}

		public void setGetBenDep(com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDep getBenDep) {
			this.getBenDep = getBenDep;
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
	public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDepResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.getBenDepResponse)result;
	}
	

		
}