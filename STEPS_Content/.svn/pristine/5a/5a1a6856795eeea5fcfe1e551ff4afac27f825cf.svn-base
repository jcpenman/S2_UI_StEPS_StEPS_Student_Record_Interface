package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.IvalidatePersonalDetails_WSD_PortType.validatePersonalDetails.
 */
@ManagedBean(name = "ValidatePersonalDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class PerDets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5866397254029366272L;

	/**
	 * Default constructor
	 */
	public PerDets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.IvalidatePersonalDetails_WSD_PortType.class, // port type proxy class
			"validatePersonalDetails", // method to invoke
			new String[] { "validatePersonalDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validatePersonalDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validatePersonalDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8089546546616391680L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetails validatePersonalDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetails getValidatePersonalDetails() {
			return validatePersonalDetails;
		}

		public void setValidatePersonalDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetails validatePersonalDetails) {
			this.validatePersonalDetails = validatePersonalDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.validatePersonalDetailsResponse)result;
	}
	

		
}