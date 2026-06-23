package com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd;


import java.io.Serializable;

/**
 * Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.createPreviousStudyReport.
 */
public class CreatePreviousStudyReport_WSC extends com.webmethods.caf.faces.data.ws.wss.WSSContentProvider {

	private static final long serialVersionUID = 2132228799802929152L;
	
	/**
	 * Constructor
	 */
	public CreatePreviousStudyReport_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.class,  // port type proxy class
			"createPreviousStudyReport", // method to invoke
			new String[] { "createPreviousStudyReportInput", } // method parameter names
		);
		
		// init wsclient
		initParams();
		
		
		// parameters bean
		parameters = new Parameters();
			
		// initial result
		result = null;
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters implements Serializable {

		private static final long serialVersionUID = 2188377851321573376L;
		
		public Parameters() {
		}
	
	  
		private com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.CreatePreviousStudyReportInputE createPreviousStudyReportInput  = new  com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.CreatePreviousStudyReportInputE() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.CreatePreviousStudyReportInputE getCreatePreviousStudyReportInput() {
			return createPreviousStudyReportInput;
		}

		public void setCreatePreviousStudyReportInput(com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.CreatePreviousStudyReportInputE createPreviousStudyReportInput) {
			this.createPreviousStudyReportInput = createPreviousStudyReportInput;
		}
		
	}
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result bean
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.CreatePreviousStudyReportOutputE getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.previousstudyreport.wsd.createpreviousstudyreport_wsd.STEPS_UI_StudentPreviousStudyReportWSDCreatePreviousStudyReport_WSDStub.CreatePreviousStudyReportOutputE)result;
	}
	
	
}