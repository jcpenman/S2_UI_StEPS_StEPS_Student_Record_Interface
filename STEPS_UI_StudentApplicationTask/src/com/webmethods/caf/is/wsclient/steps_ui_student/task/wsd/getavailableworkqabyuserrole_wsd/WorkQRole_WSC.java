package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.IgetAvailableWorkQaByUserRole_WSD_PortType.getAvailableWorkQsByUserRole.
 */
public class WorkQRole_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5803232365624992768L;

	/**
	 * Default constructor
	 */
	public WorkQRole_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.IgetAvailableWorkQaByUserRole_WSD_PortType.class, // port type proxy class
			"getAvailableWorkQsByUserRole", // method to invoke
			new String[] { "getAvailableWorkQsByUserRole", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAvailableWorkQaByUserRole_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAvailableWorkQaByUserRole_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRoleResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3564129230762165248L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole getAvailableWorkQsByUserRole  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole getGetAvailableWorkQsByUserRole() {
			return getAvailableWorkQsByUserRole;
		}

		public void setGetAvailableWorkQsByUserRole(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole getAvailableWorkQsByUserRole) {
			this.getAvailableWorkQsByUserRole = getAvailableWorkQsByUserRole;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRoleResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRoleResponse)result;
	}
	

		
}