/**
 * 
 */
package com.webmethods.caf;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */
@ManagedBean(name = "Steps_ui_coursedetails")
@ApplicationScoped
@DTManagedBean(displayName = "STEPS_UI_CourseDetails", beanType = BeanType.APPLICATION)
public class Steps_ui_coursedetails extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public Steps_ui_coursedetails()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "STEPS_UI_CourseDetails" );
	}
}