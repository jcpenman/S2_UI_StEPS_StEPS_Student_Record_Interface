/**
 * 
 */
package com.webmethods.caf.studentincome;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */
@ManagedBean(name = "StudentIncomeFlags")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class StudentIncomeFlags extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean studentHEIBursaryConsent;
	private java.lang.Boolean benefactorExempt;
	private java.lang.Boolean ysbOverride;
	private java.lang.Boolean isbOverride;
	private java.lang.Boolean careLeaver;
	private java.lang.Boolean estranged;
	private java.lang.Boolean estrangedEvidence;

	/**
     * This method resets the managed bean fields to default values 
     */
    protected void release() {
    	this.setStudentHEIBursaryConsent(false);
    	this.setBenefactorExempt(false);
    	this.setYsbOverride(false);
    	this.setIsbOverride(false);
    	this.setCareLeaver(false);
    	this.setEstranged(false);
    	this.setEstrangedEvidence(false);
    	
    }

	public java.lang.Boolean getStudentHEIBursaryConsent()  {
		
		return studentHEIBursaryConsent;
	}

	public void setStudentHEIBursaryConsent(java.lang.Boolean studentHEIBursaryConsent)  {
		this.studentHEIBursaryConsent = studentHEIBursaryConsent;
	}

	public java.lang.Boolean getBenefactorExempt()  {
		
		return benefactorExempt;
	}

	public void setBenefactorExempt(java.lang.Boolean benefactorExempt)  {
		this.benefactorExempt = benefactorExempt;
	}

	public java.lang.Boolean getYsbOverride()  {
		
		return ysbOverride;
	}

	public void setYsbOverride(java.lang.Boolean ysbOverride)  {
		this.ysbOverride = ysbOverride;
	}

	public java.lang.Boolean getIsbOverride()  {
		
		return isbOverride;
	}

	public void setIsbOverride(java.lang.Boolean isbOverride)  {
		this.isbOverride = isbOverride;
	}

	public java.lang.Boolean getCareLeaver() {
		return careLeaver;
	}

	public void setCareLeaver(java.lang.Boolean careLeaver) {
		this.careLeaver = careLeaver;
	};
	
	public java.lang.Boolean getEstranged() {
		return estranged;
	}

	public void setEstranged(java.lang.Boolean estranged) {
		this.estranged = estranged;
	}

	public java.lang.Boolean getEstrangedEvidence() {
		return estrangedEvidence;
	}

	public void setEstrangedEvidence(java.lang.Boolean estrangedEvidence) {
		this.estrangedEvidence = estrangedEvidence;
	};	
}