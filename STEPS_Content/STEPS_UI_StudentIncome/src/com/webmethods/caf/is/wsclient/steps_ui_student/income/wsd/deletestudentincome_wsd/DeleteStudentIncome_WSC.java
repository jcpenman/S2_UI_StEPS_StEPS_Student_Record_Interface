package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.IdeleteStudentIncome_WSD_PortType.deleteStudentIncome.
 */
@ManagedBean(name = "DeleteStudentIncome")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class DeleteStudentIncome_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8325924549689803776L;

	/**
	 * Default constructor
	 */
	public DeleteStudentIncome_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.IdeleteStudentIncome_WSD_PortType.class, // port type proxy class
			"deleteStudentIncome", // method to invoke
			new String[] { "deleteStudentIncome", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncome.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteStudentIncome_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteStudentIncome_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncomeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4589495869954653184L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncome deleteStudentIncome  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncome() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncome getDeleteStudentIncome() {
			return deleteStudentIncome;
		}

		public void setDeleteStudentIncome(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncome deleteStudentIncome) {
			this.deleteStudentIncome = deleteStudentIncome;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncomeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.deletestudentincome_wsd.deleteStudentIncomeResponse)result;
	}
	

		
}