package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IisApplicationNew_WSD_PortType.isApplicationNew.
 */
public class IsApplicationNew_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6103766465274270720L;

	/**
	 * Default constructor
	 */
	public IsApplicationNew_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IisApplicationNew_WSD_PortType.class, // port type proxy class
			"isApplicationNew", // method to invoke
			new String[] { "isApplicationNew", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:isApplicationNew_WSD.wsdl");
		setMapUrls(new String[] { "classpath:isApplicationNew_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNewResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7692096292075717632L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew isApplicationNew  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew getIsApplicationNew() {
			return isApplicationNew;
		}

		public void setIsApplicationNew(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew isApplicationNew) {
			this.isApplicationNew = isApplicationNew;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNewResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNewResponse)result;
	}
	

		
}