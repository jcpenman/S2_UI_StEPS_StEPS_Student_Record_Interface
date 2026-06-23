package com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.IgetStudentPaymentReturn_wsd_PortType.getStudentPaymentsReturns.
 */
@ManagedBean(name = "GetStudentPaymentsReturns")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Sp extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2739228857870408704L;

	/**
	 * Default constructor
	 */
	public Sp() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.IgetStudentPaymentReturn_wsd_PortType.class, // port type proxy class
			"getStudentPaymentsReturns", // method to invoke
			new String[] { "getStudentPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentPaymentReturn_wsd.wsdl");
		setMapUrls(new String[] { "classpath:getStudentPaymentReturn_wsd.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1895322461001455616L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPayments getStudentPayments  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPayments() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPayments getGetStudentPayments() {
			return getStudentPayments;
		}

		public void setGetStudentPayments(com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPayments getStudentPayments) {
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.getStudentPaymentsResponse)result;
	}
	

		
}