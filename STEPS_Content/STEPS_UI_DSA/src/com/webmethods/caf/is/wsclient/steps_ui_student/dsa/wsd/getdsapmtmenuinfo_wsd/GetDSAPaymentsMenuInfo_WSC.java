package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.IgetDSAPmtMenuInfo_WSD_PortType.getDSAPaymentsMenuInfo.
 */
public class GetDSAPaymentsMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2094397711759592448L;

	/**
	 * Default constructor
	 */
	public GetDSAPaymentsMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.IgetDSAPmtMenuInfo_WSD_PortType.class, // port type proxy class
			"getDSAPaymentsMenuInfo", // method to invoke
			new String[] { "getDSAPaymentsMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDSAPmtMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDSAPmtMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3588970829507466240L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfo getDSAPaymentsMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfo getGetDSAPaymentsMenuInfo() {
			return getDSAPaymentsMenuInfo;
		}

		public void setGetDSAPaymentsMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfo getDSAPaymentsMenuInfo) {
			this.getDSAPaymentsMenuInfo = getDSAPaymentsMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.getDSAPaymentsMenuInfoResponse)result;
	}
	

		
}