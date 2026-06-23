package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.IgetRWAMLOA_WSD_PortType.getRWAMLOA.
 */
@ManagedBean(name = "GetRWAMLOA")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetRWAMLOA_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2341249971353993216L;

	/**
	 * Default constructor
	 */
	public GetRWAMLOA_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.IgetRWAMLOA_WSD_PortType.class, // port type proxy class
			"getRWAMLOA", // method to invoke
			new String[] { "getRWAMLOA", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOA.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getRWAMLOA_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getRWAMLOA_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOAResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4661332683401719808L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOA getRWAMLOA  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOA() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOA getGetRWAMLOA() {
			return getRWAMLOA;
		}

		public void setGetRWAMLOA(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOA getRWAMLOA) {
			this.getRWAMLOA = getRWAMLOA;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOAResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getrwamloa_wsd.getRWAMLOAResponse)result;
	}
	

		
}