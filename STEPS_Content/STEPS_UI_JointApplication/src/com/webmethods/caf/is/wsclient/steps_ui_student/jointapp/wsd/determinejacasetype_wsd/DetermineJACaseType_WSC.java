package com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.IdetermineJACaseType_WSD_PortType.determineJACaseType.
 */
public class DetermineJACaseType_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3664095241325040640L;

	/**
	 * Default constructor
	 */
	public DetermineJACaseType_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.IdetermineJACaseType_WSD_PortType.class, // port type proxy class
			"determineJACaseType", // method to invoke
			new String[] { "determineJACaseType", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:determineJACaseType_WSD.wsdl");
		setMapUrls(new String[] { "classpath:determineJACaseType_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2001377586235414528L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseType determineJACaseType  = new  com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseType() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseType getDetermineJACaseType() {
			return determineJACaseType;
		}

		public void setDetermineJACaseType(com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseType determineJACaseType) {
			this.determineJACaseType = determineJACaseType;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseTypeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.determineJACaseTypeResponse)result;
	}
	

		
}