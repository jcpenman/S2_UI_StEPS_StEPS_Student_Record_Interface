package com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.IsearchCaseNotes_WSD_PortType.searchCaseNotes.
 */
@ManagedBean(name = "SearchCaseNotes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SearchCaseNotes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6876207151862972416L;

	/**
	 * Default constructor
	 */
	public SearchCaseNotes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.IsearchCaseNotes_WSD_PortType.class, // port type proxy class
			"searchCaseNotes", // method to invoke
			new String[] { "searchCaseNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:searchCaseNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:searchCaseNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4916934589065042944L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes searchCaseNotes  = new  com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes getSearchCaseNotes() {
			return searchCaseNotes;
		}

		public void setSearchCaseNotes(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes searchCaseNotes) {
			this.searchCaseNotes = searchCaseNotes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotesResponse)result;
	}
	

		
}