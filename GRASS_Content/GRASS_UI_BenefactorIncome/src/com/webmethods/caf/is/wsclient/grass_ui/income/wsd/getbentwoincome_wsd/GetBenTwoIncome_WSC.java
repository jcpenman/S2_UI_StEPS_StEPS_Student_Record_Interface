package com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.IgetBenTwoIncome_WSD_PortType.getBenTwoIncome.
 */
public class GetBenTwoIncome_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1724114987615205376L;

	/**
	 * Default constructor
	 */
	public GetBenTwoIncome_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.IgetBenTwoIncome_WSD_PortType.class, // port type proxy class
			"getBenTwoIncome", // method to invoke
			new String[] { "getBenTwoIncome", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncome.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBenTwoIncome_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBenTwoIncome_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncomeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2296457519102110720L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncome getBenTwoIncome  = new  com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncome() ;

		public com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncome getGetBenTwoIncome() {
			return getBenTwoIncome;
		}

		public void setGetBenTwoIncome(com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncome getBenTwoIncome) {
			this.getBenTwoIncome = getBenTwoIncome;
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
	public com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncomeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.getBenTwoIncomeResponse)result;
	}
	

		
}