package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.IgetBenefactorIncomeInfo_WSD_PortType.getBenefactorIncomeInfo.
 */
@ManagedBean(name = "GetBenefactorIncomeInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetBenefactorIncomeInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5020150378381611008L;

	/**
	 * Default constructor
	 */
	public GetBenefactorIncomeInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.IgetBenefactorIncomeInfo_WSD_PortType.class, // port type proxy class
			"getBenefactorIncomeInfo", // method to invoke
			new String[] { "getBenefactorIncomeInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBenefactorIncomeInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBenefactorIncomeInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4350880050328120320L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfo getBenefactorIncomeInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfo getGetBenefactorIncomeInfo() {
			return getBenefactorIncomeInfo;
		}

		public void setGetBenefactorIncomeInfo(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfo getBenefactorIncomeInfo) {
			this.getBenefactorIncomeInfo = getBenefactorIncomeInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.getBenefactorIncomeInfoResponse)result;
	}
	

		
}