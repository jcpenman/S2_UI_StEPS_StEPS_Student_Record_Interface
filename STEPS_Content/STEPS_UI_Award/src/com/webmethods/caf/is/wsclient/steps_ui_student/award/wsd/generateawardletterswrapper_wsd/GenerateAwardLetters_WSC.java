package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.IgenerateAwardLettersWrapper_WSD_PortType.generateAwardLettersWrapper.
 */
public class GenerateAwardLetters_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5802985018937029632L;

	/**
	 * Default constructor
	 */
	public GenerateAwardLetters_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.IgenerateAwardLettersWrapper_WSD_PortType.class, // port type proxy class
			"generateAwardLettersWrapper", // method to invoke
			new String[] { "generateAwardLettersWrapper", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapper.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:generateAwardLettersWrapper_WSD.wsdl");
		setMapUrls(new String[] { "classpath:generateAwardLettersWrapper_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapperResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3739734720161898496L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapper generateAwardLettersWrapper  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapper() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapper getGenerateAwardLettersWrapper() {
			return generateAwardLettersWrapper;
		}

		public void setGenerateAwardLettersWrapper(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapper generateAwardLettersWrapper) {
			this.generateAwardLettersWrapper = generateAwardLettersWrapper;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapperResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.generateAwardLettersWrapperResponse)result;
	}
	

		
}