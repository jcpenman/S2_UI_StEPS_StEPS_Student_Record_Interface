package com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.IgetOnilneAccount_WSD_PortType.getOnlineAccount.
 */
public class GetOnlineAccount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4498817126265125888L;

	/**
	 * Default constructor
	 */
	public GetOnlineAccount_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.IgetOnilneAccount_WSD_PortType.class, // port type proxy class
			"getOnlineAccount", // method to invoke
			new String[] { "getOnlineAccount", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getOnilneAccount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getOnilneAccount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2302385205257666560L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccount getOnlineAccount  = new  com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccount() ;

		public com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccount getGetOnlineAccount() {
			return getOnlineAccount;
		}

		public void setGetOnlineAccount(com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccount getOnlineAccount) {
			this.getOnlineAccount = getOnlineAccount;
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
	public com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccountResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.getOnlineAccountResponse)result;
	}
	

		
}