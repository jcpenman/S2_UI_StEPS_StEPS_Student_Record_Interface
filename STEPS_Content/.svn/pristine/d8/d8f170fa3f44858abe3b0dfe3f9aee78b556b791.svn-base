package com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.IsetCaseNote_WSD_PortType.setCaseNote.
 */
@ManagedBean(name = "SetCaseNote")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetCaseNote_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6546173733698907136L;

	/**
	 * Default constructor
	 */
	public SetCaseNote_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.IsetCaseNote_WSD_PortType.class, // port type proxy class
			"setCaseNote", // method to invoke
			new String[] { "setCaseNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setCaseNote_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setCaseNote_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3395833316886939648L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotes setCaseNotes  = new  com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotes getSetCaseNotes() {
			return setCaseNotes;
		}

		public void setSetCaseNotes(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotes setCaseNotes) {
			this.setCaseNotes = setCaseNotes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.setCaseNotesResponse)result;
	}
	

		
}