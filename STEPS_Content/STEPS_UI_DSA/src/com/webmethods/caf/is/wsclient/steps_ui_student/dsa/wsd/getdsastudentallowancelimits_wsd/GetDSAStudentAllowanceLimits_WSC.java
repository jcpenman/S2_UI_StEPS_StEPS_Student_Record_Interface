package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.IgetDSAStudentAllowanceLimits_WSD_PortType.getDSAStudentAllowanceLimits.
 */
public class GetDSAStudentAllowanceLimits_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 605590742747901952L;

	/**
	 * Default constructor
	 */
	public GetDSAStudentAllowanceLimits_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.IgetDSAStudentAllowanceLimits_WSD_PortType.class, // port type proxy class
			"getDSAStudentAllowanceLimits", // method to invoke
			new String[] { "getDSAStudentAllowanceLimits", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimits.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDSAStudentAllowanceLimits_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDSAStudentAllowanceLimits_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimitsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2416856527626746880L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimits getDSAStudentAllowanceLimits  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimits() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimits getGetDSAStudentAllowanceLimits() {
			return getDSAStudentAllowanceLimits;
		}

		public void setGetDSAStudentAllowanceLimits(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimits getDSAStudentAllowanceLimits) {
			this.getDSAStudentAllowanceLimits = getDSAStudentAllowanceLimits;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimitsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.getDSAStudentAllowanceLimitsResponse)result;
	}
	

		
}