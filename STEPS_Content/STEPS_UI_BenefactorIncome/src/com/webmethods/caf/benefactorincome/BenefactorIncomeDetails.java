/**
 * 
 */
package com.webmethods.caf.benefactorincome;

/**
 * @author Paddy
 *
 */
public class BenefactorIncomeDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private enum BenefactorRenderStatus {
		NO_BENEFACTOR,
		NO_INCOME,
		AVAILABLE
	}
	private com.webmethods.caf.benefactorincome.RenderIncomePanel renderIncomePanel = null;
	private com.webmethods.caf.benefactorincome.BenefactorIncomeInfo benefactorOneIncomeInfo = null;
	private com.webmethods.caf.benefactorincome.BenefactorIncomeInfo benefactorTwoIncomeInfo = null;
	private java.lang.String selectedBenefactorNumber;
	private java.lang.String selectedBenefactorRenderStatus;
	private com.webmethods.caf.benefactorincome.BenefactorIncomeInfo selectedBenefactorIncomeInfo = null;
	private com.webmethods.caf.benefactorincome.Transaction transaction = null;
	private static final String[][] RENDERINCOMEPANEL_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BENEFACTORONEINCOMEINFO_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BENEFACTORTWOINCOMEINFO_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SELECTEDBENEFACTORINCOMEINFO_PROPERTY_BINDINGS = new String[][] {
	};
