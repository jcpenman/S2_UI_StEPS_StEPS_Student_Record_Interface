/**
 * 
 */
package com.webmethods.caf.income;

/**
 * @author SAAS02
 *
 */

public class IncomeDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.income.Income income = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbenoneincome_wsd.GetBenOneIncome_WSC getBenOneIncome = null;
	private com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.GetBenTwoIncome_WSC getBenTwoIncome = null;
	private static final String[][] GETBENONEINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenOneIncome.authCredentials.requiresAuth}", "true"},
		{"#{getBenOneIncome.autoRefresh}", "false"},
		{"#{getBenOneIncome.parameters.getBenOneIncome.stud_session_id}", "#{IncomeDefaultviewView.stud_session_id}"},
		{"#{getBenOneIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Income.WSD:getBenOneIncome_WSD"},
		{"#{getBenOneIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenOneIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETBENTWOINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenTwoIncome.authCredentials.requiresAuth}", "true"},
		{"#{getBenTwoIncome.autoRefresh}", "false"},
		{"#{getBenTwoIncome.parameters.getBenTwoIncome.stud_session_id}", "#{IncomeDefaultviewView.stud_session_id}"},
		{"#{getBenTwoIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Income.WSD:getBenTwoIncome_WSD"},
		{"#{getBenTwoIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenTwoIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.income.Income getIncome()  {
		if (income == null) {
		    income = (com.webmethods.caf.income.Income)resolveExpression("#{Income}");
		}
		return income;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id)  {
		this.stud_session_id = stud_session_id;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbenoneincome_wsd.GetBenOneIncome_WSC getGetBenOneIncome()  {
		if (getBenOneIncome == null) {
		    getBenOneIncome = (com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbenoneincome_wsd.GetBenOneIncome_WSC)resolveExpression("#{GetBenOneIncome}");
		}
	
	    resolveDataBinding(GETBENONEINCOME_PROPERTY_BINDINGS, getBenOneIncome, "getBenOneIncome", false, false);
		return getBenOneIncome;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.GetBenTwoIncome_WSC getGetBenTwoIncome()  {
		if (getBenTwoIncome == null) {
		    getBenTwoIncome = (com.webmethods.caf.is.wsclient.grass_ui.income.wsd.getbentwoincome_wsd.GetBenTwoIncome_WSC)resolveExpression("#{GetBenTwoIncome}");
		}
	
	    resolveDataBinding(GETBENTWOINCOME_PROPERTY_BINDINGS, getBenTwoIncome, "getBenTwoIncome", false, false);
		return getBenTwoIncome;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetBenOneIncome().refresh();
		this.getGetBenTwoIncome().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_session_id(this.getIncome().getStud_session_id());
			}
		catch (Exception e) {
			log(e);
		}
	}
	
}