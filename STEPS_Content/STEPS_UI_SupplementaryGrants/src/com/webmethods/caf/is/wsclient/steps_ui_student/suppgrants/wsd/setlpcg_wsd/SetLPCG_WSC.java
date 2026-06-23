package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.IsetLPCG_WSD_PortType.setLPCG.
 */
public class SetLPCG_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4708945747639530496L;

	/**
	 * Default constructor
	 */
	public SetLPCG_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.IsetLPCG_WSD_PortType.class, // port type proxy class
			"setLPCG", // method to invoke
			new String[] { "setLPCG", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCG.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setLPCG_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setLPCG_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCGResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6018578892065162240L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCG setLPCG  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCG() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCG getSetLPCG() {
			return setLPCG;
		}

		public void setSetLPCG(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCG setLPCG) {
			this.setLPCG = setLPCG;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCGResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.setlpcg_wsd.setLPCGResponse)result;
	}
	

		
}