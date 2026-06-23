package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.IsetCESBFlags_WSD_PortType.setCESBFlags.
 */
@ManagedBean(name = "SetCESBFlags")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetCESBFlags_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1724369136674765824L;

	/**
	 * Default constructor
	 */
	public SetCESBFlags_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.IsetCESBFlags_WSD_PortType.class, // port type proxy class
			"setCESBFlags", // method to invoke
			new String[] { "setCESBFlags", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlags.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setCESBFlags_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setCESBFlags_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlagsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6530228890398369792L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlags setCESBFlags  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlags() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlags getSetCESBFlags() {
			return setCESBFlags;
		}

		public void setSetCESBFlags(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlags setCESBFlags) {
			this.setCESBFlags = setCESBFlags;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlagsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setcesbflags_wsd.setCESBFlagsResponse)result;
	}
	

		
}