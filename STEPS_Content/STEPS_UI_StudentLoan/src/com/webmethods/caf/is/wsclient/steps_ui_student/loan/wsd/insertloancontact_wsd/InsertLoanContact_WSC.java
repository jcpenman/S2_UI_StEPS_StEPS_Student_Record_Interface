package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.IinsertLoanContact_WSD_PortType.insertLoanContact.
 */
public class InsertLoanContact_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6051570509628746752L;

	/**
	 * Default constructor
	 */
	public InsertLoanContact_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.IinsertLoanContact_WSD_PortType.class, // port type proxy class
			"insertLoanContact", // method to invoke
			new String[] { "insertLoanContact", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContact.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertLoanContact_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertLoanContact_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContactResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4250326522535778304L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContact insertLoanContact  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContact() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContact getInsertLoanContact() {
			return insertLoanContact;
		}

		public void setInsertLoanContact(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContact insertLoanContact) {
			this.insertLoanContact = insertLoanContact;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContactResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.insertLoanContactResponse)result;
	}
	

		
}