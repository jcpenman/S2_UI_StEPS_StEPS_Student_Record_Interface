package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.ISTEPS_UI_Student_SuppGrants_FlowPortType.setSAG.
 */
@ManagedBean(name = "SetSAG")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetSAG extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1010828264219645952L;

	/**
	 * Default constructor
	 */
	public SetSAG() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.ISTEPS_UI_Student_SuppGrants_FlowPortType.class, // port type proxy class
			"setSAG", // method to invoke
			new String[] { "summerAccomGrant",  "stud_session_id_in",  "employee_in",  "error_boolean___Holder",  "error_text___Holder", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.__SAG.class,  java.lang.String.class,  java.lang.String.class,  electric.util.holder.java.lang.StringInOut.class,  electric.util.holder.java.lang.StringInOut.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setSAG.wsdl");
		setMapUrls(new String[] { "classpath:STEPS_UI_Student_SuppGrants_FlowService.map", });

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

		private static final long serialVersionUID = 1168010099245596672L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.__SAG summerAccomGrant  = new  com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.__SAG() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.__SAG getSummerAccomGrant() {
			return summerAccomGrant;
		}

		public void setSummerAccomGrant(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.setsag.__SAG summerAccomGrant) {
			this.summerAccomGrant = summerAccomGrant;
		} 	
	
		private java.lang.String stud_session_id_in ;

		public java.lang.String getStud_session_id_in() {
			return stud_session_id_in;
		}

		public void setStud_session_id_in(java.lang.String stud_session_id_in) {
			this.stud_session_id_in = stud_session_id_in;
		} 	
	
		private java.lang.String employee_in ;

		public java.lang.String getEmployee_in() {
			return employee_in;
		}

		public void setEmployee_in(java.lang.String employee_in) {
			this.employee_in = employee_in;
		} 	
	
		public java.lang.String getError_boolean() {
			return (java.lang.String)getValue("error_boolean"); // unwrapped holder value
		}

		public void setError_boolean(java.lang.String error_boolean) {
			setValue("error_boolean", error_boolean); // unwrapped holder value
		}
			
	
		public java.lang.String getError_text() {
			return (java.lang.String)getValue("error_text"); // unwrapped holder value
		}

		public void setError_text(java.lang.String error_text) {
			setValue("error_text", error_text); // unwrapped holder value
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

		private static final long serialVersionUID = 9159789738412299264L;

		public Output() {
		}
	
	  
		public java.lang.String getError_boolean() {
			return (java.lang.String)getValue("error_boolean");
		}
	  
		public java.lang.String getError_text() {
			return (java.lang.String)getValue("error_text");
		}
		
	}

	/**
	 * Output bean getter
	 */
	public Output getOutput() {
		return (Output)output;
	}
		
}