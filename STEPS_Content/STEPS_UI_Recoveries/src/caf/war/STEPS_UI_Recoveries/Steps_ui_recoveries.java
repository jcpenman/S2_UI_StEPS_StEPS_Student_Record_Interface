/**
 * 
 */
package caf.war.STEPS_UI_Recoveries;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-Dev
 *
 */
@ManagedBean(name = "Steps_ui_recoveries")
@ApplicationScoped
@DTManagedBean(displayName = "STEPS_UI_Recoveries", beanType = BeanType.APPLICATION)
public class Steps_ui_recoveries extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public Steps_ui_recoveries()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "STEPS_UI_Recoveries" );
	}
}