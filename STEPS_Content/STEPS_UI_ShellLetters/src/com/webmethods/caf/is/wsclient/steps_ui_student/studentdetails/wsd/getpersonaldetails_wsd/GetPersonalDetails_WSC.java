package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.IgetPersonalDetails_WSD_PortType.getPersonalDetails.
 */
@ManagedBean(name = "GetPersonalDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetPersonalDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6188835816214873088L;

	/**
	 * Default constructor
	 */
	public GetPersonalDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.IgetPersonalDetails_WSD_PortType.class, // port type proxy class
			"getPersonalDetails", // method to invoke
			new String[] { "getPersonalDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPersonalDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getPersonalDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5259943665366580224L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetails getPersonalDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetails getGetPersonalDetails() {
			return getPersonalDetails;
		}

		public void setGetPersonalDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetails getPersonalDetails) {
			this.getPersonalDetails = getPersonalDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getpersonaldetails_wsd.getPersonalDetailsResponse)result;
	}
	

		
}