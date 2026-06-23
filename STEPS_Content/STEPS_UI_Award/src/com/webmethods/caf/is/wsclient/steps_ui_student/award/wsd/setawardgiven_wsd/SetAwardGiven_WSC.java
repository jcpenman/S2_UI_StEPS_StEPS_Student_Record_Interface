package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.IsetAwardGiven_WSD_PortType.setAwardGiven.
 */
public class SetAwardGiven_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3963779050806210560L;

	/**
	 * Default constructor
	 */
	public SetAwardGiven_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.IsetAwardGiven_WSD_PortType.class, // port type proxy class
			"setAwardGiven", // method to invoke
			new String[] { "setAwardGiven", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGiven.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setAwardGiven_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setAwardGiven_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGivenResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3174654343229175808L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGiven setAwardGiven  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGiven() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGiven getSetAwardGiven() {
			return setAwardGiven;
		}

		public void setSetAwardGiven(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGiven setAwardGiven) {
			this.setAwardGiven = setAwardGiven;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGivenResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.setAwardGivenResponse)result;
	}
	

		
}