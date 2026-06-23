package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.IcheckDupSpouse_WSD_PortType.checkDupSpouse.
 */
public class CheckDupSpouse_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7542341210691355648L;

	/**
	 * Default constructor
	 */
	public CheckDupSpouse_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.IcheckDupSpouse_WSD_PortType.class, // port type proxy class
			"checkDupSpouse", // method to invoke
			new String[] { "checkDupSpouse", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouse.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:checkDupSpouse_WSD.wsdl");
		setMapUrls(new String[] { "classpath:checkDupSpouse_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouseResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5478564448728552448L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouse checkDupSpouse  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouse() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouse getCheckDupSpouse() {
			return checkDupSpouse;
		}

		public void setCheckDupSpouse(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouse checkDupSpouse) {
			this.checkDupSpouse = checkDupSpouse;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouseResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupspouse_wsd.checkDupSpouseResponse)result;
	}
	

		
}