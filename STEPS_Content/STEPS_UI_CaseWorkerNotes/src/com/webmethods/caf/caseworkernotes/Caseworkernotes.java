/**
 * 
 */
package com.webmethods.caf.caseworkernotes;

/**
 * @author John
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Caseworkernotes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "caseworkernotes", beanType = BeanType.PORTLET)
public class Caseworkernotes  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_caseworkernotes steps_ui_caseworkernotes = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_ref_no", "editMode"
	};
	private static final String[][] ADDSTUDENTMESSAGE_PROPERTY_BINDINGS = new String[][] {
		{"#{AddStudentMessage.authCredentials.authenticationMethod}", "1"},
		{"#{AddStudentMessage.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] GETSTUDENTMESSAGE_PROPERTY_BINDINGS = new String[][] {
		{"#{GetStudentMessage.authCredentials.authenticationMethod}", "1"},
		{"#{GetStudentMessage.authCredentials.requiresAuth}", "true"},
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Caseworkernotes() {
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

	public com.webmethods.caf.Steps_ui_caseworkernotes getSteps_ui_caseworkernotes()  {
		if (steps_ui_caseworkernotes == null) {
		    steps_ui_caseworkernotes = (com.webmethods.caf.Steps_ui_caseworkernotes)resolveExpression("#{Steps_ui_caseworkernotes}");
		}
		return steps_ui_caseworkernotes;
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

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getEditMode() throws Exception {
		return (String) getPreferenceValue("editMode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(String editMode) throws Exception {
		setPreferenceValue("editMode", editMode);
	}
}