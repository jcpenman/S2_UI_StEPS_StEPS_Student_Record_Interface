package com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.IgetCourseChangeCrseDD_WSD_PortType.getCourseChangeCrseDD.
 */
@ManagedBean(name = "GetCourseChangeCrseDD")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCCCrseDD_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4364387393909421056L;

	/**
	 * Default constructor
	 */
	public GetCCCrseDD_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.IgetCourseChangeCrseDD_WSD_PortType.class, // port type proxy class
			"getCourseChangeCrseDD", // method to invoke
			new String[] { "getCourseChangeCrseDD", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDD.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseChangeCrseDD_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseChangeCrseDD_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDDResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4837770550407462912L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDD getCourseChangeCrseDD  = new  com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDD() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDD getGetCourseChangeCrseDD() {
			return getCourseChangeCrseDD;
		}

		public void setGetCourseChangeCrseDD(com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDD getCourseChangeCrseDD) {
			this.getCourseChangeCrseDD = getCourseChangeCrseDD;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDDResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.getcoursechangecrsedd_wsd.getCourseChangeCrseDDResponse)result;
	}
	

		
}