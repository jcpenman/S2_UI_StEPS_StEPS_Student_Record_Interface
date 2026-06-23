package com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.IattachShellEDM_WSD_PortType.attachShellEDM.
 */
@ManagedBean(name = "AttachShellEDM")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AttachShellEDM_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5960371597389811712L;

	/**
	 * Default constructor
	 */
	public AttachShellEDM_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.IattachShellEDM_WSD_PortType.class, // port type proxy class
			"attachShellEDM", // method to invoke
			new String[] { "attachShellEDM", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDM.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:attachShellEDM_WSD.wsdl");
		setMapUrls(new String[] { "classpath:attachShellEDM_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDMResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2865226231733797888L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDM attachShellEDM  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDM() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDM getAttachShellEDM() {
			return attachShellEDM;
		}

		public void setAttachShellEDM(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDM attachShellEDM) {
			this.attachShellEDM = attachShellEDM;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDMResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.attachshelledm_wsd.attachShellEDMResponse)result;
	}
	

		
}