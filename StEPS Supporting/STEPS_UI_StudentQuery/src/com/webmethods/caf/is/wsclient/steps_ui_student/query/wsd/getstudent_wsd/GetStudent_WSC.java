package com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.IgetStudent_WSD_PortType.getStudent.
 */
public class GetStudent_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2542792232614070272L;

	/**
	 * Default constructor
	 */
	public GetStudent_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.IgetStudent_WSD_PortType.class, // port type proxy class
			"getStudent", // method to invoke
			new String[] { "getStudent", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudent.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudent_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudent_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudentResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2884782989512689664L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudent getStudent  = new  com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudent() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudent getGetStudent() {
			return getStudent;
		}

		public void setGetStudent(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudent getStudent) {
			this.getStudent = getStudent;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudentResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getstudent_wsd.getStudentResponse)result;
	}
	

		
}