package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.IgetQACount_WSD_PortType.getQACount.
 */
public class GetQACount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5053254888679820288L;

	/**
	 * Default constructor
	 */
	public GetQACount_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.IgetQACount_WSD_PortType.class, // port type proxy class
			"getQACount", // method to invoke
			new String[] { "getQACount", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getQACount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getQACount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1714122965829638144L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount getQACount  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount getGetQACount() {
			return getQACount;
		}

		public void setGetQACount(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount getQACount) {
			this.getQACount = getQACount;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACountResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACountResponse)result;
	}
	

		
}