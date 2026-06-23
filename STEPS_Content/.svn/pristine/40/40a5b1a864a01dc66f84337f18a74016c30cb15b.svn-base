package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.IgetAwarded_WSD_PortType.getAwarded.
 */
@ManagedBean(name = "GetAwarded")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetAwarded_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2292263007623882752L;

	/**
	 * Default constructor
	 */
	public GetAwarded_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.IgetAwarded_WSD_PortType.class, // port type proxy class
			"getAwarded", // method to invoke
			new String[] { "getAwarded", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwarded.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAwarded_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAwarded_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwardedResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 837306215625975808L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwarded getAwarded  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwarded() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwarded getGetAwarded() {
			return getAwarded;
		}

		public void setGetAwarded(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwarded getAwarded) {
			this.getAwarded = getAwarded;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwardedResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.getAwardedResponse)result;
	}
	

		
}