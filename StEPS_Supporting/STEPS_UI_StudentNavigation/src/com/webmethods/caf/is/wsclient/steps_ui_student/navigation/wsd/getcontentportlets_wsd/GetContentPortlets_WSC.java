package com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.IgetContentPortlets_WSD_PortType.getContentPortlets.
 */
public class GetContentPortlets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3284043910620734464L;

	/**
	 * Default constructor
	 */
	public GetContentPortlets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.IgetContentPortlets_WSD_PortType.class, // port type proxy class
			"getContentPortlets", // method to invoke
			new String[] { "getContentPortlets", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortlets.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getContentPortlets_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getContentPortlets_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortletsOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7738639769417294848L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortlets getContentPortlets  = new  com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortlets() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortlets getGetContentPortlets() {
			return getContentPortlets;
		}

		public void setGetContentPortlets(com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortlets getContentPortlets) {
			this.getContentPortlets = getContentPortlets;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortletsOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.navigation.wsd.getcontentportlets_wsd.getContentPortletsOutput)result;
	}
	

		
}