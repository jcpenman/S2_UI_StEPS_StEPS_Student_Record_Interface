package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.IsetAwarded_WSD_PortType.setAwarded.
 */
@ManagedBean(name = "SetAwarded")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetAwarded_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5332249397383337984L;

	/**
	 * Default constructor
	 */
	public SetAwarded_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.IsetAwarded_WSD_PortType.class, // port type proxy class
			"setAwarded", // method to invoke
			new String[] { "setAwarded", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwarded.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setAwarded_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setAwarded_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwardedResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2913213695515629568L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwarded setAwarded  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwarded() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwarded getSetAwarded() {
			return setAwarded;
		}

		public void setSetAwarded(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwarded setAwarded) {
			this.setAwarded = setAwarded;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwardedResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.setAwardedResponse)result;
	}
	

		
}