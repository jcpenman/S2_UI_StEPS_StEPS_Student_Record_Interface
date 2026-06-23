package com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.IsetAwardInstalment_WSD_PortType.setAwardInstalment.
 */
public class SetAwardInstalmnt_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4382573970154564608L;

	/**
	 * Default constructor
	 */
	public SetAwardInstalmnt_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.IsetAwardInstalment_WSD_PortType.class, // port type proxy class
			"setAwardInstalment", // method to invoke
			new String[] { "setAwardInstalment", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalment.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setAwardInstalment_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setAwardInstalment_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalmentResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2425405967107525632L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalment setAwardInstalment  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalment() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalment getSetAwardInstalment() {
			return setAwardInstalment;
		}

		public void setSetAwardInstalment(com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalment setAwardInstalment) {
			this.setAwardInstalment = setAwardInstalment;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalmentResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.setAwardInstalmentResponse)result;
	}
	

		
}