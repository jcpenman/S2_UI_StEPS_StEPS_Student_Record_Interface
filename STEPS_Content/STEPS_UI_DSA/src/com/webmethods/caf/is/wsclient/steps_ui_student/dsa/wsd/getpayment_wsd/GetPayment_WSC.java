package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.IgetPayment_WSD_PortType.getPayment.
 */
public class GetPayment_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6688116260245033984L;

	/**
	 * Default constructor
	 */
	public GetPayment_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.IgetPayment_WSD_PortType.class, // port type proxy class
			"getPayment", // method to invoke
			new String[] { "getPayment", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPayment.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPayment_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getPayment_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPaymentResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6733226796602927104L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPayment getPayment  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPayment() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPayment getGetPayment() {
			return getPayment;
		}

		public void setGetPayment(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPayment getPayment) {
			this.getPayment = getPayment;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPaymentResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.getPaymentResponse)result;
	}
	

		
}