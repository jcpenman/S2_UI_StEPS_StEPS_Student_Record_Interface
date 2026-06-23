package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.IsetTotalAndDeferredDebt_WSD_PortType.setTotalDeferredDebt.
 */
public class SetTotalDeferredDebt_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7400388738347462656L;

	/**
	 * Default constructor
	 */
	public SetTotalDeferredDebt_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.IsetTotalAndDeferredDebt_WSD_PortType.class, // port type proxy class
			"setTotalDeferredDebt", // method to invoke
			new String[] { "setTotalDeferredDebt", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebt.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setTotalAndDeferredDebt_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setTotalAndDeferredDebt_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebtResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7952054542102873088L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebt setTotalDeferredDebt  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebt() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebt getSetTotalDeferredDebt() {
			return setTotalDeferredDebt;
		}

		public void setSetTotalDeferredDebt(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebt setTotalDeferredDebt) {
			this.setTotalDeferredDebt = setTotalDeferredDebt;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebtResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.setTotalDeferredDebtResponse)result;
	}
	

		
}