package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.IgetCESBFlags_WSD_PortType.getCESBFlags.
 */
@ManagedBean(name = "GetCESBFlags")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCESBFlags_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8912069259567456256L;

	/**
	 * Default constructor
	 */
	public GetCESBFlags_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.IgetCESBFlags_WSD_PortType.class, // port type proxy class
			"getCESBFlags", // method to invoke
			new String[] { "getCESBFlags", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlags.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCESBFlags_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCESBFlags_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlagsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4218379461531249664L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlags getCESBFlags  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlags() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlags getGetCESBFlags() {
			return getCESBFlags;
		}

		public void setGetCESBFlags(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlags getCESBFlags) {
			this.getCESBFlags = getCESBFlags;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlagsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getcesbflags_wsd.getCESBFlagsResponse)result;
	}
	

		
}