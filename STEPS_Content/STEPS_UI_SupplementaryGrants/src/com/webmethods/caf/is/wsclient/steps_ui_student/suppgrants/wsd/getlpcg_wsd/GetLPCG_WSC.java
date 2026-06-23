package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.IgetLPCG_WSD_PortType.getLPCG.
 */
public class GetLPCG_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7491034028932667392L;

	/**
	 * Default constructor
	 */
	public GetLPCG_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.IgetLPCG_WSD_PortType.class, // port type proxy class
			"getLPCG", // method to invoke
			new String[] { "getLPCG", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCG.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLPCG_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLPCG_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCGResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6513128288485347328L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCG getLPCG  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCG() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCG getGetLPCG() {
			return getLPCG;
		}

		public void setGetLPCG(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCG getLPCG) {
			this.getLPCG = getLPCG;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCGResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.getlpcg_wsd.getLPCGResponse)result;
	}
	

		
}