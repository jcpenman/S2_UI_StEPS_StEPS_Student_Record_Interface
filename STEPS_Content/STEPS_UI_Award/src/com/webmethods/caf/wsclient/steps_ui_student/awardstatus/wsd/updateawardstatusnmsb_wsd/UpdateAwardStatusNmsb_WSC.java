package com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.IupdateAwardStatusNmsb_WSD_PortType.updateAwardStatusNmsb.
 */
@ManagedBean(name = "UpdateAwardStatusNmsb")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateAwardStatusNmsb_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8210162999504505856L;

	/**
	 * Default constructor
	 */
	public UpdateAwardStatusNmsb_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.IupdateAwardStatusNmsb_WSD_PortType.class, // port type proxy class
			"updateAwardStatusNmsb", // method to invoke
			new String[] { "updateAwardStatusNmsb", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsb.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateAwardStatusNmsb_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateAwardStatusNmsb_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsbResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 971705148187021312L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsb updateAwardStatusNmsb  = new  com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsb() ;

		public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsb getUpdateAwardStatusNmsb() {
			return updateAwardStatusNmsb;
		}

		public void setUpdateAwardStatusNmsb(com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsb updateAwardStatusNmsb) {
			this.updateAwardStatusNmsb = updateAwardStatusNmsb;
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
	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsbResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsbResponse)result;
	}
	

		
}