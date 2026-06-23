package com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.IgetTaskTypeCategories_WSD_PortType.getTaskTypeCategories.
 */
public class GetTaskTypeCatForInbox_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4023930261009090560L;

	/**
	 * Default constructor
	 */
	public GetTaskTypeCatForInbox_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.IgetTaskTypeCategories_WSD_PortType.class, // port type proxy class
			"getTaskTypeCategories", // method to invoke
			new String[] { "getCategoriesByTaskType", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTaskTypeCategories_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTaskTypeCategories_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7681718133468992512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType getCategoriesByTaskType  = new  com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType getGetCategoriesByTaskType() {
			return getCategoriesByTaskType;
		}

		public void setGetCategoriesByTaskType(com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType getCategoriesByTaskType) {
			this.getCategoriesByTaskType = getCategoriesByTaskType;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskTypeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskTypeResponse)result;
	}
	

		
}