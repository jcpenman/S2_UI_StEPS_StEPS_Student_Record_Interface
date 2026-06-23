package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.IvalidateIncomeFlags_WSD_PortType.validateIncomeFlags.
 */
@ManagedBean(name = "ValidateIncomeFlags")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ValidateIncomeFlags_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8622585801550573568L;

	/**
	 * Default constructor
	 */
	public ValidateIncomeFlags_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.IvalidateIncomeFlags_WSD_PortType.class, // port type proxy class
			"validateIncomeFlags", // method to invoke
			new String[] { "validateIncomeFlags", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlags.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateIncomeFlags_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateIncomeFlags_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlagsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2979236532232890368L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlags validateIncomeFlags  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlags() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlags getValidateIncomeFlags() {
			return validateIncomeFlags;
		}

		public void setValidateIncomeFlags(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlags validateIncomeFlags) {
			this.validateIncomeFlags = validateIncomeFlags;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlagsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validateincomeflags_wsd.validateIncomeFlagsResponse)result;
	}
	

		
}