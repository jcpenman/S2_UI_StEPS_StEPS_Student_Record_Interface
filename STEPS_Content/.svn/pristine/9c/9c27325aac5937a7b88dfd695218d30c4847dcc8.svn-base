package com.webmethods.caf.generateawardletters;

/**
 * @author Paddy
 *
 */

public class GenerateAwardLettersDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.generateawardletters.GenerateAwardLetters generateAwardLetters = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.GenerateAwardLetters_WSC generateAwardLettersWrapper = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GENERATEAWARDLETTERSWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{generateAwardLettersWrapper.authCredentials.requiresAuth}", "true"},
		{"#{generateAwardLettersWrapper.autoRefresh}", "false"},
		{"#{generateAwardLettersWrapper.socketTimeout}", "300000"},
		{"#{generateAwardLettersWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:generateAwardLettersWrapper_WSD"},
		{"#{generateAwardLettersWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{generateAwardLettersWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.generateawardletters.GenerateAwardLetters getGenerateAwardLetters()  {
		if (generateAwardLetters == null) {
		    generateAwardLetters = (com.webmethods.caf.generateawardletters.GenerateAwardLetters)resolveExpression("#{GenerateAwardLetters}");
		}
		return generateAwardLetters;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.GenerateAwardLetters_WSC getGenerateAwardLettersWrapper()  {
		if (generateAwardLettersWrapper == null) {
		    generateAwardLettersWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.generateawardletterswrapper_wsd.GenerateAwardLetters_WSC)resolveExpression("#{GenerateAwardLettersWrapper}");
		}
	
	    resolveDataBinding(GENERATEAWARDLETTERSWRAPPER_PROPERTY_BINDINGS, generateAwardLettersWrapper, "generateAwardLettersWrapper", false, false);
		return generateAwardLettersWrapper;
	}

	public String runAwardLettersJob() {
	    this.getGenerateAwardLettersWrapper().refresh();
	    
		return null;
	}
	
}