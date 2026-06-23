package com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.IgetTermDates_WSD_PortType.getTermDates.
 */
public class GetTermDates_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2251258958882042880L;

	/**
	 * Default constructor
	 */
	public GetTermDates_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.IgetTermDates_WSD_PortType.class, // port type proxy class
			"getTermDates", // method to invoke
			new String[] { "getTermDates", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDates.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTermDates_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTermDates_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDatesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4251565062624360448L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDates getTermDates  = new  com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDates() ;

		public com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDates getGetTermDates() {
			return getTermDates;
		}

		public void setGetTermDates(com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDates getTermDates) {
			this.getTermDates = getTermDates;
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
	public com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDatesResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.getTermDatesResponse)result;
	}
	

		
}