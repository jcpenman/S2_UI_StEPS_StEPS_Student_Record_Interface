package com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.IgetLatestStudAddress_WSD_PortType.getLatestStudAddress.
 */
@ManagedBean(name = "GetLatestStudAddress")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetLatestStudAddress_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1761108825485248512L;

	/**
	 * Default constructor
	 */
	public GetLatestStudAddress_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.IgetLatestStudAddress_WSD_PortType.class, // port type proxy class
			"getLatestStudAddress", // method to invoke
			new String[] { "getLatestStudAddress", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddress.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLatestStudAddress_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLatestStudAddress_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddressResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1381226443559809024L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddress getLatestStudAddress  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddress() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddress getGetLatestStudAddress() {
			return getLatestStudAddress;
		}

		public void setGetLatestStudAddress(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddress getLatestStudAddress) {
			this.getLatestStudAddress = getLatestStudAddress;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddressResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.getLatestStudAddressResponse)result;
	}
	

		
}