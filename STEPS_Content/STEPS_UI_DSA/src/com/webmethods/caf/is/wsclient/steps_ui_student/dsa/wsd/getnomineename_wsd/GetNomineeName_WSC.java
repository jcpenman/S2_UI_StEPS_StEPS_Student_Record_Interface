package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.IgetNomineeName_WSD_PortType.getNomineeName.
 */
public class GetNomineeName_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2827912149681643520L;

	/**
	 * Default constructor
	 */
	public GetNomineeName_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.IgetNomineeName_WSD_PortType.class, // port type proxy class
			"getNomineeName", // method to invoke
			new String[] { "getNomineeName", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeName.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getNomineeName_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getNomineeName_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeNameResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2248564926405647360L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeName getNomineeName  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeName() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeName getGetNomineeName() {
			return getNomineeName;
		}

		public void setGetNomineeName(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeName getNomineeName) {
			this.getNomineeName = getNomineeName;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeNameResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.getNomineeNameResponse)result;
	}
	

		
}