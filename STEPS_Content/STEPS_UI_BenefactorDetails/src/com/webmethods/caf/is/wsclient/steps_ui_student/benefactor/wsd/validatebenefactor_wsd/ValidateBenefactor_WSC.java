package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.IvalidateBenefactor_WSD_PortType.validateBenefactor.
 */
@ManagedBean(name = "ValidateBenefactor")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ValidateBenefactor_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3899908824559129600L;

	/**
	 * Default constructor
	 */
	public ValidateBenefactor_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.IvalidateBenefactor_WSD_PortType.class, // port type proxy class
			"validateBenefactor", // method to invoke
			new String[] { "validateBenefactor", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactor.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateBenefactor_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateBenefactor_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactorResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2182485701548224512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactor validateBenefactor  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactor() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactor getValidateBenefactor() {
			return validateBenefactor;
		}

		public void setValidateBenefactor(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactor validateBenefactor) {
			this.validateBenefactor = validateBenefactor;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactorResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.validatebenefactor_wsd.validateBenefactorResponse)result;
	}
	

		
}