package com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.IgetSummaryInfo_WSD_PortType.getSummaryInfo.
 */
@ManagedBean(name = "GetSummaryInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetSummaryInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 448080851028545536L;

	/**
	 * Default constructor
	 */
	public GetSummaryInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.IgetSummaryInfo_WSD_PortType.class, // port type proxy class
			"getSummaryInfo", // method to invoke
			new String[] { "getSummaryInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSummaryInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSummaryInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3905770135669611520L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfo getSummaryInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfo getGetSummaryInfo() {
			return getSummaryInfo;
		}

		public void setGetSummaryInfo(com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfo getSummaryInfo) {
			this.getSummaryInfo = getSummaryInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.getSummaryInfoResponse)result;
	}
	

		
}