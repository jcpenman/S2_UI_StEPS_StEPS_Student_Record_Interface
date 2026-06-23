package com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.IgetBenOneDetails_WSD_PortType.getBenOneDetails.
 */
public class GetBenOneDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2756035476978738176L;

	/**
	 * Default constructor
	 */
	public GetBenOneDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.IgetBenOneDetails_WSD_PortType.class, // port type proxy class
			"getBenOneDetails", // method to invoke
			new String[] { "getBenOneDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBenOneDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBenOneDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3508741720980562944L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetails getBenOneDetails  = new  com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetails() ;

		public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetails getGetBenOneDetails() {
			return getBenOneDetails;
		}

		public void setGetBenOneDetails(com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetails getBenOneDetails) {
			this.getBenOneDetails = getBenOneDetails;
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
	public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.getBenOneDetailsResponse)result;
	}
	

		
}