package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.IgetBenIdsFromStudSession_WSD_PortType.getBenIdsFromStudSession.
 */
@ManagedBean(name = "GetBenIdsFromStudSession")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetBenIdsFromStudSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 657676726990448640L;

	/**
	 * Default constructor
	 */
	public GetBenIdsFromStudSession_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.IgetBenIdsFromStudSession_WSD_PortType.class, // port type proxy class
			"getBenIdsFromStudSession", // method to invoke
			new String[] { "getBenIdsFromStudSession", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBenIdsFromStudSession_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBenIdsFromStudSession_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6693710493402226688L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSession getBenIdsFromStudSession  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSession() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSession getGetBenIdsFromStudSession() {
			return getBenIdsFromStudSession;
		}

		public void setGetBenIdsFromStudSession(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSession getBenIdsFromStudSession) {
			this.getBenIdsFromStudSession = getBenIdsFromStudSession;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSessionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenidsfromstudsession_wsd.getBenIdsFromStudSessionResponse)result;
	}
	

		
}