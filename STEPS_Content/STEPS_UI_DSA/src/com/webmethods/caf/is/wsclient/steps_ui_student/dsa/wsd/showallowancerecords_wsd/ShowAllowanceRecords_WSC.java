package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.IshowAllowanceRecords_WSD_PortType.showAllowanceRecords.
 */
@ManagedBean(name = "ShowAllowanceRecords")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ShowAllowanceRecords_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 225395732814332928L;

	/**
	 * Default constructor
	 */
	public ShowAllowanceRecords_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.IshowAllowanceRecords_WSD_PortType.class, // port type proxy class
			"showAllowanceRecords", // method to invoke
			new String[] { "showAllowanceRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:showAllowanceRecords_WSD.wsdl");
		setMapUrls(new String[] { "classpath:showAllowanceRecords_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8638353177286904832L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecord showAllowanceRecord  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecord() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecord getShowAllowanceRecord() {
			return showAllowanceRecord;
		}

		public void setShowAllowanceRecord(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecord showAllowanceRecord) {
			this.showAllowanceRecord = showAllowanceRecord;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecordResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.showAllowanceRecordResponse)result;
	}
	

		
}