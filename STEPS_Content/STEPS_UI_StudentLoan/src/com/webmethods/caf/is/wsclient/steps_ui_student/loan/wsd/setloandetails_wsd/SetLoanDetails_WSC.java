package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.IsetLoanDetails_WSD_PortType.setLoanDetails.
 */
public class SetLoanDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 142525044835956736L;

	/**
	 * Default constructor
	 */
	public SetLoanDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.IsetLoanDetails_WSD_PortType.class, // port type proxy class
			"setLoanDetails", // method to invoke
			new String[] { "setLoanDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setLoanDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setLoanDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5355332978440818688L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetails setLoanDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetails getSetLoanDetails() {
			return setLoanDetails;
		}

		public void setSetLoanDetails(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetails setLoanDetails) {
			this.setLoanDetails = setLoanDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.setLoanDetailsResponse)result;
	}
	

		
}