package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.IgetStudentProvStatus_WSD_PortType.getStudentProvStatus.
 */
@ManagedBean(name = "GetStudentProvStatus3")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudentProvStatus3_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6452732586187755520L;

	/**
	 * Default constructor
	 */
	public GetStudentProvStatus3_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.IgetStudentProvStatus_WSD_PortType.class, // port type proxy class
			"getStudentProvStatus", // method to invoke
			new String[] { "getStudentProvStatus", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentProvStatus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudentProvStatus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5374539139076566016L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatus getStudentProvStatus  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatus() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatus getGetStudentProvStatus() {
			return getStudentProvStatus;
		}

		public void setGetStudentProvStatus(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatus getStudentProvStatus) {
			this.getStudentProvStatus = getStudentProvStatus;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatusResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getstudentprovstatus_wsd.getStudentProvStatusResponse)result;
	}
	

		
}