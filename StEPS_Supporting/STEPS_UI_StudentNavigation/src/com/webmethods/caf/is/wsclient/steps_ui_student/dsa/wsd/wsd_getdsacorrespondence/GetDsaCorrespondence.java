package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.IWSD_getDSACorrespondence_PortType.FS_getDSACorrespondence.
 */
@ManagedBean(name = "getDsaCorrespondence")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetDsaCorrespondence extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2713541219249356800L;

	/**
	 * Default constructor
	 */
	public GetDsaCorrespondence() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.IWSD_getDSACorrespondence_PortType.class, // port type proxy class
			"FS_getDSACorrespondence", // method to invoke
			new String[] { "fs_getdsacorrespondanceinput", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:WSD_getDSACorrespondence.wsdl");
		setMapUrls(new String[] { "classpath:WSD_getDSACorrespondence.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4625862806884622336L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceInput fs_getdsacorrespondanceinput  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceInput() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceInput getFs_getdsacorrespondanceinput() {
			return fs_getdsacorrespondanceinput;
		}

		public void setFs_getdsacorrespondanceinput(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceInput fs_getdsacorrespondanceinput) {
			this.fs_getdsacorrespondanceinput = fs_getdsacorrespondanceinput;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.wsd_getdsacorrespondence.FS_getDSACorrespondanceOutput)result;
	}
	

		
}