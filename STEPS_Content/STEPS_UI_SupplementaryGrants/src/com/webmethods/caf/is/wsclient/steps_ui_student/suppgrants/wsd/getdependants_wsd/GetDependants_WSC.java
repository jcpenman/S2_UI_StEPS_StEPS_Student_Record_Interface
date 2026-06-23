package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.IgetDependants_WSD_PortType.getDependants.
 */
public class GetDependants_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 769826744185339904L;

	/**
	 * Default constructor
	 */
	public GetDependants_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.IgetDependants_WSD_PortType.class, // port type proxy class
			"getDependants", // method to invoke
			new String[] { "getDependants", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependants.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDependants_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDependants_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependantsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4890399044650802176L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependants getDependants  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependants() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependants getGetDependants() {
			return getDependants;
		}

		public void setGetDependants(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependants getDependants) {
			this.getDependants = getDependants;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependantsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getdependants_wsd.getDependantsResponse)result;
	}
	

		
}