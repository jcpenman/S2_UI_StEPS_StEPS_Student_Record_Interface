/**
 * 
 */
package caf.war.STEPS_UI_Recoveries.recoveries;

/**
 * @author BSU-Dev
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Recoveries")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Recoveries", beanType = BeanType.PORTLET)
public class Recoveries  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient caf.war.STEPS_UI_Recoveries.Steps_ui_recoveries steps_ui_recoveries = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Recoveries() {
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

	public caf.war.STEPS_UI_Recoveries.Steps_ui_recoveries getSteps_ui_recoveries()  {
		if (steps_ui_recoveries == null) {
		    steps_ui_recoveries = (caf.war.STEPS_UI_Recoveries.Steps_ui_recoveries)resolveExpression("#{Steps_ui_recoveries}");
		}
		return steps_ui_recoveries;
	}
}