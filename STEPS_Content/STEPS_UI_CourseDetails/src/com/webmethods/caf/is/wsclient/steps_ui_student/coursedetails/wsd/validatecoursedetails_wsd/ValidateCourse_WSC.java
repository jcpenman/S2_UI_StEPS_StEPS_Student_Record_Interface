package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.IvalidateCourseDetails_WSD_PortType.validateCourseDetails.
 */
@ManagedBean(name = "ValidateCourseDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ValidateCourse_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7811166156075936768L;

	/**
	 * Default constructor
	 */
	public ValidateCourse_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.IvalidateCourseDetails_WSD_PortType.class, // port type proxy class
			"validateCourseDetails", // method to invoke
			new String[] { "validateCourseDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateCourseDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateCourseDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 157064609797459968L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetails validateCourseDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetails getValidateCourseDetails() {
			return validateCourseDetails;
		}

		public void setValidateCourseDetails(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetails validateCourseDetails) {
			this.validateCourseDetails = validateCourseDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.validatecoursedetails_wsd.validateCourseDetailsResponse)result;
	}
	

		
}