/*	private static final String[][] SELECTBENEFACTORONE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SELECTBENEFACTORTWO_PROPERTY_BINDINGS = new String[][] {
	};
*/	
	
	/**
     * This method resets the managed beans fields back to default values.
     * It also calls the release method on any child beans 
     */
    protected void release() {
    	this.getRenderIncomePanel().release();
    	this.getBenefactorOneIncomeInfo().release();
    	this.getBenefactorTwoIncomeInfo().release();
    	this.getSelectedBenefactorIncomeInfo().release();
    	this.setSelectedBenefactorNumber("");
    }

	public com.webmethods.caf.benefactorincome.RenderIncomePanel getRenderIncomePanel()  {
		if (renderIncomePanel == null) {
		    renderIncomePanel = (com.webmethods.caf.benefactorincome.RenderIncomePanel)resolveExpression("#{RenderIncomePanel}");
		}
	
	    resolveDataBinding(RENDERINCOMEPANEL_PROPERTY_BINDINGS, renderIncomePanel, "renderIncomePanel", false, false);
		return renderIncomePanel;
	}

	public com.webmethods.caf.benefactorincome.BenefactorIncomeInfo getBenefactorOneIncomeInfo()  {
		if (benefactorOneIncomeInfo == null) {
			benefactorOneIncomeInfo = new com.webmethods.caf.benefactorincome.BenefactorIncomeInfo();
		}
	
	    resolveDataBinding(BENEFACTORONEINCOMEINFO_PROPERTY_BINDINGS, benefactorOneIncomeInfo, "benefactorOneIncomeInfo", false, false);
		return benefactorOneIncomeInfo;
	}

	public void setBenefactorOneIncomeInfo(com.webmethods.caf.benefactorincome.BenefactorIncomeInfo benefactorOneIncomeInfo)  {
		this.benefactorOneIncomeInfo = benefactorOneIncomeInfo;
	}

	public com.webmethods.caf.benefactorincome.BenefactorIncomeInfo getBenefactorTwoIncomeInfo()  {
		if (benefactorTwoIncomeInfo == null) {
			benefactorTwoIncomeInfo = new com.webmethods.caf.benefactorincome.BenefactorIncomeInfo();
		}
	
	    resolveDataBinding(BENEFACTORTWOINCOMEINFO_PROPERTY_BINDINGS, benefactorTwoIncomeInfo, "benefactorTwoIncomeInfo", false, false);
		return benefactorTwoIncomeInfo;
	}

	public void setBenefactorTwoIncomeInfo(com.webmethods.caf.benefactorincome.BenefactorIncomeInfo benefactorTwoIncomeInfo)  {
		this.benefactorTwoIncomeInfo = benefactorTwoIncomeInfo;
	}

	public java.lang.String getSelectedBenefactorNumber()  {
		
		return selectedBenefactorNumber;
	}

	public void setSelectedBenefactorNumber(java.lang.String selectedBenefactorNumber)  {
		this.selectedBenefactorNumber = selectedBenefactorNumber;
	}

	public java.lang.String getSelectedBenefactorRenderStatus()  {
		
		return selectedBenefactorRenderStatus;
	}

	public void setSelectedBenefactorRenderStatus(java.lang.String selectedBenefactorRenderStatus)  {
		this.selectedBenefactorRenderStatus = selectedBenefactorRenderStatus;
	}

	public com.webmethods.caf.benefactorincome.BenefactorIncomeInfo getSelectedBenefactorIncomeInfo()  {
		if (selectedBenefactorIncomeInfo == null) {
			selectedBenefactorIncomeInfo = new com.webmethods.caf.benefactorincome.BenefactorIncomeInfo();
		}
	
	    resolveDataBinding(SELECTEDBENEFACTORINCOMEINFO_PROPERTY_BINDINGS, selectedBenefactorIncomeInfo, "selectedBenefactorIncomeInfo", false, false);
		return selectedBenefactorIncomeInfo;
	}

	public void setSelectedBenefactorIncomeInfo(com.webmethods.caf.benefactorincome.BenefactorIncomeInfo selectedBenefactorIncomeInfo)  {
		this.selectedBenefactorIncomeInfo = selectedBenefactorIncomeInfo;
	}

	public com.webmethods.caf.benefactorincome.Transaction getTransaction()  {
		if (transaction == null) {
			transaction = new com.webmethods.caf.benefactorincome.Transaction();
		}
	
	    resolveDataBinding(TRANSACTION_PROPERTY_BINDINGS, transaction, "transaction", false, false);
		return transaction;
	}

	/**
	 * Action method
	 * This method will make a copy of Benefactor One's data to the Selected Benefactor managed bean 
	 * @return null
	 */
	public String selectBenefactorOne() {
		this.setSelectedBenefactorIncomeInfo(this.getBenefactorOneIncomeInfo().copy());
	    this.setSelectedBenefactorNumber("1");
	    this.determineSelectedBenefactorRenderStatus();

	    return null;
	}

	/**
	 * Action method.
	 * This method will make a copy of Benefactor Two's data to the Selected Benefactor managed bean 
	 * @return null
	 */
	public String selectBenefactorTwo() {
		this.setSelectedBenefactorIncomeInfo(this.getBenefactorTwoIncomeInfo().copy());
	    this.setSelectedBenefactorNumber("2");
	    this.determineSelectedBenefactorRenderStatus();
	    
		return null;
	};
	
	/**
	 * This method determines the correct render status for the selected benefactor for the portlet view
	 */
	public void determineSelectedBenefactorRenderStatus() {
		if(this.getSelectedBenefactorNumber().equalsIgnoreCase("1")) {
			if(this.getRenderIncomePanel().getRenderNoBenOne()) {
				this.setSelectedBenefactorRenderStatus(BenefactorRenderStatus.NO_BENEFACTOR.toString());
			} else if(this.getRenderIncomePanel().getRenderBenOneNoIncome()) {
				this.setSelectedBenefactorRenderStatus(BenefactorRenderStatus.NO_INCOME.toString());
			} else { // if(this.getRenderIncomePanel().getRenderBenOneIncome)
				this.setSelectedBenefactorRenderStatus(BenefactorRenderStatus.AVAILABLE.toString());
			}
		} else if(this.getSelectedBenefactorNumber().equalsIgnoreCase("2")) {
			if(this.getRenderIncomePanel().getRenderNoBenTwo()) {
				this.setSelectedBenefactorRenderStatus(BenefactorRenderStatus.NO_BENEFACTOR.toString());
			} else if(this.getRenderIncomePanel().getRenderBenTwoNoIncome()) {
				this.setSelectedBenefactorRenderStatus(BenefactorRenderStatus.NO_INCOME.toString());
			} else { // if(this.getRenderIncomePanel().getRenderBenTwoIncome)
				this.setSelectedBenefactorRenderStatus(BenefactorRenderStatus.AVAILABLE.toString());
			}
		} else {
			this.setSelectedBenefactorRenderStatus("");
		}
	}
}