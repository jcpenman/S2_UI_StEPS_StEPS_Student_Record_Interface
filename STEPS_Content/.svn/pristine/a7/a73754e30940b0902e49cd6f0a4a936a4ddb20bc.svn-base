package com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.ISTEPS_UI_Student_SuppGrants_FlowPortType.getSAG.
 */
@ManagedBean(name = "GetSAG")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetSAG extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8684471200552673280L;

	/**
	 * Default constructor
	 */
	public GetSAG() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.ISTEPS_UI_Student_SuppGrants_FlowPortType.class, // port type proxy class
			"getSAG", // method to invoke
			new String[] { "stud_session_id_in",  "error_boolean___Holder",  "error_text___Holder", }, // method parameter names
			new Class[] { java.lang.String.class,  electric.util.holder.java.lang.StringOut.class,  electric.util.holder.java.lang.StringOut.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSAG.wsdl");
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

		private static final long serialVersionUID = 7334663102606968832L;

		public Parameters() {
		}
	
		private java.lang.String stud_session_id_in ;

		public java.lang.String getStud_session_id_in() {
			return stud_session_id_in;
		}

		public void setStud_session_id_in(java.lang.String stud_session_id_in) {
			this.stud_session_id_in = stud_session_id_in;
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

		private static final long serialVersionUID = 190287978321452032L;

		public Output() {
		}
	
	  
		public java.lang.String getError_boolean() {
			return (java.lang.String)getValue("error_boolean");
		}
	  
		public java.lang.String getError_text() {
			return (java.lang.String)getValue("error_text");
		}
	  
		public com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.__SAG getResult() {
			return (com.webmethods.caf.is.wsclient.steps_ui_student.suppgrants.flow.getsag.__SAG)getValue("result");
		}
		
	}

	/**
	 * Output bean getter
	 */
	public Output getOutput() {
		return (Output)output;
	}
		
}