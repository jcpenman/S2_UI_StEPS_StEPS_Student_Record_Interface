package com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.IgetAvailableSessions_WSD_PortType.getAvailableSessions.
 */
@ManagedBean(name = "GetAvailableSessions")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetAvailableSessions_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4239022817873472512L;

	/**
	 * Default constructor
	 */
	public GetAvailableSessions_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.IgetAvailableSessions_WSD_PortType.class, // port type proxy class
			"getAvailableSessions", // method to invoke
			new String[] { "getAvailableSessions", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessions.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAvailableSessions_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAvailableSessions_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessionsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6920591265275772928L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessions getAvailableSessions  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessions() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessions getGetAvailableSessions() {
			return getAvailableSessions;
		}

		public void setGetAvailableSessions(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessions getAvailableSessions) {
			this.getAvailableSessions = getAvailableSessions;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessionsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.getAvailableSessionsResponse)result;
	}
	

		
}