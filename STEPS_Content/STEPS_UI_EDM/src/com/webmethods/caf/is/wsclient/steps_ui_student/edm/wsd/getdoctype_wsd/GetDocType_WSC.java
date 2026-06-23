package com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.IgetDocType_WSD_PortType.getDocType.
 */
public class GetDocType_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8664197410242982912L;

	/**
	 * Default constructor
	 */
	public GetDocType_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.IgetDocType_WSD_PortType.class, // port type proxy class
			"getDocType", // method to invoke
			new String[] { "getDocType", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDocType_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDocType_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1704955679542984704L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocType getDocType  = new  com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocType() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocType getGetDocType() {
			return getDocType;
		}

		public void setGetDocType(com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocType getDocType) {
			this.getDocType = getDocType;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocTypeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.getdoctype_wsd.getDocTypeResponse)result;
	}
	

		
}