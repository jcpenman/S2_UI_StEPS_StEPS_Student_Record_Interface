package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.IgetDefaultDisabilities_WSD_PortType.getDefaultDisabilities.
 */
@ManagedBean(name = "GetDefaultDisabilities")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetDefaultDisabilities_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2015702643234634752L;

	/**
	 * Default constructor
	 */
	public GetDefaultDisabilities_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.IgetDefaultDisabilities_WSD_PortType.class, // port type proxy class
			"getDefaultDisabilities", // method to invoke
			new String[] { "getDefaultDisabilities", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.getDefaultDisabilities.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDefaultDisabilities_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDefaultDisabilities_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5627817477774645248L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.getDefaultDisabilities getDefaultDisabilities  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.getDefaultDisabilities() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.getDefaultDisabilities getGetDefaultDisabilities() {
			return getDefaultDisabilities;
		}

		public void setGetDefaultDisabilities(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.getDefaultDisabilities getDefaultDisabilities) {
			this.getDefaultDisabilities = getDefaultDisabilities;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.DisabilityMap[] getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.DisabilityMap[])result;
	}
	

		
}