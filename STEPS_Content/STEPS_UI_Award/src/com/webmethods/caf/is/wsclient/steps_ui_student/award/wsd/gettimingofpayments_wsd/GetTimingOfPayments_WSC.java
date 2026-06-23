package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.IgetTimingOfPayments_WSD_PortType.getTimingOfPayments.
 */
public class GetTimingOfPayments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6318320677325611008L;

	/**
	 * Default constructor
	 */
	public GetTimingOfPayments_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.IgetTimingOfPayments_WSD_PortType.class, // port type proxy class
			"getTimingOfPayments", // method to invoke
			new String[] { "getTimingOfPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTimingOfPayments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTimingOfPayments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3915210780064080896L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPayments getTimingOfPayments  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPayments() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPayments getGetTimingOfPayments() {
			return getTimingOfPayments;
		}

		public void setGetTimingOfPayments(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPayments getTimingOfPayments) {
			this.getTimingOfPayments = getTimingOfPayments;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.getTimingOfPaymentsResponse)result;
	}
	

		
}