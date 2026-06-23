package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.IsetNmsbTotalAndDeferredDebt_WSD_PortType.setNmsbTotalDeferredDebt.
 */
public class SetNmsbTotalDeferredDebt_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1080891309590654976L;

	/**
	 * Default constructor
	 */
	public SetNmsbTotalDeferredDebt_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.IsetNmsbTotalAndDeferredDebt_WSD_PortType.class, // port type proxy class
			"setNmsbTotalDeferredDebt", // method to invoke
			new String[] { "setNmsbTotalDeferredDebt", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebt.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setNmsbTotalAndDeferredDebt_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setNmsbTotalAndDeferredDebt_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebtResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5639959093195163648L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebt setNmsbTotalDeferredDebt  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebt() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebt getSetNmsbTotalDeferredDebt() {
			return setNmsbTotalDeferredDebt;
		}

		public void setSetNmsbTotalDeferredDebt(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebt setNmsbTotalDeferredDebt) {
			this.setNmsbTotalDeferredDebt = setNmsbTotalDeferredDebt;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebtResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.setNmsbTotalDeferredDebtResponse)result;
	}
	

		
}