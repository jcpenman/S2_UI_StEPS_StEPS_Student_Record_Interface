package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.IvalidateBenefactorIncome_WSD_PortType.validateBenefactorIncome.
 */
public class ValidateBenefactorIncome_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7835560029132260352L;

	/**
	 * Default constructor
	 */
	public ValidateBenefactorIncome_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.IvalidateBenefactorIncome_WSD_PortType.class, // port type proxy class
			"validateBenefactorIncome", // method to invoke
			new String[] { "validateBenefactorIncome", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncome.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateBenefactorIncome_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateBenefactorIncome_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncomeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6820248016560428032L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncome validateBenefactorIncome  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncome() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncome getValidateBenefactorIncome() {
			return validateBenefactorIncome;
		}

		public void setValidateBenefactorIncome(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncome validateBenefactorIncome) {
			this.validateBenefactorIncome = validateBenefactorIncome;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncomeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.validateBenefactorIncomeResponse)result;
	}
	

		
}