package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.IgetPaymentTypeCount_WSD_PortType.getPaymentTypeCount.
 */
public class GetPaymentTypeCount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7485453149684272128L;

	/**
	 * Default constructor
	 */
	public GetPaymentTypeCount_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.IgetPaymentTypeCount_WSD_PortType.class, // port type proxy class
			"getPaymentTypeCount", // method to invoke
			new String[] { "getPaymentTypeCount", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPaymentTypeCount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getPaymentTypeCount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 245172200221205504L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCount getPaymentTypeCount  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCount() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCount getGetPaymentTypeCount() {
			return getPaymentTypeCount;
		}

		public void setGetPaymentTypeCount(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCount getPaymentTypeCount) {
			this.getPaymentTypeCount = getPaymentTypeCount;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCountResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.getPaymentTypeCountResponse)result;
	}
	

		
}