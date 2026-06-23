package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.IcheckDuplicateBenefactor_WSD_PortType.checkDuplicateBenefactor.
 */
public class DupBen_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4828414559863991296L;

	/**
	 * Default constructor
	 */
	public DupBen_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.IcheckDuplicateBenefactor_WSD_PortType.class, // port type proxy class
			"checkDuplicateBenefactor", // method to invoke
			new String[] { "checkDuplicateBenefactor", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactor.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:checkDuplicateBenefactor_WSD.wsdl");
		setMapUrls(new String[] { "classpath:checkDuplicateBenefactor_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactorResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2744791167252333568L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactor checkDuplicateBenefactor  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactor() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactor getCheckDuplicateBenefactor() {
			return checkDuplicateBenefactor;
		}

		public void setCheckDuplicateBenefactor(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactor checkDuplicateBenefactor) {
			this.checkDuplicateBenefactor = checkDuplicateBenefactor;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactorResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.checkduplicatebenefactor_wsd.checkDuplicateBenefactorResponse)result;
	}
	

		
}