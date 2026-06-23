package com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.IupdateEDMImage_WSD_PortType.updateEDMImage.
 */
public class UpdateEDMImage_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4821725226427607040L;

	/**
	 * Default constructor
	 */
	public UpdateEDMImage_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.IupdateEDMImage_WSD_PortType.class, // port type proxy class
			"updateEDMImage", // method to invoke
			new String[] { "updateEDM", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDM.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateEDMImage_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateEDMImage_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDMResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 617564950471004160L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDM updateEDM  = new  com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDM() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDM getUpdateEDM() {
			return updateEDM;
		}

		public void setUpdateEDM(com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDM updateEDM) {
			this.updateEDM = updateEDM;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDMResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.edm.wsd.updateedmimage_wsd.updateEDMResponse)result;
	}
	

		
}