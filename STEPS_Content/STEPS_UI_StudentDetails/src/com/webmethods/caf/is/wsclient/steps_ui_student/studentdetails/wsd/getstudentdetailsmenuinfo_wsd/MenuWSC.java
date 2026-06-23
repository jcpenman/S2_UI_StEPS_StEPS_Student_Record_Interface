package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.IgetStudentDetailsMenuInfo_WSD_PortType.getStudentDetailsMenuInfo.
 */
@ManagedBean(name = "GetStudentDetailsMenuInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class MenuWSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1611898812530543616L;

	/**
	 * Default constructor
	 */
	public MenuWSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.IgetStudentDetailsMenuInfo_WSD_PortType.class, // port type proxy class
			"getStudentDetailsMenuInfo", // method to invoke
			new String[] { "getStudentDetailsMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentDetailsMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudentDetailsMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3367692082352748544L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfo getStudentDetailsMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfo getGetStudentDetailsMenuInfo() {
			return getStudentDetailsMenuInfo;
		}

		public void setGetStudentDetailsMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfo getStudentDetailsMenuInfo) {
			this.getStudentDetailsMenuInfo = getStudentDetailsMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.getStudentDetailsMenuInfoResponse)result;
	}
	

		
}