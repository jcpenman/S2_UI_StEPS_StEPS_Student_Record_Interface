/**
 * 
 */
package com.webmethods.caf.allunattachedfiles;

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

@ManagedBean(name = "AllUnattachedFiles")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "AllUnattachedFiles", beanType = BeanType.PORTLET)
public class AllUnattachedFiles  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_shellletters steps_ui_shellletters = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public AllUnattachedFiles() {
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

	public com.webmethods.caf.Steps_ui_shellletters getSteps_ui_shellletters()  {
		if (steps_ui_shellletters == null) {
		    steps_ui_shellletters = (com.webmethods.caf.Steps_ui_shellletters)resolveExpression("#{Steps_ui_shellletters}");
		}
		return steps_ui_shellletters;
	}
}