package com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.IgetAvailableCourseSessions_WSD_PortType.getAvailableCourseSessions.
 */
public class AvailCrseSess_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4456216558508646400L;

	/**
	 * Default constructor
	 */
	public AvailCrseSess_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.IgetAvailableCourseSessions_WSD_PortType.class, // port type proxy class
			"getAvailableCourseSessions", // method to invoke
			new String[] { "getAvailableCourseSessions", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessions.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAvailableCourseSessions_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAvailableCourseSessions_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessionsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2926283835804456960L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessions getAvailableCourseSessions  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessions() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessions getGetAvailableCourseSessions() {
			return getAvailableCourseSessions;
		}

		public void setGetAvailableCourseSessions(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessions getAvailableCourseSessions) {
			this.getAvailableCourseSessions = getAvailableCourseSessions;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessionsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablecoursesessions_wsd.getAvailableCourseSessionsResponse)result;
	}
	

		
}