package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.IinsertBenefactor_WSD_PortType.insertBenefactor.
 */
@ManagedBean(name = "InsertBenefactor")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertBenefactor_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1882636575622415360L;

	/**
	 * Default constructor
	 */
	public InsertBenefactor_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.IinsertBenefactor_WSD_PortType.class, // port type proxy class
			"insertBenefactor", // method to invoke
			new String[] { "insertBenefactor", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactor.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertBenefactor_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertBenefactor_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactorResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3251126573371879424L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactor insertBenefactor  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactor() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactor getInsertBenefactor() {
			return insertBenefactor;
		}

		public void setInsertBenefactor(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactor insertBenefactor) {
			this.insertBenefactor = insertBenefactor;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactorResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.insertbenefactor_wsd.insertBenefactorResponse)result;
	}
	

		
}