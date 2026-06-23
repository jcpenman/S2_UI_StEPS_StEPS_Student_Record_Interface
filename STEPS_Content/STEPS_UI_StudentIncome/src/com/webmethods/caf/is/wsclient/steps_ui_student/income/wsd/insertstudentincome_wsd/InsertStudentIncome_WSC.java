package com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.IinsertStudentIncome_WSD_PortType.insertStudentIncome.
 */
@ManagedBean(name = "InsertStudentIncome")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertStudentIncome_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8324758690631009280L;

	/**
	 * Default constructor
	 */
	public InsertStudentIncome_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.IinsertStudentIncome_WSD_PortType.class, // port type proxy class
			"insertStudentIncome", // method to invoke
			new String[] { "insertStudentIncome", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncome.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertStudentIncome_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertStudentIncome_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncomeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3628469704086240256L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncome insertStudentIncome  = new  com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncome() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncome getInsertStudentIncome() {
			return insertStudentIncome;
		}

		public void setInsertStudentIncome(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncome insertStudentIncome) {
			this.insertStudentIncome = insertStudentIncome;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncomeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertstudentincome_wsd.insertStudentIncomeResponse)result;
	}
	

		
}