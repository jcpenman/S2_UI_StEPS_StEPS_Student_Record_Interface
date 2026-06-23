/**
 * 
 */
package com.webmethods.caf.studentincome;

import java.text.NumberFormat;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */
@ManagedBean(name = "StudentIncomeDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class StudentIncomeDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<com.webmethods.caf.studentincome.IncomeType> incomeTypes = null;
	private java.lang.String totalIncomeAmount;
	private com.webmethods.caf.studentincome.IncomeType selectedIncomeType = null;
	private com.webmethods.caf.studentincome.Transaction transaction = null;
	private static final String[][] INCOMETYPES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] UPDATETOTAL_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SELECTEDINCOMETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * This method resets the managed beans fields to default values.
     * It also calls the release methods of any child beans. 
     */
    protected void release() {
    	this.setTotalIncomeAmount("");
    	this.getIncomeTypes().clear();
    	this.getSelectedIncomeType().release();
    	this.getTransaction().release();
    }

	public java.util.ArrayList<com.webmethods.caf.studentincome.IncomeType> getIncomeTypes()  {
		if (incomeTypes == null) {
			incomeTypes = new java.util.ArrayList<com.webmethods.caf.studentincome.IncomeType>();
		}
	
	    resolveDataBinding(INCOMETYPES_PROPERTY_BINDINGS, incomeTypes, "incomeTypes", false, false);
		return incomeTypes;
	}

	public java.lang.String getTotalIncomeAmount()  {
		
		return totalIncomeAmount;
	}

	public void setTotalIncomeAmount(java.lang.String totalIncomeAmount)  {
		this.totalIncomeAmount = totalIncomeAmount;
	}

	public String updateTotal() {
		Double total = 0.00;
	    for(IncomeType it : this.getIncomeTypes()) {
	    	total = total + Double.valueOf(it.getAmount()); 
	    }
	    this.setTotalIncomeAmount(this.formatCurrency(Double.toString(total)));
	    
		return OUTCOME_OK;
	}

	public com.webmethods.caf.studentincome.IncomeType getSelectedIncomeType()  {
		if (selectedIncomeType == null) {
			selectedIncomeType = new com.webmethods.caf.studentincome.IncomeType();
		}
	
	    resolveDataBinding(SELECTEDINCOMETYPE_PROPERTY_BINDINGS, selectedIncomeType, "selectedIncomeType", false, false);
		return selectedIncomeType;
	}

	public void setSelectedIncomeType(com.webmethods.caf.studentincome.IncomeType selectedIncomeType)  {
		this.selectedIncomeType = selectedIncomeType;
	}

	public com.webmethods.caf.studentincome.Transaction getTransaction()  {
		if (transaction == null) {
		    transaction = (com.webmethods.caf.studentincome.Transaction)resolveExpression("#{Transaction}");
		}
	
	    resolveDataBinding(TRANSACTION_PROPERTY_BINDINGS, transaction, "transaction", false, false);
		return transaction;
	};
	
	/**
	 * This utility method returns a passed numeric String in currency format
	 * @param unformattedNumber
	 * @return String
	 */
	private String formatCurrency(String unformattedNumber) {
		if(unformattedNumber == null || unformattedNumber.equals("")) {
			unformattedNumber = "0";
		}
		Double number = new Double(unformattedNumber); 

		NumberFormat numberFormat = NumberFormat.getInstance();
		numberFormat.setMinimumIntegerDigits(1);
		numberFormat.setMinimumFractionDigits(2);
		numberFormat.setMaximumFractionDigits(2);
		numberFormat.setGroupingUsed(false);
		return numberFormat.format(number);
	}

}