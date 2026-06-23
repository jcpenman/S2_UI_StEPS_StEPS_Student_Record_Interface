package com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.IgetAwardInstalments_WSD_PortType.getAwardInstalments.
 */
public class AwardInstalment_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5625675213631850496L;

	/**
	 * Default constructor
	 */
	public AwardInstalment_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.IgetAwardInstalments_WSD_PortType.class, // port type proxy class
			"getAwardInstalments", // method to invoke
			new String[] { "getAwardInstalments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAwardInstalments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAwardInstalments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalmentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4547312219479303168L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalments getAwardInstalments  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalments() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalments getGetAwardInstalments() {
			return getAwardInstalments;
		}

		public void setGetAwardInstalments(com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalments getAwardInstalments) {
			this.getAwardInstalments = getAwardInstalments;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalmentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.getAwardInstalmentsResponse)result;
	}
	

		
}