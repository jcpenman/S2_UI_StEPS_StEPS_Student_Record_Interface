package com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.IvalidateStudyAbroad_WSD_PortType.validateStudyAbroad.
 */
public class ValidateStudyAbroad_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7156208639775779840L;

	/**
	 * Default constructor
	 */
	public ValidateStudyAbroad_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.IvalidateStudyAbroad_WSD_PortType.class, // port type proxy class
			"validateStudyAbroad", // method to invoke
			new String[] { "validateStudyAbroad", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroad.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateStudyAbroad_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateStudyAbroad_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroadResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1339363340435060736L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroad validateStudyAbroad  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroad() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroad getValidateStudyAbroad() {
			return validateStudyAbroad;
		}

		public void setValidateStudyAbroad(com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroad validateStudyAbroad) {
			this.validateStudyAbroad = validateStudyAbroad;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroadResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.validatestudyabroad_wsd.validateStudyAbroadResponse)result;
	}
	

		
}