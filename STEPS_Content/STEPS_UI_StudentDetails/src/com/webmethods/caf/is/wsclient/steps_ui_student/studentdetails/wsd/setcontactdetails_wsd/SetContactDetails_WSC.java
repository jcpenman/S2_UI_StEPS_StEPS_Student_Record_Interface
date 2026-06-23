package com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.IsetContactDetails_WSD_PortType.setContactDetails.
 */
public class SetContactDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 664052068241574912L;

	/**
	 * Default constructor
	 */
	public SetContactDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.IsetContactDetails_WSD_PortType.class, // port type proxy class
			"setContactDetails", // method to invoke
			new String[] { "setContactDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setContactDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setContactDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7667877694161447936L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetails setContactDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetails getSetContactDetails() {
			return setContactDetails;
		}

		public void setSetContactDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetails setContactDetails) {
			this.setContactDetails = setContactDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.setContactDetailsResponse)result;
	}
	

		
}