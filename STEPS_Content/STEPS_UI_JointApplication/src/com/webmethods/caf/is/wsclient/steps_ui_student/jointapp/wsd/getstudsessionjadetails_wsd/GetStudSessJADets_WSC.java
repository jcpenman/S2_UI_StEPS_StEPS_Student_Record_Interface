package com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.IgetStudSessionJADetails_WSD_PortType.getStudSessionJADetails.
 */
public class GetStudSessJADets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4499062299078883328L;

	/**
	 * Default constructor
	 */
	public GetStudSessJADets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.IgetStudSessionJADetails_WSD_PortType.class, // port type proxy class
			"getStudSessionJADetails", // method to invoke
			new String[] { "getStudSessionJADetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudSessionJADetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudSessionJADetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5033209579292795904L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetails getStudSessionJADetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetails getGetStudSessionJADetails() {
			return getStudSessionJADetails;
		}

		public void setGetStudSessionJADetails(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetails getStudSessionJADetails) {
			this.getStudSessionJADetails = getStudSessionJADetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.getStudSessionJADetailsResponse)result;
	}
	

		
}