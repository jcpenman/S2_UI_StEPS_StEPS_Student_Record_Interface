package com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.IgetStudentPayRec_PortType.getStudentPaymentsReturns.
 */
@ManagedBean(name = "GetStudentPaymentsReturns3")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudPayRec extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2031714632769695744L;

	/**
	 * Default constructor
	 */
	public GetStudPayRec() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.IgetStudentPayRec_PortType.class, // port type proxy class
			"getStudentPaymentsReturns", // method to invoke
			new String[] { "getStudentPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentPayRec.wsdl");
		setMapUrls(new String[] { "classpath:getStudentPayRec.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8158231664707586048L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPayments getStudentPayments  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPayments() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPayments getGetStudentPayments() {
			return getStudentPayments;
		}

		public void setGetStudentPayments(com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPayments getStudentPayments) {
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.getStudentPaymentsResponse)result;
	}
	

		
}