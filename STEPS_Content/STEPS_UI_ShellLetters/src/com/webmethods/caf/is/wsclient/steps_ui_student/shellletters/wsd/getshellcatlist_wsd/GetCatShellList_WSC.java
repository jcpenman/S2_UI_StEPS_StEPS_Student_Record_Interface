package com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.IgetShellCatList_WSD_PortType.getCatShellLIst.
 */
@ManagedBean(name = "GetCatShellList")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCatShellList_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 120527092729736192L;

	/**
	 * Default constructor
	 */
	public GetCatShellList_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.IgetShellCatList_WSD_PortType.class, // port type proxy class
			"getCatShellLIst", // method to invoke
			new String[] { "getCatShellLIst", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIst.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getShellCatList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getShellCatList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIstResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 732494507621449728L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIst getCatShellLIst  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIst() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIst getGetCatShellLIst() {
			return getCatShellLIst;
		}

		public void setGetCatShellLIst(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIst getCatShellLIst) {
			this.getCatShellLIst = getCatShellLIst;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIstResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getshellcatlist_wsd.getCatShellLIstResponse)result;
	}
	

		
}