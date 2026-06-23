package com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.IgetHistory_WSD_PortType.getHistory.
 */
@ManagedBean(name = "GetHistory")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetHistory_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2717393520293694464L;

	/**
	 * Default constructor
	 */
	public GetHistory_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.IgetHistory_WSD_PortType.class, // port type proxy class
			"getHistory", // method to invoke
			new String[] { "getHistory", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistory.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getHistory_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getHistory_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistoryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2242834230460716032L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistory getHistory  = new  com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistory() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistory getGetHistory() {
			return getHistory;
		}

		public void setGetHistory(com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistory getHistory) {
			this.getHistory = getHistory;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistoryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.history.wsd.gethistory_wsd.getHistoryResponse)result;
	}
	

		
}