package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.IreassignToWQ_WSD_PortType.reassignToWorkQ.
 */
public class ReassignToWorkQ_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8695446815339164672L;

	/**
	 * Default constructor
	 */
	public ReassignToWorkQ_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.IreassignToWQ_WSD_PortType.class, // port type proxy class
			"reassignToWorkQ", // method to invoke
			new String[] { "reassignToWorkQ", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:reassignToWQ_WSD.wsdl");
		setMapUrls(new String[] { "classpath:reassignToWQ_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5381889821524836352L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ reassignToWorkQ  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ getReassignToWorkQ() {
			return reassignToWorkQ;
		}

		public void setReassignToWorkQ(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ reassignToWorkQ) {
			this.reassignToWorkQ = reassignToWorkQ;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQResponse)result;
	}
	

		
}