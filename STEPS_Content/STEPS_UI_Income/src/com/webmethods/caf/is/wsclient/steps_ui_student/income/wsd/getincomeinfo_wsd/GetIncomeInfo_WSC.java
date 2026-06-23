package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.IgetIncomeInfo_WSD_PortType.getIncomeInfo.
 */
public class GetIncomeInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 800090738569611264L;

	/**
	 * Default constructor
	 */
	public GetIncomeInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.IgetIncomeInfo_WSD_PortType.class, // port type proxy class
			"getIncomeInfo", // method to invoke
			new String[] { "getIncomeInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getIncomeInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getIncomeInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2682093713092976640L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfo getIncomeInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfo getGetIncomeInfo() {
			return getIncomeInfo;
		}

		public void setGetIncomeInfo(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfo getIncomeInfo) {
			this.getIncomeInfo = getIncomeInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.getIncomeInfoResponse)result;
	}
	

		
}