package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.IcheckDupDep_WSD_PortType.checkDupDep.
 */
public class CheckDupDep_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9073053674246878208L;

	/**
	 * Default constructor
	 */
	public CheckDupDep_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.IcheckDupDep_WSD_PortType.class, // port type proxy class
			"checkDupDep", // method to invoke
			new String[] { "checkDupDep", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDep.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:checkDupDep_WSD.wsdl");
		setMapUrls(new String[] { "classpath:checkDupDep_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDepResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5290401745923021824L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDep checkDupDep  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDep() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDep getCheckDupDep() {
			return checkDupDep;
		}

		public void setCheckDupDep(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDep checkDupDep) {
			this.checkDupDep = checkDupDep;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDepResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.wsd.checkdupdep_wsd.checkDupDepResponse)result;
	}
	

		
}