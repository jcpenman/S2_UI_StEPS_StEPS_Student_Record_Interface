package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.IsetPersonalDetails_WSD_PortType.setPersonalDetails.
 */
@ManagedBean(name = "SetPersonalDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetPersonalDets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4475584935897326592L;

	/**
	 * Default constructor
	 */
	public SetPersonalDets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.IsetPersonalDetails_WSD_PortType.class, // port type proxy class
			"setPersonalDetails", // method to invoke
			new String[] { "setPersonalDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setPersonalDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setPersonalDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6173606552052544512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetails setPersonalDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetails getSetPersonalDetails() {
			return setPersonalDetails;
		}

		public void setSetPersonalDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetails setPersonalDetails) {
			this.setPersonalDetails = setPersonalDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.setPersonalDetailsResponse)result;
	}
	

		
}