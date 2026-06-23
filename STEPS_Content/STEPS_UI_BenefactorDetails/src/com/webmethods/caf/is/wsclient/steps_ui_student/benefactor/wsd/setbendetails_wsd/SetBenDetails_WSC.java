package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.IsetBenDetails_WSD_PortType.setBenDetails.
 */
public class SetBenDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6999002649333381120L;

	/**
	 * Default constructor
	 */
	public SetBenDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.IsetBenDetails_WSD_PortType.class, // port type proxy class
			"setBenDetails", // method to invoke
			new String[] { "setBenDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setBenDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setBenDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5111057414759310336L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetails setBenDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetails getSetBenDetails() {
			return setBenDetails;
		}

		public void setSetBenDetails(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetails setBenDetails) {
			this.setBenDetails = setBenDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbendetails_wsd.setBenDetailsResponse)result;
	}
	

		
}