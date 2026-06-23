package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.IgetCompleteStudentDetails_WSD_PortType.getCompleteStudentDetails.
 */
@ManagedBean(name = "GetCompleteStudentDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Std_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1665033314325502976L;

	/**
	 * Default constructor
	 */
	public Std_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.IgetCompleteStudentDetails_WSD_PortType.class, // port type proxy class
			"getCompleteStudentDetails", // method to invoke
			new String[] { "getCompleteStudentDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCompleteStudentDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCompleteStudentDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6308671302898793472L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetails getCompleteStudentDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetails getGetCompleteStudentDetails() {
			return getCompleteStudentDetails;
		}

		public void setGetCompleteStudentDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetails getCompleteStudentDetails) {
			this.getCompleteStudentDetails = getCompleteStudentDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.getCompleteStudentDetailsResponse)result;
	}
	

		
}