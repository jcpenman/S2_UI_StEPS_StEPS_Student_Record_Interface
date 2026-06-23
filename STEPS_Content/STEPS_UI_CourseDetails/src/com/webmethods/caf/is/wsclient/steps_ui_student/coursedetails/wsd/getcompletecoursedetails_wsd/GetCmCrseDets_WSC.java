package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.IgetCompleteCourseDetails_WSD_PortType.getCompleteCourseDetails.
 */
@ManagedBean(name = "GetCompleteCourseDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCmCrseDets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1373783238814272512L;

	/**
	 * Default constructor
	 */
	public GetCmCrseDets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.IgetCompleteCourseDetails_WSD_PortType.class, // port type proxy class
			"getCompleteCourseDetails", // method to invoke
			new String[] { "getCompleteCourseDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCompleteCourseDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCompleteCourseDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3885046411161832448L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetails getCompleteCourseDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetails getGetCompleteCourseDetails() {
			return getCompleteCourseDetails;
		}

		public void setGetCompleteCourseDetails(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetails getCompleteCourseDetails) {
			this.getCompleteCourseDetails = getCompleteCourseDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcompletecoursedetails_wsd.getCompleteCourseDetailsResponse)result;
	}
	

		
}