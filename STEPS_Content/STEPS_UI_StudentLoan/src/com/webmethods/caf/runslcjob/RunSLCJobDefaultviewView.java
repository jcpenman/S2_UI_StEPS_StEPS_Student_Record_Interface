/**
 * 
 */
package com.webmethods.caf.runslcjob;

/**
 * @author Paddy
 *
 */

public class RunSLCJobDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.runslcjob.RunSLCJob runSLCJob = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob_WSC triggerSLCJob = null;
	private static final String[][] TRIGGERSLCJOB_PROPERTY_BINDINGS = new String[][] {
		{"#{triggerSLCJob.authCredentials.requiresAuth}", "true"},
		{"#{triggerSLCJob.autoRefresh}", "false"},
		{"#{triggerSLCJob.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:TriggerSLCJob_WSD"},
		{"#{triggerSLCJob.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{triggerSLCJob.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.runslcjob.RunSLCJob getRunSLCJob()  {
		if (runSLCJob == null) {
		    runSLCJob = (com.webmethods.caf.runslcjob.RunSLCJob)resolveExpression("#{RunSLCJob}");
		}
		return runSLCJob;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob_WSC getTriggerSLCJob()  {
		if (triggerSLCJob == null) {
		    triggerSLCJob = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerslcjob_wsd.TriggerSLCJob_WSC)resolveExpression("#{TriggerSLCJob}");
		}
	
	    resolveDataBinding(TRIGGERSLCJOB_PROPERTY_BINDINGS, triggerSLCJob, "triggerSLCJob", false, false);
		return triggerSLCJob;
	}

	public String triggerSLCJob() {
	    this.getTriggerSLCJob().refresh();
	    
		return OUTCOME_OK;
	}


}