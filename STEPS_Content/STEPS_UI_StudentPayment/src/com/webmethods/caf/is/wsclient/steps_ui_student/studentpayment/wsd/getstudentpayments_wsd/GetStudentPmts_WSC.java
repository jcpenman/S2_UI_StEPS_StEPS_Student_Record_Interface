package com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.IgetStudentPayments_WSD_PortType.getStudentPayments.
 */
@ManagedBean(name = "GetStudentPayments")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudentPmts_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 827309805592937472L;

	/**
	 * Default constructor
	 */
	public GetStudentPmts_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.IgetStudentPayments_WSD_PortType.class, // port type proxy class
			"getStudentPayments", // method to invoke
			new String[] { "getStudentPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentPayments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudentPayments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2456763489780253696L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPayments getStudentPayments  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPayments() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPayments getGetStudentPayments() {
			return getStudentPayments;
		}

		public void setGetStudentPayments(com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPayments getStudentPayments) {
			this.getStudentPayments = getStudentPayments;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.getStudentPaymentsResponse)result;
	}
	

		
}