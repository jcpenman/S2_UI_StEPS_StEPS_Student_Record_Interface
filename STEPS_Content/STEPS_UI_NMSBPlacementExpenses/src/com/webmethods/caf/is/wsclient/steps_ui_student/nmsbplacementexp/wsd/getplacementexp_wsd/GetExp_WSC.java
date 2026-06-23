package com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.IgetPlacementExp_WSD_PortType.getPlacementExp.
 */
public class GetExp_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7442499008436274176L;

	/**
	 * Default constructor
	 */
	public GetExp_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.IgetPlacementExp_WSD_PortType.class, // port type proxy class
			"getPlacementExp", // method to invoke
			new String[] { "getPlacementExp", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExp.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPlacementExp_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getPlacementExp_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExpResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6398828670837057536L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExp getPlacementExp  = new  com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExp() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExp getGetPlacementExp() {
			return getPlacementExp;
		}

		public void setGetPlacementExp(com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExp getPlacementExp) {
			this.getPlacementExp = getPlacementExp;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExpResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.getplacementexp_wsd.getPlacementExpResponse)result;
	}
	

		
}