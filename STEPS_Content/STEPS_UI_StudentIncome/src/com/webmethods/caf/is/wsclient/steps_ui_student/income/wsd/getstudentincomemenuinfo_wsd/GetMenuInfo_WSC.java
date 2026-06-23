package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.IgetStudentIncomeMenuInfo_WSD_PortType.getStudentIncomeMenuInfo.
 */
@ManagedBean(name = "GetStudentIncomeMenuInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 854390122802460672L;

	/**
	 * Default constructor
	 */
	public GetMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.IgetStudentIncomeMenuInfo_WSD_PortType.class, // port type proxy class
			"getStudentIncomeMenuInfo", // method to invoke
			new String[] { "getStudentIncomeMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentIncomeMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudentIncomeMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1028254053449373696L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfo getStudentIncomeMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfo getGetStudentIncomeMenuInfo() {
			return getStudentIncomeMenuInfo;
		}

		public void setGetStudentIncomeMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfo getStudentIncomeMenuInfo) {
			this.getStudentIncomeMenuInfo = getStudentIncomeMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getstudentincomemenuinfo_wsd.getStudentIncomeMenuInfoResponse)result;
	}
	

		
}