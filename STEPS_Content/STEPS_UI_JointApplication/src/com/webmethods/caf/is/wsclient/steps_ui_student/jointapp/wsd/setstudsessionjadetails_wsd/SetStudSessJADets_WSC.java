package com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.IsetStudSessionJADetails_WSD_PortType.setStudSessionJADetails.
 */
public class SetStudSessJADets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2070285426358073344L;

	/**
	 * Default constructor
	 */
	public SetStudSessJADets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.IsetStudSessionJADetails_WSD_PortType.class, // port type proxy class
			"setStudSessionJADetails", // method to invoke
			new String[] { "setStudSessionJADetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setStudSessionJADetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setStudSessionJADetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1317682179090502656L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetails setStudSessionJADetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetails getSetStudSessionJADetails() {
			return setStudSessionJADetails;
		}

		public void setSetStudSessionJADetails(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetails setStudSessionJADetails) {
			this.setStudSessionJADetails = setStudSessionJADetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.setStudSessionJADetailsResponse)result;
	}
	

		
}