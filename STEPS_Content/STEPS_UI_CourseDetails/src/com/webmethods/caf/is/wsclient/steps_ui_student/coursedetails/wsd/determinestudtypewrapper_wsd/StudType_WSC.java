package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.IdetermineStudTypeWrapper_WSD_PortType.determineStudTypeWrapper.
 */
@ManagedBean(name = "DetermineStudTypeWrapper")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class StudType_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1967450075038733312L;

	/**
	 * Default constructor
	 */
	public StudType_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.IdetermineStudTypeWrapper_WSD_PortType.class, // port type proxy class
			"determineStudTypeWrapper", // method to invoke
			new String[] { "determineStudTypeWrapper", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapper.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:determineStudTypeWrapper_WSD.wsdl");
		setMapUrls(new String[] { "classpath:determineStudTypeWrapper_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapperResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8508710648506560512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapper determineStudTypeWrapper  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapper() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapper getDetermineStudTypeWrapper() {
			return determineStudTypeWrapper;
		}

		public void setDetermineStudTypeWrapper(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapper determineStudTypeWrapper) {
			this.determineStudTypeWrapper = determineStudTypeWrapper;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapperResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.determineStudTypeWrapperResponse)result;
	}
	

		
}