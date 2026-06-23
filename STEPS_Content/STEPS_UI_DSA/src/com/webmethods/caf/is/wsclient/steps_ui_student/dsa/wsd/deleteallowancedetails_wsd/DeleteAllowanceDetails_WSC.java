package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.IdeleteAllowanceDetails_WSD_PortType.deleteAllowanceDetails.
 */
public class DeleteAllowanceDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 242230691563907072L;

	/**
	 * Default constructor
	 */
	public DeleteAllowanceDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.IdeleteAllowanceDetails_WSD_PortType.class, // port type proxy class
			"deleteAllowanceDetails", // method to invoke
			new String[] { "deleteAllowanceDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteAllowanceDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteAllowanceDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7618483550169239552L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetails deleteAllowanceDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetails getDeleteAllowanceDetails() {
			return deleteAllowanceDetails;
		}

		public void setDeleteAllowanceDetails(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetails deleteAllowanceDetails) {
			this.deleteAllowanceDetails = deleteAllowanceDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.deleteAllowanceDetailsResponse)result;
	}
	

		
}