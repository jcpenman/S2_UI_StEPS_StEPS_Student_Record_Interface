package com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.IgetProblemCase_WSD_PortType.getProblemCase.
 */
@ManagedBean(name = "GetProblemCase")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetProblemCase_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7534115333628936192L;

	/**
	 * Default constructor
	 */
	public GetProblemCase_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.IgetProblemCase_WSD_PortType.class, // port type proxy class
			"getProblemCase", // method to invoke
			new String[] { "getProblemCase", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCase.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getProblemCase_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getProblemCase_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCaseResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5508350285082196992L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCase getProblemCase  = new  com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCase() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCase getGetProblemCase() {
			return getProblemCase;
		}

		public void setGetProblemCase(com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCase getProblemCase) {
			this.getProblemCase = getProblemCase;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCaseResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.getProblemCaseResponse)result;
	}
	

		
}