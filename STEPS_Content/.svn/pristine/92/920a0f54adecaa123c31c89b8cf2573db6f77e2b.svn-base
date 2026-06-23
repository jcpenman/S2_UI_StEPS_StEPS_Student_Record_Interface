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
@ManagedBean(name = "IncomeType")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class IncomeType extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String studIncomeId;
	private String studSessionId;
	private String incomeType;
	private String incomeTypeDescription;
	private String amount;
	private String lastUpdatedBy;
	private String lastUpdatedOn;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setStudIncomeId("");
    	this.setStudSessionId("");
    	this.setIncomeType("");
    	this.setIncomeTypeDescription("");
    	this.setAmount("0.00");
    	this.setLastUpdatedBy("");
    	this.setLastUpdatedOn("");
    }

	/**
	 * @return the studIncomeId
	 */
	public String getStudIncomeId() {
		return studIncomeId;
	}

	/**
	 * @param studIncomeId the studIncomeId to set
	 */
	public void setStudIncomeId(String studIncomeId) {
		this.studIncomeId = studIncomeId;
	}

	/**
	 * @return the studSessionId
	 */
	public String getStudSessionId() {
		return studSessionId;
	}

	/**
	 * @param studSessionId the studSessionId to set
	 */
	public void setStudSessionId(String studSessionId) {
		this.studSessionId = studSessionId;
	}

	/**
	 * @return the incomeType
	 */
	public String getIncomeType() {
		return incomeType;
	}

	/**
	 * @param incomeType the incomeType to set
	 */
	public void setIncomeType(String incomeType) {
		this.incomeType = incomeType;
	}

	/**
	 * @return the incomeTypeDescription
	 */
	public String getIncomeTypeDescription() {
		return incomeTypeDescription;
	}

	/**
	 * @param incomeTypeDescription the incomeTypeDescription to set
	 */
	public void setIncomeTypeDescription(String incomeTypeDescription) {
		this.incomeTypeDescription = incomeTypeDescription;
	}

	/**
	 * @return the amount
	 */
	public String getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}

	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	/**
	 * @return the lastUpdatedOn
	 */
	public String getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	/**
	 * @param lastUpdatedOn the lastUpdatedOn to set
	 */
	public void setLastUpdatedOn(String lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	};
}