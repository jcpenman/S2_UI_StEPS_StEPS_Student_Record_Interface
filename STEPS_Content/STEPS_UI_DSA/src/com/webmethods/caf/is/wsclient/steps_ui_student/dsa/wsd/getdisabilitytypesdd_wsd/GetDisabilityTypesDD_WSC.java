package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd;


import java.io.Serializable;

/**
 * Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.getDisabilityTypesDD.
 */
public class GetDisabilityTypesDD_WSC extends com.webmethods.caf.faces.data.ws.wss.WSSContentProvider {

	private static final long serialVersionUID = 464720494568113152L;
	
	/**
	 * Constructor
	 */
	public GetDisabilityTypesDD_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.class,  // port type proxy class
			"getDisabilityTypesDD", // method to invoke
			new String[] { "getDisabilityTypesDD", } // method parameter names
		);
		
		// init wsclient
		initParams();
		
		
		// parameters bean
		parameters = new Parameters();
			
		// initial result
		result = null;
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters implements Serializable {

		private static final long serialVersionUID = 6131157877931276288L;
		
		public Parameters() {
		}
	
	  
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.GetDisabilityTypesDDE getDisabilityTypesDD  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.GetDisabilityTypesDDE() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.GetDisabilityTypesDDE getGetDisabilityTypesDD() {
			return getDisabilityTypesDD;
		}

		public void setGetDisabilityTypesDD(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.GetDisabilityTypesDDE getDisabilityTypesDD) {
			this.getDisabilityTypesDD = getDisabilityTypesDD;
		}
		
	}
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result bean
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.GetDisabilityTypesDDResponseE getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.STEPS_UI_StudentDSAWSDGetDisabilityTypesDD_WSDStub.GetDisabilityTypesDDResponseE)result;
	}
	
	
}