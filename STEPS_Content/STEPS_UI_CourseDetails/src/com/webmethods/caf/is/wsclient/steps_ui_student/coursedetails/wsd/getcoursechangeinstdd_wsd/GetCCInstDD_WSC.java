package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.IgetCourseChangeInstDD_WSD_PortType.getCourseChangeInstDD.
 */
@ManagedBean(name = "GetCourseChangeInstDD")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCCInstDD_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7877693368494539776L;

	/**
	 * Default constructor
	 */
	public GetCCInstDD_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.IgetCourseChangeInstDD_WSD_PortType.class, // port type proxy class
			"getCourseChangeInstDD", // method to invoke
			new String[] { "getCourseChangeInstDD", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDD.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseChangeInstDD_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseChangeInstDD_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDDResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6443686632318284800L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDD getCourseChangeInstDD  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDD() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDD getGetCourseChangeInstDD() {
			return getCourseChangeInstDD;
		}

		public void setGetCourseChangeInstDD(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDD getCourseChangeInstDD) {
			this.getCourseChangeInstDD = getCourseChangeInstDD;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDDResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangeinstdd_wsd.getCourseChangeInstDDResponse)result;
	}
	

		
}