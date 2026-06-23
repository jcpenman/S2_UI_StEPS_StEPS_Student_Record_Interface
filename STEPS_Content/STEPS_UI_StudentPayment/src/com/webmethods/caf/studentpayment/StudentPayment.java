/**
 * 
 */
package com.webmethods.caf.studentpayment;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentPayment")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentPayment", beanType = BeanType.PORTLET)
public class StudentPayment  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentpayment steps_ui_studentpayment = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentPayment() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.Steps_ui_studentpayment getSteps_ui_studentpayment()  {
		if (steps_ui_studentpayment == null) {
		    steps_ui_studentpayment = (com.webmethods.caf.Steps_ui_studentpayment)resolveExpression("#{Steps_ui_studentpayment}");
		}
		return steps_ui_studentpayment;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_ref_no() throws Exception {
		return (String) getPreferenceValue("stud_ref_no", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_ref_no(String stud_ref_no) throws Exception {
		setPreferenceValue("stud_ref_no", stud_ref_no);
	}
}