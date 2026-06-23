package com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.IgetDep_WSD_PortType.getDep.
 */
public class GetDep_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1338156885774168064L;

	/**
	 * Default constructor
	 */
	public GetDep_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.IgetDep_WSD_PortType.class, // port type proxy class
			"getDep", // method to invoke
			new String[] { "getDep", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDep.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDep_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDep_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDepResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 9174972511453105152L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDep getDep  = new  com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDep() ;

		public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDep getGetDep() {
			return getDep;
		}

		public void setGetDep(com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDep getDep) {
			this.getDep = getDep;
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
	public com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDepResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.suppgrants.wsd.getdep_wsd.getDepResponse)result;
	}
	

		
}