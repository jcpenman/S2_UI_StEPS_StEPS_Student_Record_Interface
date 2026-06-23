package com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.IgetBenTwoDetails_WSD_PortType.getBenTwoDetails.
 */
public class GetBenTwoDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1825300615727341568L;

	/**
	 * Default constructor
	 */
	public GetBenTwoDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.IgetBenTwoDetails_WSD_PortType.class, // port type proxy class
			"getBenTwoDetails", // method to invoke
			new String[] { "getBenTwoDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBenTwoDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBenTwoDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4995829796136730624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetails getBenTwoDetails  = new  com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetails() ;

		public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetails getGetBenTwoDetails() {
			return getBenTwoDetails;
		}

		public void setGetBenTwoDetails(com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetails getBenTwoDetails) {
			this.getBenTwoDetails = getBenTwoDetails;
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
	public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.getBenTwoDetailsResponse)result;
	}
	

		
}