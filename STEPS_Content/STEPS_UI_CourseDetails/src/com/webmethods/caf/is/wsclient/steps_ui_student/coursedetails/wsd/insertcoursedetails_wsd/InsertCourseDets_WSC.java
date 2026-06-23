package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.IinsertCourseDetails_WSD_PortType.insertCourseDetails.
 */
@ManagedBean(name = "InsertCourseDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertCourseDets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 109110561585028096L;

	/**
	 * Default constructor
	 */
	public InsertCourseDets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.IinsertCourseDetails_WSD_PortType.class, // port type proxy class
			"insertCourseDetails", // method to invoke
			new String[] { "insertCourseDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertCourseDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertCourseDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8421711861736610816L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetails insertCourseDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetails getInsertCourseDetails() {
			return insertCourseDetails;
		}

		public void setInsertCourseDetails(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetails insertCourseDetails) {
			this.insertCourseDetails = insertCourseDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.insertcoursedetails_wsd.insertCourseDetailsResponse)result;
	}
	

		
}