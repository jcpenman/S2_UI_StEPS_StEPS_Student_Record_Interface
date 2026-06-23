package com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.IregisterStud_WSD_PortType.registerStud.
 */
@ManagedBean(name = "RegisterStud")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class RegStud_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 970922008515391488L;

	/**
	 * Default constructor
	 */
	public RegStud_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.IregisterStud_WSD_PortType.class, // port type proxy class
			"registerStud", // method to invoke
			new String[] { "createsessionrecord", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:registerStud_WSD.wsdl");
		setMapUrls(new String[] { "classpath:registerStud_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3345383857898522624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecord createsessionrecord  = new  com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecord() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecord getCreatesessionrecord() {
			return createsessionrecord;
		}

		public void setCreatesessionrecord(com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecord createsessionrecord) {
			this.createsessionrecord = createsessionrecord;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecordResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.createsessionrecordResponse)result;
	}
	

		
}