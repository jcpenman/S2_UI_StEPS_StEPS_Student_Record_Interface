/**
 * 
 */
package com.webmethods.caf.benefactorincome;

/**
 * @author Paddy
 *
 */
public class RenderIncomePanel extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean renderNoBenOne;
	private java.lang.Boolean renderBenOneNoIncome;
	private java.lang.Boolean renderBenOneIncome;
	private java.lang.Boolean renderNoBenTwo;
	private java.lang.Boolean renderBenTwoNoIncome;
	private java.lang.Boolean renderBenTwoIncome;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setRenderNoBenOne(false);
    	this.setRenderNoBenTwo(false);
    	this.setRenderBenOneNoIncome(false);
    	this.setRenderBenTwoNoIncome(false);
    	this.setRenderBenOneIncome(false);
    	this.setRenderBenTwoIncome(false);
    }

	public java.lang.Boolean getRenderBenOneNoIncome()  {
		
		return renderBenOneNoIncome;
	}

	public void setRenderBenOneNoIncome(java.lang.Boolean renderBenOneNoIncome)  {
		this.renderBenOneNoIncome = renderBenOneNoIncome;
	}

	public java.lang.Boolean getRenderBenOneIncome()  {
		
		return renderBenOneIncome;
	}

	public void setRenderBenOneIncome(java.lang.Boolean renderBenOneIncome)  {
		this.renderBenOneIncome = renderBenOneIncome;
	}

	public java.lang.Boolean getRenderNoBenOne()  {
		
		return renderNoBenOne;
	}

	public void setRenderNoBenOne(java.lang.Boolean renderNoBenOne)  {
		this.renderNoBenOne = renderNoBenOne;
	}

	public java.lang.Boolean getRenderNoBenTwo()  {
		
		return renderNoBenTwo;
	}

	public void setRenderNoBenTwo(java.lang.Boolean renderNoBenTwo)  {
		this.renderNoBenTwo = renderNoBenTwo;
	}

	public java.lang.Boolean getRenderBenTwoNoIncome()  {
		
		return renderBenTwoNoIncome;
	}

	public void setRenderBenTwoNoIncome(java.lang.Boolean renderBenTwoNoIncome)  {
		this.renderBenTwoNoIncome = renderBenTwoNoIncome;
	}

	public java.lang.Boolean getRenderBenTwoIncome()  {
		
		return renderBenTwoIncome;
	}

	public void setRenderBenTwoIncome(java.lang.Boolean renderBenTwoIncome)  {
		this.renderBenTwoIncome = renderBenTwoIncome;
	};
}