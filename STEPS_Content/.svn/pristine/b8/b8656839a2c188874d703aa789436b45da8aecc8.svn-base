/**
 * 
 */
package com.webmethods.caf.runfeeloanlettersjob;

/**
 * @author Paddy
 *
 */

public class RunFeeLoanLettersJobDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.runfeeloanlettersjob.RunFeeLoanLettersJob runFeeLoanLettersJob = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerfeeloanletters_wsd.GenerateFeeLoanLetters_WSC generateFeeLoanLetters = null;
	private static final String[][] GENERATEFEELOANLETTERS_PROPERTY_BINDINGS = new String[][] {
		{"#{generateFeeLoanLetters.authCredentials.requiresAuth}", "true"},
		{"#{generateFeeLoanLetters.autoRefresh}", "false"},
		{"#{generateFeeLoanLetters.socketTimeout}", "600000"},
		{"#{generateFeeLoanLetters.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:TriggerFeeLoanLetters_WSD"},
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

	public com.webmethods.caf.runfeeloanlettersjob.RunFeeLoanLettersJob getRunFeeLoanLettersJob()  {
		if (runFeeLoanLettersJob == null) {
		    runFeeLoanLettersJob = (com.webmethods.caf.runfeeloanlettersjob.RunFeeLoanLettersJob)resolveExpression("#{RunFeeLoanLettersJob}");
		}
		return runFeeLoanLettersJob;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerfeeloanletters_wsd.GenerateFeeLoanLetters_WSC getGenerateFeeLoanLetters()  {
		if (generateFeeLoanLetters == null) {
		    generateFeeLoanLetters = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.triggerfeeloanletters_wsd.GenerateFeeLoanLetters_WSC)resolveExpression("#{GenerateFeeLoanLetters}");
		}
	
	    resolveDataBinding(GENERATEFEELOANLETTERS_PROPERTY_BINDINGS, generateFeeLoanLetters, "generateFeeLoanLetters", false, false);
		return generateFeeLoanLetters;
	}
	
}