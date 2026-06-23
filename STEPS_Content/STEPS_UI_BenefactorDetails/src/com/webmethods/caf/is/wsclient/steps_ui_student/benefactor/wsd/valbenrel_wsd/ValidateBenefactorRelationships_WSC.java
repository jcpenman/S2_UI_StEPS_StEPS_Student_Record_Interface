package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.IvalBenRel_WSD_PortType.validateBenefactorRelationships.
 */
public class ValidateBenefactorRelationships_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 96471452951875584L;

	/**
	 * Default constructor
	 */
	public ValidateBenefactorRelationships_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.IvalBenRel_WSD_PortType.class, // port type proxy class
			"validateBenefactorRelationships", // method to invoke
			new String[] { "validateBenefactorRelationships", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationships.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:valBenRel_WSD.wsdl");
		setMapUrls(new String[] { "classpath:valBenRel_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationshipsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6267284025848307712L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationships validateBenefactorRelationships  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationships() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationships getValidateBenefactorRelationships() {
			return validateBenefactorRelationships;
		}

		public void setValidateBenefactorRelationships(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationships validateBenefactorRelationships) {
			this.validateBenefactorRelationships = validateBenefactorRelationships;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationshipsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.valbenrel_wsd.validateBenefactorRelationshipsResponse)result;
	}
	

		
}