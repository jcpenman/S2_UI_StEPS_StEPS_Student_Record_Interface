package com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.IaddCaseNotes_WSD_PortType.addCaseNotes.
 */
@ManagedBean(name = "AddCaseNotes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AddCaseNotes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 806096127335172096L;

	/**
	 * Default constructor
	 */
	public AddCaseNotes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.IaddCaseNotes_WSD_PortType.class, // port type proxy class
			"addCaseNotes", // method to invoke
			new String[] { "addCaseNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:addCaseNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:addCaseNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4740292774291782656L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotes addCaseNotes  = new  com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotes getAddCaseNotes() {
			return addCaseNotes;
		}

		public void setAddCaseNotes(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotes addCaseNotes) {
			this.addCaseNotes = addCaseNotes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.addCaseNotesResponse)result;
	}
	

		
}