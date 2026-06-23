package com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.IsetEnquiryViewed_WSD_PortType.setEnquiryViewed.
 */
public class SetEnquiryViewed_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4380802026783899648L;

	/**
	 * Default constructor
	 */
	public SetEnquiryViewed_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.IsetEnquiryViewed_WSD_PortType.class, // port type proxy class
			"setEnquiryViewed", // method to invoke
			new String[] { "setViewed", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewed.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setEnquiryViewed_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setEnquiryViewed_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewedResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2582622062141232128L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewed setViewed  = new  com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewed() ;

		public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewed getSetViewed() {
			return setViewed;
		}

		public void setSetViewed(com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewed setViewed) {
			this.setViewed = setViewed;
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
	public com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewedResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.studentenquiry.wsd.setenquiryviewed_wsd.setViewedResponse)result;
	}
	

		
}