package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.IgetAllowanceSummary_WSD_PortType.getAllowanceSummary.
 */
@ManagedBean(name = "GetAllowanceSummary")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetAllowanceSummary_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3948936810983469056L;

	/**
	 * Default constructor
	 */
	public GetAllowanceSummary_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.IgetAllowanceSummary_WSD_PortType.class, // port type proxy class
			"getAllowanceSummary", // method to invoke
			new String[] { "getAllowanceSummary", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummary.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAllowanceSummary_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAllowanceSummary_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummaryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8839395283231451136L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummary getAllowanceSummary  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummary() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummary getGetAllowanceSummary() {
			return getAllowanceSummary;
		}

		public void setGetAllowanceSummary(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummary getAllowanceSummary) {
			this.getAllowanceSummary = getAllowanceSummary;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummaryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.getAllowanceSummaryResponse)result;
	}
	

		
}