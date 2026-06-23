package com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.IaddPlacementExp_WSD_PortType.addPlacementExp.
 */
public class AddExp_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5467254580176950272L;

	/**
	 * Default constructor
	 */
	public AddExp_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.IaddPlacementExp_WSD_PortType.class, // port type proxy class
			"addPlacementExp", // method to invoke
			new String[] { "addPlacementExp", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExp.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:addPlacementExp_WSD.wsdl");
		setMapUrls(new String[] { "classpath:addPlacementExp_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExpResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 113519305995084800L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExp addPlacementExp  = new  com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExp() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExp getAddPlacementExp() {
			return addPlacementExp;
		}

		public void setAddPlacementExp(com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExp addPlacementExp) {
			this.addPlacementExp = addPlacementExp;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExpResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.nmsbplacementexp.wsd.addplacementexp_wsd.addPlacementExpResponse)result;
	}
	

		
}