package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.IsetBenefactor_WSD_PortType.setBenefactor.
 */
@ManagedBean(name = "SetBenefactor")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetBenefactor_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7770176030388730880L;

	/**
	 * Default constructor
	 */
	public SetBenefactor_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.IsetBenefactor_WSD_PortType.class, // port type proxy class
			"setBenefactor", // method to invoke
			new String[] { "setBenefactor", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactor.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setBenefactor_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setBenefactor_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactorResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7177338045553176576L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactor setBenefactor  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactor() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactor getSetBenefactor() {
			return setBenefactor;
		}

		public void setSetBenefactor(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactor setBenefactor) {
			this.setBenefactor = setBenefactor;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactorResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.setbenefactor_wsd.setBenefactorResponse)result;
	}
	

		
}