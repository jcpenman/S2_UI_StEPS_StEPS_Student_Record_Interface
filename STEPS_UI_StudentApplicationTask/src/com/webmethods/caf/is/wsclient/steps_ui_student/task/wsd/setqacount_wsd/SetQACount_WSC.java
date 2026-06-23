package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.IsetQACount_WSD_PortType.setQACount.
 */
public class SetQACount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7198206071071557632L;

	/**
	 * Default constructor
	 */
	public SetQACount_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.IsetQACount_WSD_PortType.class, // port type proxy class
			"setQACount", // method to invoke
			new String[] { "setQACount", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setQACount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setQACount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5183156240087753728L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount setQACount  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount getSetQACount() {
			return setQACount;
		}

		public void setSetQACount(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount setQACount) {
			this.setQACount = setQACount;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACountResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACountResponse)result;
	}
	

		
}