package com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.IdeleteCaseNotes_WSD_PortType.deleteCaseNotes.
 */
@ManagedBean(name = "DeleteCaseNotes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class DeleteCaseNotes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8925570266673697792L;

	/**
	 * Default constructor
	 */
	public DeleteCaseNotes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.IdeleteCaseNotes_WSD_PortType.class, // port type proxy class
			"deleteCaseNotes", // method to invoke
			new String[] { "deleteCaseNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteCaseNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteCaseNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 778413617072656384L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotes deleteCaseNotes  = new  com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotes getDeleteCaseNotes() {
			return deleteCaseNotes;
		}

		public void setDeleteCaseNotes(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotes deleteCaseNotes) {
			this.deleteCaseNotes = deleteCaseNotes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.deleteCaseNotesResponse)result;
	}
	

		
}