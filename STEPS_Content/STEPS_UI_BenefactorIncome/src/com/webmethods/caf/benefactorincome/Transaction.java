/**
 * 
 */
package com.webmethods.caf.benefactorincome;

/**
 * @author Paddy
 *
 */
public class Transaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String transactionType;
	private java.lang.Boolean transactionComplete;

	/**
     * This method resets the bean back to default values 
     */
    protected void release() {
    	this.setTransactionType("");
    	this.setTransactionComplete(false);    
    }

	public java.lang.String getTransactionType()  {
		
		return transactionType;
	}

	public void setTransactionType(java.lang.String transactionType)  {
		this.transactionType = transactionType;
	}

	public java.lang.Boolean getTransactionComplete()  {
		
		return transactionComplete;
	}

	public void setTransactionComplete(java.lang.Boolean transactionComplete)  {
		this.transactionComplete = transactionComplete;
	};
}