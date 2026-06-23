package com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.IupdateAwardStatus_WSD_PortType.updateAwardStatus.
 */
@ManagedBean(name = "UpdateAwardStatus")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateAwardStatus_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8885134758058524672L;

	/**
	 * Default constructor
	 */
	public UpdateAwardStatus_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.IupdateAwardStatus_WSD_PortType.class, // port type proxy class
			"updateAwardStatus", // method to invoke
			new String[] { "updateAwardStatus", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateAwardStatus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateAwardStatus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6014490737767598080L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatus updateAwardStatus  = new  com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatus() ;

		public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatus getUpdateAwardStatus() {
			return updateAwardStatus;
		}

		public void setUpdateAwardStatus(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatus updateAwardStatus) {
			this.updateAwardStatus = updateAwardStatus;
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
	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatusResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatusResponse)result;
	}
	

		
}