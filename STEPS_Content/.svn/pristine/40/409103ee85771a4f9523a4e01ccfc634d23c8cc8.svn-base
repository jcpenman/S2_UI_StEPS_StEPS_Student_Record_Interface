/**
 * 
 */
package com.webmethods.caf.coursedetails;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is used to contain data relating to a Students SDS Consent for sharing information
 * @author Paddy
 *
 */
@ManagedBean(name = "SkillsDevelopmentScotland")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SkillsDevelopmentScotland extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isSDSShareConsent;
	private Boolean isHEIShareConsent;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setIsSDSShareConsent(false);
    }

	public java.lang.Boolean getIsSDSShareConsent()  {
		
		return isSDSShareConsent;
	}

	public void setIsSDSShareConsent(java.lang.Boolean isSDSShareConsent)  {
		this.isSDSShareConsent = isSDSShareConsent;
	}

	public void setIsHEIShareConsent(Boolean isHEIShareConsent) {
		this.isHEIShareConsent = isHEIShareConsent;
	}

	public Boolean getIsHEIShareConsent()  {
		
		return isHEIShareConsent;
	};
}