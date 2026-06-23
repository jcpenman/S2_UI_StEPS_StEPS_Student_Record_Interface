package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.IsetAllowanceDetails_WSD_PortType.setAllowanceDetails.
 */
public class SetAllowanceDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1630000720990191616L;

	/**
	 * Default constructor
	 */
	public SetAllowanceDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.IsetAllowanceDetails_WSD_PortType.class, // port type proxy class
			"setAllowanceDetails", // method to invoke
			new String[] { "setAllowanceDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setAllowanceDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setAllowanceDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 825066078570986496L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetails setAllowanceDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetails getSetAllowanceDetails() {
			return setAllowanceDetails;
		}

		public void setSetAllowanceDetails(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetails setAllowanceDetails) {
			this.setAllowanceDetails = setAllowanceDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.setAllowanceDetailsResponse)result;
	}
	

		
}