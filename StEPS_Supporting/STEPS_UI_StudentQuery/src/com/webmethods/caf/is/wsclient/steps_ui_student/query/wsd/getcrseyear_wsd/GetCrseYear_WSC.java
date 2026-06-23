package com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.IgetCrseYear_WSD_PortType.getCrseYear.
 */
public class GetCrseYear_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1480808684219249664L;

	/**
	 * Default constructor
	 */
	public GetCrseYear_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.IgetCrseYear_WSD_PortType.class, // port type proxy class
			"getCrseYear", // method to invoke
			new String[] { "getCrseYear", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYear.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCrseYear_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCrseYear_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYearResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7275880519288603648L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYear getCrseYear  = new  com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYear() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYear getGetCrseYear() {
			return getCrseYear;
		}

		public void setGetCrseYear(com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYear getCrseYear) {
			this.getCrseYear = getCrseYear;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYearResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.query.wsd.getcrseyear_wsd.getCrseYearResponse)result;
	}
	

		
}