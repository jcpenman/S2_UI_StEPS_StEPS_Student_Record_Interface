package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.IsetLoanContact_WSD_PortType.setLoanContact.
 */
public class SetLoanContact_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6117848442811934720L;

	/**
	 * Default constructor
	 */
	public SetLoanContact_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.IsetLoanContact_WSD_PortType.class, // port type proxy class
			"setLoanContact", // method to invoke
			new String[] { "setLoanContact", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContact.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setLoanContact_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setLoanContact_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContactResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4503462676326919168L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContact setLoanContact  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContact() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContact getSetLoanContact() {
			return setLoanContact;
		}

		public void setSetLoanContact(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContact setLoanContact) {
			this.setLoanContact = setLoanContact;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContactResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.setLoanContactResponse)result;
	}
	

		
}