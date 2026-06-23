package com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.IgetShellConfig_WSD_PortType.getShellConfig.
 */
@ManagedBean(name = "GetShellConfig")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetShellConfig_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2146970780896260096L;

	/**
	 * Default constructor
	 */
	public GetShellConfig_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.IgetShellConfig_WSD_PortType.class, // port type proxy class
			"getShellConfig", // method to invoke
			new String[] { "getShellConfig", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfig.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getShellConfig_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getShellConfig_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfigResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4074600610355917824L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfig getShellConfig  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfig() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfig getGetShellConfig() {
			return getShellConfig;
		}

		public void setGetShellConfig(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfig getShellConfig) {
			this.getShellConfig = getShellConfig;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfigResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellconfig_wsd.getShellConfigResponse)result;
	}
	

		
}