package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.IsetProvisionalFlag_WSD_PortType.setProvisionalFlag.
 */
public class SetProvisionalFlag_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3109045851006917632L;

	/**
	 * Default constructor
	 */
	public SetProvisionalFlag_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.IsetProvisionalFlag_WSD_PortType.class, // port type proxy class
			"setProvisionalFlag", // method to invoke
			new String[] { "setProvisionalFlag", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlag.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setProvisionalFlag_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setProvisionalFlag_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlagResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3890707060600861696L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlag setProvisionalFlag  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlag() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlag getSetProvisionalFlag() {
			return setProvisionalFlag;
		}

		public void setSetProvisionalFlag(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlag setProvisionalFlag) {
			this.setProvisionalFlag = setProvisionalFlag;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlagResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.setProvisionalFlagResponse)result;
	}
	

		
}