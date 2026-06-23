package com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.IdeleteFile_WSD_PortType.deleteFile.
 */
@ManagedBean(name = "DeleteFile")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class DeleteFile_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 633010139951501312L;

	/**
	 * Default constructor
	 */
	public DeleteFile_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.IdeleteFile_WSD_PortType.class, // port type proxy class
			"deleteFile", // method to invoke
			new String[] { "deleteFile", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFile.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteFile_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteFile_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFileResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 219478171138619392L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFile deleteFile  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFile() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFile getDeleteFile() {
			return deleteFile;
		}

		public void setDeleteFile(com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFile deleteFile) {
			this.deleteFile = deleteFile;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFileResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.deletefile_wsd.deleteFileResponse)result;
	}
	

		
}