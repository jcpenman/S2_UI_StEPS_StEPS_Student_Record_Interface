package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd;


import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.getInterruptionToStudy.
 */
@ManagedBean(name = "GetInterruptionToStudy")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetInterruptionToStudy extends com.webmethods.caf.faces.data.ws.wss.WSSContentProvider {

	private static final long serialVersionUID = 6009685855341237248L;
	
	/**
	 * Constructor
	 */
	public GetInterruptionToStudy() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.class,  // port type proxy class
			"getInterruptionToStudy", // method to invoke
			new String[] { "getInterruptionToStudy", } // method parameter names
		);
		
		// init wsclient
		initParams();
		
		
		// parameters bean
		parameters = new Parameters();
			
		// initial result
		result = null;
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters implements Serializable {

		private static final long serialVersionUID = 1344720512231899136L;
		
		public Parameters() {
		}
	
	  
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.GetInterruptionToStudyE getInterruptionToStudy  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.GetInterruptionToStudyE() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.GetInterruptionToStudyE getGetInterruptionToStudy() {
			return getInterruptionToStudy;
		}

		public void setGetInterruptionToStudy(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.GetInterruptionToStudyE getInterruptionToStudy) {
			this.getInterruptionToStudy = getInterruptionToStudy;
		}
		
	}
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result bean
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.GetInterruptionToStudyResponseE getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getinterruptiontostudy_wsd.STEPS_UI_StudentCourseDetailsWSDGetInterruptionToStudy_WSDStub.GetInterruptionToStudyResponseE)result;
	}
	
	
}