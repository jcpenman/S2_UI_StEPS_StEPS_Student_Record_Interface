package com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.IcocExists_WSD_PortType.cocExists.
 */
public class CocExists_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3550233108480393216L;

	/**
	 * Default constructor
	 */
	public CocExists_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.IcocExists_WSD_PortType.class, // port type proxy class
			"cocExists", // method to invoke
			new String[] { "cocExists", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExists.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:cocExists_WSD.wsdl");
		setMapUrls(new String[] { "classpath:cocExists_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExistsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8612877339582223360L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExists cocExists  = new  com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExists() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExists getCocExists() {
			return cocExists;
		}

		public void setCocExists(com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExists cocExists) {
			this.cocExists = cocExists;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExistsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.cocExistsResponse)result;
	}
	

		
}