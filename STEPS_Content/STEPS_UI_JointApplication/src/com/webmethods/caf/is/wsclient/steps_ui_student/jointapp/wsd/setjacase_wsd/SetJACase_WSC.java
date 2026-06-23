package com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.IsetJACase_WSD_PortType.setJACase.
 */
public class SetJACase_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3981780543260361728L;

	/**
	 * Default constructor
	 */
	public SetJACase_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.IsetJACase_WSD_PortType.class, // port type proxy class
			"setJACase", // method to invoke
			new String[] { "setJACase", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACase.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setJACase_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setJACase_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACaseResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1246751323968995328L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACase setJACase  = new  com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACase() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACase getSetJACase() {
			return setJACase;
		}

		public void setSetJACase(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACase setJACase) {
			this.setJACase = setJACase;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACaseResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.setJACaseResponse)result;
	}
	

		
}