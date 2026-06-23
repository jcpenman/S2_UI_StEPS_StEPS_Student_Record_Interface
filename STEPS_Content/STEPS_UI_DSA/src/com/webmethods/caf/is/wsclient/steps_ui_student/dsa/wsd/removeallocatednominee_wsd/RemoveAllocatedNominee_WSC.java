package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.IremoveAllocatedNominee_WSD_PortType.removeAllocatedNominee.
 */
public class RemoveAllocatedNominee_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9039686486597161984L;

	/**
	 * Default constructor
	 */
	public RemoveAllocatedNominee_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.IremoveAllocatedNominee_WSD_PortType.class, // port type proxy class
			"removeAllocatedNominee", // method to invoke
			new String[] { "removeAllocatedNominee", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNominee.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:removeAllocatedNominee_WSD.wsdl");
		setMapUrls(new String[] { "classpath:removeAllocatedNominee_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNomineeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4401240252008985600L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNominee removeAllocatedNominee  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNominee() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNominee getRemoveAllocatedNominee() {
			return removeAllocatedNominee;
		}

		public void setRemoveAllocatedNominee(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNominee removeAllocatedNominee) {
			this.removeAllocatedNominee = removeAllocatedNominee;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNomineeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.removeAllocatedNomineeResponse)result;
	}
	

		
}