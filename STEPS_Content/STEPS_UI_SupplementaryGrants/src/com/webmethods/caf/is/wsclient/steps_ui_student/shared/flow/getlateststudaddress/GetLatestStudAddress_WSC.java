package com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.ISTEPS_UI_Student_Shared_FlowPortType.getLatestStudAddress.
 */
@ManagedBean(name = "GetLatestStudAddress")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetLatestStudAddress_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3103212790286093312L;

	/**
	 * Default constructor
	 */
	public GetLatestStudAddress_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.ISTEPS_UI_Student_Shared_FlowPortType.class, // port type proxy class
			"getLatestStudAddress", // method to invoke
			new String[] { "stud_ref_no_in",  "error_boolean___Holder",  "error_text___Holder", }, // method parameter names
			new Class[] { java.lang.String.class,  electric.util.holder.java.lang.StringOut.class,  electric.util.holder.java.lang.StringOut.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLatestStudAddress.wsdl");
		setMapUrls(new String[] { "classpath:STEPS_UI_Student_Shared_FlowService.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// output bean
		output = new Output();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  extends GlueWSClientContentProvider.ParametersProvider implements java.io.Serializable {

		private static final long serialVersionUID = 4364615524153806848L;

		public Parameters() {
		}
	
		private java.lang.String stud_ref_no_in ;

		public java.lang.String getStud_ref_no_in() {
			return stud_ref_no_in;
		}

		public void setStud_ref_no_in(java.lang.String stud_ref_no_in) {
			this.stud_ref_no_in = stud_ref_no_in;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	

	
	/**
	 * Complex output bean
	 */
	public class Output extends GlueWSClientContentProvider.OutputProvider implements java.io.Serializable {

		private static final long serialVersionUID = 1344066989416817664L;

		public Output() {
		}
	
	  
		public java.lang.String getError_boolean() {
			return (java.lang.String)getValue("error_boolean");
		}
	  
		public java.lang.String getError_text() {
			return (java.lang.String)getValue("error_text");
		}
	  
		public com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.__StudAddress getResult() {
			return (com.webmethods.caf.is.wsclient.steps_ui_student.shared.flow.getlateststudaddress.__StudAddress)getValue("result");
		}
		
	}

	/**
	 * Output bean getter
	 */
	public Output getOutput() {
		return (Output)output;
	}
		
}