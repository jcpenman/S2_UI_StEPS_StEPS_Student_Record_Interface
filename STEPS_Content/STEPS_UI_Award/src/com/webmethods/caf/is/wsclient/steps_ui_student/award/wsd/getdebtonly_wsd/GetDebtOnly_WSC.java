package com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.IgetDebtOnly_WSD_PortType.getDebtOnly.
 */
@ManagedBean(name = "GetDebtOnly")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetDebtOnly_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1956047327040396288L;

	/**
	 * Default constructor
	 */
	public GetDebtOnly_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.IgetDebtOnly_WSD_PortType.class, // port type proxy class
			"getDebtOnly", // method to invoke
			new String[] { "getDebtOnly", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnly.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDebtOnly_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDebtOnly_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnlyResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4572149481358011392L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnly getDebtOnly  = new  com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnly() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnly getGetDebtOnly() {
			return getDebtOnly;
		}

		public void setGetDebtOnly(com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnly getDebtOnly) {
			this.getDebtOnly = getDebtOnly;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnlyResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.getDebtOnlyResponse)result;
	}
	

		
}