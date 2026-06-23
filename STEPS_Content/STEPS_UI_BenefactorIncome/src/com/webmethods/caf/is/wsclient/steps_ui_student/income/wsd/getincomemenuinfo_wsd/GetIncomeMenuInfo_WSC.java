package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.IgetIncomeMenuInfo_WSD_PortType.getIncomeMenuInfo.
 */
public class GetIncomeMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2641669234114953216L;

	/**
	 * Default constructor
	 */
	public GetIncomeMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.IgetIncomeMenuInfo_WSD_PortType.class, // port type proxy class
			"getIncomeMenuInfo", // method to invoke
			new String[] { "getIncomeMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getIncomeMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getIncomeMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfoOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5648949271469632512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfo getIncomeMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfo getGetIncomeMenuInfo() {
			return getIncomeMenuInfo;
		}

		public void setGetIncomeMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfo getIncomeMenuInfo) {
			this.getIncomeMenuInfo = getIncomeMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfoOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.getIncomeMenuInfoOutput)result;
	}
	

		
}