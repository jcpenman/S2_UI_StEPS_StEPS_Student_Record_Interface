package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.IgetValidationInfo_WSD_PortType.getValidationInfo.
 */
@ManagedBean(name = "GetValidationInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetValidationInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2419779112010033152L;

	/**
	 * Default constructor
	 */
	public GetValidationInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.IgetValidationInfo_WSD_PortType.class, // port type proxy class
			"getValidationInfo", // method to invoke
			new String[] { "getValidationInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getValidationInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getValidationInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 448287490993900544L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfo getValidationInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfo getGetValidationInfo() {
			return getValidationInfo;
		}

		public void setGetValidationInfo(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfo getValidationInfo) {
			this.getValidationInfo = getValidationInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.getValidationInfoResponse)result;
	}
	

		
}