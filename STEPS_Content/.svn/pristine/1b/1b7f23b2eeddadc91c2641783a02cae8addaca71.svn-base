package com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.IsearchBen_WSD_PortType.searchBen.
 */
@ManagedBean(name = "SearchBen")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SearchBen_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8443045672523294720L;

	/**
	 * Default constructor
	 */
	public SearchBen_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.IsearchBen_WSD_PortType.class, // port type proxy class
			"searchBen", // method to invoke
			new String[] { "searchBen", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBen.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:searchBen_WSD.wsdl");
		setMapUrls(new String[] { "classpath:searchBen_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBenResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3236038539614193664L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBen searchBen  = new  com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBen() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBen getSearchBen() {
			return searchBen;
		}

		public void setSearchBen(com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBen searchBen) {
			this.searchBen = searchBen;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBenResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.benefactor.wsd.searchben_wsd.searchBenResponse)result;
	}
	

		
}