package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.IsetBenefactorIncome_WSD_PortType.setBenefactorIncome.
 */
public class SetBenefactorIncome_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1527236879805908992L;

	/**
	 * Default constructor
	 */
	public SetBenefactorIncome_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.IsetBenefactorIncome_WSD_PortType.class, // port type proxy class
			"setBenefactorIncome", // method to invoke
			new String[] { "setBenefactorIncome", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncome.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setBenefactorIncome_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setBenefactorIncome_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncomeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8365678623354732544L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncome setBenefactorIncome  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncome() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncome getSetBenefactorIncome() {
			return setBenefactorIncome;
		}

		public void setSetBenefactorIncome(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncome setBenefactorIncome) {
			this.setBenefactorIncome = setBenefactorIncome;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncomeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.setBenefactorIncomeResponse)result;
	}
	

		
}