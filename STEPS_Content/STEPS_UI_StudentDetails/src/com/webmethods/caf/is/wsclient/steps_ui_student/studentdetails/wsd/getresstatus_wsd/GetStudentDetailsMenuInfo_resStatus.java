package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.IgetResStatus_WSD_PortType.getStudentDetailsMenuInfo_resStatus.
 */
@ManagedBean(name = "GetStudentDetailsMenuInfo_resStatus")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudentDetailsMenuInfo_resStatus extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8786258071557620736L;

	/**
	 * Default constructor
	 */
	public GetStudentDetailsMenuInfo_resStatus() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.IgetResStatus_WSD_PortType.class, // port type proxy class
			"getStudentDetailsMenuInfo_resStatus", // method to invoke
			new String[] { "getStudentDetailsMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getResStatus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getResStatus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1084974033259360256L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfo getStudentDetailsMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfo getGetStudentDetailsMenuInfo() {
			return getStudentDetailsMenuInfo;
		}

		public void setGetStudentDetailsMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfo getStudentDetailsMenuInfo) {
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.getStudentDetailsMenuInfoResponse)result;
	}
	

		
}