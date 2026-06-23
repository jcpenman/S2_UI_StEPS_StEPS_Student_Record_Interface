package com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.IunattachedFiles_WSD_PortType.unattachedFiles.
 */
@ManagedBean(name = "UnattachedFiles")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UnattachedFiles_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4523856313913954304L;

	/**
	 * Default constructor
	 */
	public UnattachedFiles_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.IunattachedFiles_WSD_PortType.class, // port type proxy class
			"unattachedFiles", // method to invoke
			new String[] { "unattachedFiles", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFiles.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:unattachedFiles_WSD.wsdl");
		setMapUrls(new String[] { "classpath:unattachedFiles_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFilesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6526551292752447488L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFiles unattachedFiles  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFiles() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFiles getUnattachedFiles() {
			return unattachedFiles;
		}

		public void setUnattachedFiles(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFiles unattachedFiles) {
			this.unattachedFiles = unattachedFiles;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFilesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.unattachedfiles_wsd.unattachedFilesResponse)result;
	}
	

		
}