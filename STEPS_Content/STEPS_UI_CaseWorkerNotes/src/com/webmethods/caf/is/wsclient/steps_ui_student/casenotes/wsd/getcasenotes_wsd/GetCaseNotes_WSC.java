package com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.IgetCaseNotes_WSD_PortType.getCaseNotes.
 */
@ManagedBean(name = "GetCaseNotes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCaseNotes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1778925019169871872L;

	/**
	 * Default constructor
	 */
	public GetCaseNotes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.IgetCaseNotes_WSD_PortType.class, // port type proxy class
			"getCaseNotes", // method to invoke
			new String[] { "getCaseNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCaseNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCaseNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6566350384598340608L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotes getCaseNotes  = new  com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotes getGetCaseNotes() {
			return getCaseNotes;
		}

		public void setGetCaseNotes(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotes getCaseNotes) {
			this.getCaseNotes = getCaseNotes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.getCaseNotesResponse)result;
	}
	

		
}