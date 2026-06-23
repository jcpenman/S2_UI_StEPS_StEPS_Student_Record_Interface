package com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.IsetStudyAbroad_WSD_PortType.setStudyAbroad.
 */
public class SetStudyAbroad_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7340526419959088128L;

	/**
	 * Default constructor
	 */
	public SetStudyAbroad_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.IsetStudyAbroad_WSD_PortType.class, // port type proxy class
			"setStudyAbroad", // method to invoke
			new String[] { "setStudyAbroad", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroad.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setStudyAbroad_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setStudyAbroad_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroadResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5562280987531299840L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroad setStudyAbroad  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroad() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroad getSetStudyAbroad() {
			return setStudyAbroad;
		}

		public void setSetStudyAbroad(com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroad setStudyAbroad) {
			this.setStudyAbroad = setStudyAbroad;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroadResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studyabroad.wsd.setstudyabroad_wsd.setStudyAbroadResponse)result;
	}
	

		
}