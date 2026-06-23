package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.IvalidateDuplicateAwardNotice_WSD_PortType.validateDuplicateAwardNotice.
 */
public class ValidateDupAwardNotice_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7543213667220167680L;

	/**
	 * Default constructor
	 */
	public ValidateDupAwardNotice_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.IvalidateDuplicateAwardNotice_WSD_PortType.class, // port type proxy class
			"validateDuplicateAwardNotice", // method to invoke
			new String[] { "validateDuplicateAwardNotice", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNotice.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateDuplicateAwardNotice_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateDuplicateAwardNotice_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNoticeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3750195481970339840L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNotice validateDuplicateAwardNotice  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNotice() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNotice getValidateDuplicateAwardNotice() {
			return validateDuplicateAwardNotice;
		}

		public void setValidateDuplicateAwardNotice(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNotice validateDuplicateAwardNotice) {
			this.validateDuplicateAwardNotice = validateDuplicateAwardNotice;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNoticeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.validateDuplicateAwardNoticeResponse)result;
	}
	

		
}