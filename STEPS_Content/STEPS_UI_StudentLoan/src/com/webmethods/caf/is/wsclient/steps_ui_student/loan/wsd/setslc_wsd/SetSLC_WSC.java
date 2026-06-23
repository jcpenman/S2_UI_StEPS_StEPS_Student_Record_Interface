package com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.IsetSLC_WSD_PortType.setSLC.
 */
public class SetSLC_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7603679905296925696L;

	/**
	 * Default constructor
	 */
	public SetSLC_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.IsetSLC_WSD_PortType.class, // port type proxy class
			"setSLC", // method to invoke
			new String[] { "setSLC", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLC.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setSLC_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setSLC_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLCResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 9178359135625885696L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLC setSLC  = new  com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLC() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLC getSetSLC() {
			return setSLC;
		}

		public void setSetSLC(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLC setSLC) {
			this.setSLC = setSLC;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLCResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.setSLCResponse)result;
	}
	

		
}