package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.IgenerateStudentAdhocQAProcess_WSD_PortType.generateStudentAdhocQAProcess.
 */
public class GenAdhocQA_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5055716368441495552L;

	/**
	 * Default constructor
	 */
	public GenAdhocQA_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.IgenerateStudentAdhocQAProcess_WSD_PortType.class, // port type proxy class
			"generateStudentAdhocQAProcess", // method to invoke
			new String[] { "generateStudentAdhocQAProcess", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcess.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:generateStudentAdhocQAProcess_WSD.wsdl");
		setMapUrls(new String[] { "classpath:generateStudentAdhocQAProcess_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcessResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8636003519781180416L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcess generateStudentAdhocQAProcess  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcess() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcess getGenerateStudentAdhocQAProcess() {
			return generateStudentAdhocQAProcess;
		}

		public void setGenerateStudentAdhocQAProcess(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcess generateStudentAdhocQAProcess) {
			this.generateStudentAdhocQAProcess = generateStudentAdhocQAProcess;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcessResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.generatestudentadhocqaprocess_wsd.generateStudentAdhocQAProcessResponse)result;
	}
	

		
}