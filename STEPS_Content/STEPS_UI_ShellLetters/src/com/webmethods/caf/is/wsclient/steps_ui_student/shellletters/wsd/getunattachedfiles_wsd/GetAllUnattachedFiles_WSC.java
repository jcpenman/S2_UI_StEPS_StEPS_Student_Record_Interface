package com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.IgetUnattachedFiles_WSD_PortType.getAllUnattachedFiles.
 */
@ManagedBean(name = "GetAllUnattachedFiles")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetAllUnattachedFiles_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7749100327098839040L;

	/**
	 * Default constructor
	 */
	public GetAllUnattachedFiles_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.IgetUnattachedFiles_WSD_PortType.class, // port type proxy class
			"getAllUnattachedFiles", // method to invoke
			new String[] { "getAllUnattachedFiles", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFiles.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getUnattachedFiles_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getUnattachedFiles_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFilesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5468489693620579328L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFiles getAllUnattachedFiles  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFiles() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFiles getGetAllUnattachedFiles() {
			return getAllUnattachedFiles;
		}

		public void setGetAllUnattachedFiles(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFiles getAllUnattachedFiles) {
			this.getAllUnattachedFiles = getAllUnattachedFiles;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFilesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.getAllUnattachedFilesResponse)result;
	}
	

		
}