/**
 * 
 */
package com.webmethods.caf.benefactorincome;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class BenefactorIncomeDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.String studSessionId;
	private com.webmethods.caf.benefactorincome.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.benefactorincome.Validation validation = null;
	private com.webmethods.caf.benefactorincome.BenefactorIncome benefactorIncome = null;
	private com.webmethods.caf.benefactorincome.SummaryOfIncome summaryOfIncome = null;
	private com.webmethods.caf.benefactorincome.BenefactorIncomeDetails benefactorIncomeDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.GetIncomeMenuInfo_WSC getIncomeMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.GetBenIncomeInfo_WSC getBenefactorIncomeInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.ValidateBenIncome_WSC validateBenefactorIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.SetBenefactorIncome_WSC setBenefactorIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.InsertBenefactorIncome_WSC insertBenefactorIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC checkProvisionalIncome = null;
	private transient com.webmethods.caf.wsclient.steps_ui_student.income.wsd.updateallprovisionalincome_wsd.UpdateAllProvisionalIncome_WSC updateAllProvisionalIncome = null;

	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider benefactorIncomeStatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider benefactorIncomeTypeDDProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SUMMARYOFINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BENEFACTORINCOMEDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BENEFACTORINCOMESTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{benefactorIncomeStatusDDProvider.rowVariable}", "benincomestatusDD"},
		{"#{benefactorIncomeStatusDDProvider.valueBinding}", "#{benincomestatusDD.value}"},
		{"#{benefactorIncomeStatusDDProvider.labelBinding}", "#{benincomestatusDD.label}"},
		{"#{benefactorIncomeStatusDDProvider.array}", "#{BenefactorIncomeDefaultviewView.getIncomeMenuInfo.result.benincomestatusDD}"},
	};
	private static final String[][] BENEFACTORINCOMETYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{benefactorIncomeTypeDDProvider.rowVariable}", "benincometypeDD"},
		{"#{benefactorIncomeTypeDDProvider.valueBinding}", "#{benincometypeDD.value}"},
		{"#{benefactorIncomeTypeDDProvider.labelBinding}", "#{benincometypeDD.label}"},
		{"#{benefactorIncomeTypeDDProvider.array}", "#{BenefactorIncomeDefaultviewView.getIncomeMenuInfo.result.benincometypeDD}"},
	};
	private static final String[][] VALIDATION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.list}", "#{BenefactorIncomeDefaultviewView.validation.validationMessages}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETINCOMEMENUINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getIncomeMenuInfo.authCredentials.requiresAuth}", "true"},
		{"#{getIncomeMenuInfo.autoRefresh}", "false"},
		{"#{getIncomeMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getIncomeMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getIncomeMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getIncomeMenuInfo_WSD"},
	};
	private static final String[][] GETBENEFACTORINCOMEINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenefactorIncomeInfo.authCredentials.requiresAuth}", "true"},
		{"#{getBenefactorIncomeInfo.parameters.getBenefactorIncomeInfo.studSessionId}", "#{BenefactorIncomeDefaultviewView.studSessionId}"},
		{"#{getBenefactorIncomeInfo.autoRefresh}", "false"},
		{"#{getBenefactorIncomeInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenefactorIncomeInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getBenefactorIncomeInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getBenefactorIncomeInfo_WSD"},
	};
	private static final String[][] VALIDATEBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{validateBenefactorIncome.authCredentials.requiresAuth}", "true"},
		{"#{validateBenefactorIncome.autoRefresh}", "false"},
		{"#{validateBenefactorIncome.parameters.validateBenefactorIncome.stud_session_id_in}", "#{BenefactorIncomeDefaultviewView.studSessionId}"},
		{"#{validateBenefactorIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateBenefactorIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{validateBenefactorIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:validateBenefactorIncome_WSD"},
	};
	private static final String[][] SETBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{setBenefactorIncome.authCredentials.requiresAuth}", "true"},
		{"#{setBenefactorIncome.autoRefresh}", "false"},
		{"#{setBenefactorIncome.parameters.setBenefactorIncome.session_code_in}", "#{BenefactorIncomeDefaultviewView.getBenefactorIncomeInfo.result.studentBenefactorDetails.session_code}"},
		{"#{setBenefactorIncome.parameters.setBenefactorIncome.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setBenefactorIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setBenefactorIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setBenefactorIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setBenefactorIncome_WSD"},
	};
	private static final String[][] INSERTBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{insertBenefactorIncome.authCredentials.requiresAuth}", "true"},
		{"#{insertBenefactorIncome.autoRefresh}", "false"},
		{"#{insertBenefactorIncome.parameters.insertBenefactorIncome.session_code_in}", "#{BenefactorIncomeDefaultviewView.getBenefactorIncomeInfo.result.studentBenefactorDetails.session_code}"},
		{"#{insertBenefactorIncome.parameters.insertBenefactorIncome.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertBenefactorIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertBenefactorIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertBenefactorIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:insertBenefactorIncome_WSD"},
	};
	private static final String[][] CHECKPROVISIONALINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{checkProvisionalIncome.authCredentials.requiresAuth}", "true"},
		{"#{checkProvisionalIncome.autoRefresh}", "false"},
		{"#{checkProvisionalIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkProvisionalIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{checkProvisionalIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:checkProvisionalIncome_WSD"},
	};
	private static final String[][] UPDATEALLPROVISIONALINCOME_PROPERTY_BINDINGS = new String[][] {
		{"#{updateAllProvisionalIncome.authCredentials.authenticationMethod}", "1"},
		{"#{updateAllProvisionalIncome.authCredentials.requiresAuth}", "true"},
		{"#{updateAllProvisionalIncome.autoRefresh}", "false"},
		{"#{updateAllProvisionalIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:updateAllProvisionalIncome_WSD"},
		{"#{updateAllProvisionalIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateAllProvisionalIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reason_no_ben_incomeDDProvider = null;
	private static final String[][] REASON_NO_BEN_INCOMEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{reason_no_ben_incomeDDProvider.rowVariable}", "reason_no_ben_incomeDD"},
		{"#{reason_no_ben_incomeDDProvider.valueBinding}", "#{reason_no_ben_incomeDD.value}"},
		{"#{reason_no_ben_incomeDDProvider.labelBinding}", "#{reason_no_ben_incomeDD.label}"},
		{"#{reason_no_ben_incomeDDProvider.array}", "#{BenefactorIncomeDefaultviewView.getIncomeMenuInfo.result.reason_no_ben_incomeDD}"},
	};
	
	/***********************************************************************************************************************************************************
	private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SWITCHBENEFACTOR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTINSERTBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTUPDATEBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PERFORMTRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RESETVALIDATION_PROPERTY_BINDINGS = new String[][] {
	};
	 ***********************************************************************************************************************************************************/
	
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.getGetIncomeMenuInfo().refresh();
		    this.resetManagedBeans();
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.benefactorincome.BenefactorIncome getBenefactorIncome()  {
		if (benefactorIncome == null) {
		    benefactorIncome = (com.webmethods.caf.benefactorincome.BenefactorIncome)resolveExpression("#{BenefactorIncome}");
		}
		return benefactorIncome;
	}

	public java.lang.String getStudSessionId()  {
		
		return studSessionId;
	}

	public void setStudSessionId(java.lang.String studSessionId)  {
		this.studSessionId = studSessionId;
	}

	public com.webmethods.caf.benefactorincome.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
			clientSideError = new com.webmethods.caf.benefactorincome.ClientSideError();
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public void setClientSideError(com.webmethods.caf.benefactorincome.ClientSideError clientSideError)  {
		this.clientSideError = clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested()  {
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.benefactorincome.Validation getValidation()  {
		if (validation == null) {
			validation = new com.webmethods.caf.benefactorincome.Validation();
		}
	
	    resolveDataBinding(VALIDATION_PROPERTY_BINDINGS, validation, "validation", false, false);
		return validation;
	}

	public com.webmethods.caf.benefactorincome.SummaryOfIncome getSummaryOfIncome()  {
		if (summaryOfIncome == null) {
		    summaryOfIncome = (com.webmethods.caf.benefactorincome.SummaryOfIncome)resolveExpression("#{SummaryOfIncome}");
		}
	
	    resolveDataBinding(SUMMARYOFINCOME_PROPERTY_BINDINGS, summaryOfIncome, "summaryOfIncome", false, false);
		return summaryOfIncome;
	}

	public com.webmethods.caf.benefactorincome.BenefactorIncomeDetails getBenefactorIncomeDetails()  {
		if (benefactorIncomeDetails == null) {
		    benefactorIncomeDetails = (com.webmethods.caf.benefactorincome.BenefactorIncomeDetails)resolveExpression("#{BenefactorIncomeDetails}");
		}
	
	    resolveDataBinding(BENEFACTORINCOMEDETAILS_PROPERTY_BINDINGS, benefactorIncomeDetails, "benefactorIncomeDetails", false, false);
		return benefactorIncomeDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.GetIncomeMenuInfo_WSC getGetIncomeMenuInfo()  {
		if (getIncomeMenuInfo == null) {
		    getIncomeMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.GetIncomeMenuInfo_WSC)resolveExpression("#{GetIncomeMenuInfo}");
		}
	
	    resolveDataBinding(GETINCOMEMENUINFO_PROPERTY_BINDINGS, getIncomeMenuInfo, "getIncomeMenuInfo", false, false);
		return getIncomeMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.GetBenIncomeInfo_WSC getGetBenefactorIncomeInfo()  {
		if (getBenefactorIncomeInfo == null) {
		    getBenefactorIncomeInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.GetBenIncomeInfo_WSC)resolveExpression("#{GetBenefactorIncomeInfo}");
		}
	
	    resolveDataBinding(GETBENEFACTORINCOMEINFO_PROPERTY_BINDINGS, getBenefactorIncomeInfo, "getBenefactorIncomeInfo", false, false);
		return getBenefactorIncomeInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.ValidateBenIncome_WSC getValidateBenefactorIncome()  {
		if (validateBenefactorIncome == null) {
		    validateBenefactorIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.ValidateBenIncome_WSC)resolveExpression("#{ValidateBenefactorIncome}");
		}
	
	    resolveDataBinding(VALIDATEBENEFACTORINCOME_PROPERTY_BINDINGS, validateBenefactorIncome, "validateBenefactorIncome", false, false);
		return validateBenefactorIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.SetBenefactorIncome_WSC getSetBenefactorIncome()  {
		if (setBenefactorIncome == null) {
		    setBenefactorIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.SetBenefactorIncome_WSC)resolveExpression("#{SetBenefactorIncome}");
		}
	
	    resolveDataBinding(SETBENEFACTORINCOME_PROPERTY_BINDINGS, setBenefactorIncome, "setBenefactorIncome", false, false);
		return setBenefactorIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.InsertBenefactorIncome_WSC getInsertBenefactorIncome()  {
		if (insertBenefactorIncome == null) {
		    insertBenefactorIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.InsertBenefactorIncome_WSC)resolveExpression("#{InsertBenefactorIncome}");
		}
	
	    resolveDataBinding(INSERTBENEFACTORINCOME_PROPERTY_BINDINGS, insertBenefactorIncome, "insertBenefactorIncome", false, false);
		return insertBenefactorIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC getCheckProvisionalIncome()  {
		if (checkProvisionalIncome == null) {
		    checkProvisionalIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC)resolveExpression("#{CheckProvisionalIncome}");
		}
	
	    resolveDataBinding(CHECKPROVISIONALINCOME_PROPERTY_BINDINGS, checkProvisionalIncome, "checkProvisionalIncome", false, false);
		return checkProvisionalIncome;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBenefactorIncomeStatusDDProvider()  {
		if (benefactorIncomeStatusDDProvider == null) {
		    benefactorIncomeStatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{BenefactorIncomeStatusDDProvider}");
		}
	
	    resolveDataBinding(BENEFACTORINCOMESTATUSDDPROVIDER_PROPERTY_BINDINGS, benefactorIncomeStatusDDProvider, "benefactorIncomeStatusDDProvider", false, false);
		return benefactorIncomeStatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBenefactorIncomeTypeDDProvider()  {
		if (benefactorIncomeTypeDDProvider == null) {
		    benefactorIncomeTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{BenefactorIncomeTypeDDProvider}");
		}
	
	    resolveDataBinding(BENEFACTORINCOMETYPEDDPROVIDER_PROPERTY_BINDINGS, benefactorIncomeTypeDDProvider, "benefactorIncomeTypeDDProvider", false, false);
		return benefactorIncomeTypeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider()  {
		if (validationMessagesProvider == null) {
		    validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ValidationMessagesProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}
	
	public com.webmethods.caf.wsclient.steps_ui_student.income.wsd.updateallprovisionalincome_wsd.UpdateAllProvisionalIncome_WSC getUpdateAllProvisionalIncome()  {
		if (updateAllProvisionalIncome == null) {
		    updateAllProvisionalIncome = (com.webmethods.caf.wsclient.steps_ui_student.income.wsd.updateallprovisionalincome_wsd.UpdateAllProvisionalIncome_WSC)resolveExpression("#{UpdateAllProvisionalIncome}");
		}
	
	    resolveDataBinding(UPDATEALLPROVISIONALINCOME_PROPERTY_BINDINGS, updateAllProvisionalIncome, "updateAllProvisionalIncome", false, false);
		return updateAllProvisionalIncome;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReason_no_ben_incomeDDProvider()  {
		if (reason_no_ben_incomeDDProvider == null) {
		    reason_no_ben_incomeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{Reason_no_ben_incomeDDProvider}");
		}
	
	    resolveDataBinding(REASON_NO_BEN_INCOMEDDPROVIDER_PROPERTY_BINDINGS, reason_no_ben_incomeDDProvider, "reason_no_ben_incomeDDProvider", false, false);
		return reason_no_ben_incomeDDProvider;
	}



	/**
	 * Action method
	 * This method creates a client side error with data in the ClientSideError managed bean 
	 * @return null
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
		 
		return null;
	}

	/**
	 * Action method
	 * This method switches the Selected Benefactor between Benefactor One and Two in the Benefactor Income Details managed bean
	 * @return null
	 */
	public String switchBenefactor() {
		String benefactorNumber = this.getBenefactorNumber();
		log("***************BENEFACTOR " + benefactorNumber);
	    if(benefactorNumber.equalsIgnoreCase("1")) {
	    	this.getBenefactorIncomeDetails().selectBenefactorOne();
	    	log("***************1" + getBenefactorIncomeDetails().getSelectedBenefactorRenderStatus());
	    } else if(benefactorNumber.equalsIgnoreCase("2")) {
	    	this.getBenefactorIncomeDetails().selectBenefactorTwo();
	    	log("***************2" + getBenefactorIncomeDetails().getSelectedBenefactorRenderStatus());
	    } else {
	    	this.createMessage("Benefactor Income", "error", "There has been an error determining the benefactor to select. Please try again");
	    }
	    
		return null;
	}

	/**
	 * Action Method.
	 * This method creates a blank Benefactor record for amendment before being inserted to the database
	 * @return null
	 */
	public String requestInsertBenefactorIncome() {
		this.createNewBenefactorIncome();
		
		return null;
	}

	/**
	 * Action Method.
	 * This method copies data from the desired benefactor to the selected benefactor managed bean for amendment by the user
	 * @return null
	 */
	public String requestUpdateBenefactorIncome() {
		this.retrieveExistingBenefactorIncome();
		
		return null;
	}

	/**
	 * Action Method.
	 * This method will invoked the desired function(insert or update) on the selected benefactor
	 * @return null
	 */
	public String performTransaction() {
		this.resetValidation();
	    this.performBenefactorIncomeTransaction();
	    //this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId()); //Defect 166 EJW
		//this.getCheckProvisionalIncome().refresh();
		// Check all student records to update the provisional income
		if(this.getBenefactorIncomeDetails().getSelectedBenefactorNumber().equalsIgnoreCase("1")) {
			this.getUpdateAllProvisionalIncome().getParameters().getUpdateAllProvisionalIncome().setBenefactor_id(this.getGetBenefactorIncomeInfo().getResult().getStudentBenefactorDetails().getBen1_id());
		} else {
			this.getUpdateAllProvisionalIncome().getParameters().getUpdateAllProvisionalIncome().setBenefactor_id(this.getGetBenefactorIncomeInfo().getResult().getStudentBenefactorDetails().getBen2_id());
		}
		this.getUpdateAllProvisionalIncome().getParameters().getUpdateAllProvisionalIncome().setStud_session_id(getStudSessionId());
		this.getUpdateAllProvisionalIncome().refresh();
	    
	    return null;
	}

	/**
	 * Action method.
	 * This method resets the validation bean
	 * @return null
	 */
	public String resetValidation() {
	    this.getValidation().release();
	    
		return null;
	}

	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		if (isNotAsyncCall()) {
			this.getGetBenefactorIncomeInfo().refresh();
			this.synchroniseSummaryOfIncome();
			this.synchroniseRenderIncomePanels();
			this.synchroniseBenefactors();
			this.getBenefactorIncomeDetails().selectBenefactorOne();
		} 
		//this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStudSessionId()); Defect 166
		//this.getCheckProvisionalIncome().refresh();
	}

	/**
	 * This method is responsible for resetting the shared messaging data and clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
		this.resetServiceErrors();	
		
	}

	/**
	 * This method prepares the BenefactorIncomeDetails children beans for the forthcoming transaction
	 */
	private void prepareTransactionsManagedBeans() {
		this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().release();
		this.getBenefactorIncomeDetails().getTransaction().release();
		this.getBenefactorIncomeDetails().getTransaction().setTransactionType(this.getTransactionType());
	}

	/**
	 * This method creates a blank Benefactor Income record in the Selected Benefactor managed bean
	 */
	private void createNewBenefactorIncome() {
		this.prepareTransactionsManagedBeans();
		this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().setBenefactorName(this.getBenefactorName(this.getBenefactorIncomeDetails().getSelectedBenefactorNumber()));
	}

	/**
	 * This method copies the desired benefactor to the selected benefactor managed bean
	 */
	private void retrieveExistingBenefactorIncome() {
		this.prepareTransactionsManagedBeans();
		if(this.getBenefactorIncomeDetails().getSelectedBenefactorNumber().equalsIgnoreCase("1")) {
			this.getBenefactorIncomeDetails().selectBenefactorOne();
		} else if(this.getBenefactorIncomeDetails().getSelectedBenefactorNumber().equalsIgnoreCase("2")) {
			this.getBenefactorIncomeDetails().selectBenefactorTwo();
		} else {
			this.createMessage("Benefactor Income", "error", "There has been an error determining the benefactor to select. Please try again");
		}
		
	}

	/**
	 * This method invokes the validation against the data and will invoke the appropriate service
	 * previously requested by the user
	 */
	private void performBenefactorIncomeTransaction() {
		this.updateValidateBenefactorIncomeParameters();
		this.getValidateBenefactorIncome().refresh();
		
		if(this.isBenefactorIncomeValidationSuccessful()) {
	    	if(this.isCurrentBenefactorIncomeTransactionValid()) {
	    		if (this.getBenefactorIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("UPDATE")) {
	    			this.updateSetBenefactorIncomeParameters();
					this.invokeSetBenefactorIncome();
				} else { // if(this.getBenefactorIncomeDetails().getTransaction().getTransactionType().equalsIgnoreCase("INSERT"))
					this.updateInsertBenefactorIncomeParameters();
				    this.invokeInsertBenefactorIncome();
				}
	    	} else {
	    		this.collectValidationMessages(this.getValidateBenefactorIncome().getResult().getValidationErrors());
	    	}
	    	this.getBenefactorIncomeDetails().getTransaction().setTransactionComplete(true);
	    }
		
	}

	/**
	 * This method updates the validation services parameters with the contents of the selected benefactor managed bean
	 */
	private void updateValidateBenefactorIncomeParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.BenefactorIncome bi = this.getValidateBenefactorIncome().getParameters().getValidateBenefactorIncome().getBenefactorIncome();
		bi.setBank_interest(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBankInterest());
		bi.setBen_hei_bursary_consent(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isBenefactorHEIConsent());
		bi.setBenefactor_name(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBenefactorName());
		bi.setBenefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBenefit());
		bi.setBenefit_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isBenefitReq());
		bi.setDividend(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getDividend());
		bi.setEmp_supp_allowance(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isEmploymentSupportAllowance());
		bi.setIncapacity_benefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isIncapacityBenefit());
		bi.setIncome_status(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getIncomeStatus());
		bi.setIncome_support(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isIncomeSupport());
		bi.setIncome_type(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getIncomeType());
		bi.setInvalidity_benefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isInvalidityBenefit());
		bi.setJobseekers_allowance(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isJobseekersAllowance());
		bi.setMaintenance_payment(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isMaintenancePayment());
		bi.setNat_savings_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getNationalSavingsIncome());
		bi.setOther_deduct(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherDeductions());
		bi.setOther_deducts_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isOtherDeductionsReq());
		bi.setOther_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherIncome());
		bi.setP60_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isP60Req());
		bi.setPaye_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getPayeIncome());
		bi.setPension(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getPension());
		bi.setPension_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isPensionReq());
		bi.setProperty(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getProperty());
		bi.setQa_received(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isQaReceived());
		bi.setReason_no_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getReasonNoIncome());
		bi.setReq_sent_date(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getRequestSentDate());
		bi.setRetired(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isRetired());
		bi.setSched_a_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSchedAReq());
		bi.setSched_d_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSchedDReq());
		bi.setSelf_employment(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getSelfEmployment());
		bi.setSuppress_reminder(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSuppressReminder());
		bi.setUnemployed(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isUnemployed());
		bi.setWorking_tax_credit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getWorkingTaxCredit());
		bi.setWorking_tax_credit_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isWorkingTaxCreditReq());
		bi.setReason_no_ben_income_id(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getReasonNoBenIncomeId());
	}

	/**
	 * This method updates the setter services parameters with the contents of the selected benefactor managed bean
	 */
	private void updateSetBenefactorIncomeParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.BenefactorIncome bi = this.getSetBenefactorIncome().getParameters().getSetBenefactorIncome().getAmendedBenefactorIncome();
		bi.setBank_interest(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBankInterest());
		bi.setBen_hei_bursary_consent(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isBenefactorHEIConsent());
		bi.setBenefactor_name(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBenefactorName());
		bi.setBenefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBenefit());
		bi.setBenefit_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isBenefitReq());
		bi.setDividend(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getDividend());
		bi.setEmp_supp_allowance(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isEmploymentSupportAllowance());
		bi.setIncapacity_benefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isIncapacityBenefit());
		bi.setIncome_status(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getIncomeStatus());
		bi.setIncome_support(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isIncomeSupport());
		bi.setIncome_type(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getIncomeType());
		bi.setInvalidity_benefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isInvalidityBenefit());
		bi.setJobseekers_allowance(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isJobseekersAllowance());
		bi.setMaintenance_payment(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isMaintenancePayment());
		bi.setNat_savings_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getNationalSavingsIncome());
		bi.setOther_deduct(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherDeductions());
		bi.setOther_deducts_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isOtherDeductionsReq());
		bi.setOther_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherIncome());
		bi.setP60_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isP60Req());
		bi.setPaye_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getPayeIncome());
		bi.setPension(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getPension());
		bi.setPension_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isPensionReq());
		bi.setProperty(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getProperty());
		bi.setQa_received(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isQaReceived());
		bi.setReason_no_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getReasonNoIncome());
		bi.setReq_sent_date(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getRequestSentDate());
		bi.setRetired(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isRetired());
		bi.setSched_a_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSchedAReq());
		bi.setSched_d_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSchedDReq());
		bi.setSelf_employment(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getSelfEmployment());
		bi.setSuppress_reminder(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSuppressReminder());
		bi.setUnemployed(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isUnemployed());
		bi.setWorking_tax_credit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getWorkingTaxCredit());
		bi.setWorking_tax_credit_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isWorkingTaxCreditReq());
		bi.setReason_no_ben_income_id(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getReasonNoBenIncomeId());
		bi.setOther_income_details(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherIncomeDetails());
		
		if(this.getBenefactorIncomeDetails().getSelectedBenefactorNumber().equalsIgnoreCase("1")) {
			this.getSetBenefactorIncome().getParameters().getSetBenefactorIncome().setBen_id_in(this.getGetBenefactorIncomeInfo().getResult().getStudentBenefactorDetails().getBen1_id());
		} else {
			this.getSetBenefactorIncome().getParameters().getSetBenefactorIncome().setBen_id_in(this.getGetBenefactorIncomeInfo().getResult().getStudentBenefactorDetails().getBen2_id());
		}
	}

	/**
	 * This method invokes the SetBenefactor service and if successful, will synchronise the portlets managed beans
	 * with the services results
	 */
	private void invokeSetBenefactorIncome() {
		this.getSetBenefactorIncome().refresh();
		if(this.getSetBenefactorIncome().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.synchroniseAll();
			this.createMessage("Benefactor Income", "prompt", "Income amounts updated, you should now re-calculate the award");
		}
	}

	/**
	 * This method updates the insertion services parameters with the contents of the selected benefactor managed bean
	 */
	private void updateInsertBenefactorIncomeParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.BenefactorIncome bi = this.getInsertBenefactorIncome().getParameters().getInsertBenefactorIncome().getNewBenefactorIncome();
		bi.setBank_interest(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBankInterest());
		bi.setBen_hei_bursary_consent(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isBenefactorHEIConsent());
		bi.setBenefactor_name(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBenefactorName());
		bi.setBenefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getBenefit());
		bi.setBenefit_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isBenefitReq());
		bi.setDividend(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getDividend());
		bi.setEmp_supp_allowance(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isEmploymentSupportAllowance());
		bi.setIncapacity_benefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isIncapacityBenefit());
		bi.setIncome_status(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getIncomeStatus());
		bi.setIncome_support(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isIncomeSupport());
		bi.setIncome_type(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getIncomeType());
		bi.setInvalidity_benefit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isInvalidityBenefit());
		bi.setJobseekers_allowance(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isJobseekersAllowance());
		bi.setMaintenance_payment(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isMaintenancePayment());
		bi.setNat_savings_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getNationalSavingsIncome());
		bi.setOther_deduct(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherDeductions());
		bi.setOther_deducts_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isOtherDeductionsReq());
		bi.setOther_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherIncome());
		bi.setP60_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isP60Req());
		bi.setPaye_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getPayeIncome());
		bi.setPension(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getPension());
		bi.setPension_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isPensionReq());
		bi.setProperty(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getProperty());
		bi.setQa_received(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isQaReceived());
		bi.setReason_no_income(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getReasonNoIncome());
		bi.setReq_sent_date(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getRequestSentDate());
		bi.setRetired(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isRetired());
		bi.setSched_a_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSchedAReq());
		bi.setSched_d_req(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSchedDReq());
		bi.setSelf_employment(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getSelfEmployment());
		bi.setSuppress_reminder(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isSuppressReminder());
		bi.setUnemployed(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isUnemployed());
		bi.setWorking_tax_credit(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getWorkingTaxCredit());
		bi.setWorking_tax_credit_cb(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().isWorkingTaxCreditReq());
		bi.setReason_no_ben_income_id(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getReasonNoBenIncomeId());
		bi.setOther_income_details(this.getBenefactorIncomeDetails().getSelectedBenefactorIncomeInfo().getOtherIncomeDetails());

		if(this.getBenefactorIncomeDetails().getSelectedBenefactorNumber().equalsIgnoreCase("1")) {
			this.getInsertBenefactorIncome().getParameters().getInsertBenefactorIncome().setBen_id_in(this.getGetBenefactorIncomeInfo().getResult().getStudentBenefactorDetails().getBen1_id());
		} else {
			this.getInsertBenefactorIncome().getParameters().getInsertBenefactorIncome().setBen_id_in(this.getGetBenefactorIncomeInfo().getResult().getStudentBenefactorDetails().getBen2_id());
		}
}

	/**
	 * This method invokes the InsertBenefactor service and if successful, will synchronise the portlets managed beans
	 * with the services results
	 */
	private void invokeInsertBenefactorIncome() {
		this.getInsertBenefactorIncome().refresh();
		if(this.getInsertBenefactorIncome().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.synchroniseAll();
			this.createMessage("Benefactor Income", "prompt", "Income amounts added, you should now re-calculate the award");
		}
	}

	/**
	 * This method synchronises all data from the main service
	 */
	private void synchroniseAll() {
		this.getGetBenefactorIncomeInfo().refresh();
		this.synchroniseBenefactors();
		this.synchroniseRenderIncomePanels();
		this.synchroniseSummaryOfIncome();
	}

	/**
	 * This method synchronises the Summary of Income managed bean with the output of the GetBenefactorIncomeInfo service
	 */
	private void synchroniseSummaryOfIncome() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.SummaryOfIncome soi = this.getGetBenefactorIncomeInfo().getResult().getSummaryOfIncome();
		this.getSummaryOfIncome().setStudentIncome(soi.getStudentIncome());
		this.getSummaryOfIncome().setBenefactorOneIncome(soi.getBenefactorOneIncome());
		this.getSummaryOfIncome().setBenefactorTwoIncome(soi.getBenefactorTwoIncome());
		this.getSummaryOfIncome().setTotalIncome(soi.getTotalIncome());
	}
	
	/**
	 * This method synchronises render panel variables to the portlets managed beans
	 */
	private void synchroniseRenderIncomePanels() {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.RenderIncomePanels rip = this.getGetBenefactorIncomeInfo().getResult().getRenderIncomePanels();
	    this.getBenefactorIncomeDetails().getRenderIncomePanel().setRenderNoBenOne(rip.isRenderNoBenOne());
	    this.getBenefactorIncomeDetails().getRenderIncomePanel().setRenderBenOneNoIncome(rip.isRenderBenOneNoIncome());
	    this.getBenefactorIncomeDetails().getRenderIncomePanel().setRenderBenOneIncome(rip.isRenderBenOneIncome());
	    this.getBenefactorIncomeDetails().getRenderIncomePanel().setRenderNoBenTwo(rip.isRenderNoBenTwo());
	    this.getBenefactorIncomeDetails().getRenderIncomePanel().setRenderBenTwoNoIncome(rip.isRenderBenTwoNoIncome());
	    this.getBenefactorIncomeDetails().getRenderIncomePanel().setRenderBenTwoIncome(rip.isRenderBenTwoIncome());
	    this.getBenefactorIncomeDetails().determineSelectedBenefactorRenderStatus();
	}
	
	/**
	 * This method synchronises both benefactors to the portlets managed beans
	 */
	private void synchroniseBenefactors() {
		this.synchroniseBenefactorOne();
		this.synchroniseBenefactorTwo();
	}
	
	/**
	 * This method synchronises the BenefactorIncomeInfo for Benefactor One with data from the web service getBenefactorIncomeInfo 
	 */
	private void synchroniseBenefactorOne() {
		com.webmethods.caf.benefactorincome.BenefactorIncomeInfo bii = this.getBenefactorIncomeDetails().getBenefactorOneIncomeInfo();
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.BenefactorIncome bi = this.getGetBenefactorIncomeInfo().getResult().getBenefactorOneIncome();
		this.synchroniseBenefactor(bii, bi);
	}
	
	/**
	 * This method synchronises the BenefactorIncomeInfo for Benefactor Two with data from the web service getBenefactorIncomeInfo 
	 */
	private void synchroniseBenefactorTwo() {
		com.webmethods.caf.benefactorincome.BenefactorIncomeInfo bii = this.getBenefactorIncomeDetails().getBenefactorTwoIncomeInfo();
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.BenefactorIncome bi = this.getGetBenefactorIncomeInfo().getResult().getBenefactorTwoIncome();
		this.synchroniseBenefactor(bii, bi);
	}
	
	/**
	 * This method will copy a passed instance of BenefactorIncome from the GetBenefactorIncomeInfo web service to a passed BenefactorIncomeInfo
	 * @param bii
	 * @param bi
	 */
	private void synchroniseBenefactor(com.webmethods.caf.benefactorincome.BenefactorIncomeInfo bii, com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getbenefactorincomeinfo_wsd.BenefactorIncome bi) {
		bii.setBankInterest(bi.getBank_interest());
		bii.setBenefactorHEIConsent(bi.isBen_hei_bursary_consent());
		bii.setBenefactorName(bi.getBenefactor_name());
		bii.setBenefit(bi.getBenefit());
		bii.setBenefitReq(bi.isBenefit_cb());
		bii.setDividend(bi.getDividend());
		bii.setEmploymentSupportAllowance(bi.isEmp_supp_allowance());
		bii.setIncapacityBenefit(bi.isIncapacity_benefit());
		bii.setIncomeStatus(bi.getIncome_status());
		bii.setIncomeSupport(bi.isIncome_support());
		bii.setIncomeType(bi.getIncome_type());
		bii.setInvalidityBenefit(bi.isInvalidity_benefit());
		bii.setJobseekersAllowance(bi.isJobseekers_allowance());
		bii.setMaintenancePayment(bi.isMaintenance_payment());
		bii.setNationalSavingsIncome(bi.getNat_savings_income());
		bii.setOtherDeductions(bi.getOther_deduct());
		bii.setOtherDeductionsReq(bi.isOther_deducts_cb());
		bii.setOtherIncome(bi.getOther_income());
		bii.setP60Req(bi.isP60_req());
		bii.setPayeIncome(bi.getPaye_income());
		bii.setPension(bi.getPension());
		bii.setPensionReq(bi.isPension_cb());
		bii.setProperty(bi.getProperty());
		bii.setQaReceived(bi.isQa_received());
		bii.setReasonNoIncome(bi.getReason_no_income());
		bii.setRequestSentDate(bi.getReq_sent_date());
		bii.setRetired(bi.isRetired());
		bii.setSchedAReq(bi.isSched_a_req());
		bii.setSchedDReq(bi.isSched_d_req());
		bii.setSelfEmployment(bi.getSelf_employment());
		bii.setSuppressReminder(bi.isSuppress_reminder());
		bii.setUnemployed(bi.isUnemployed());
		bii.setWorkingTaxCredit(bi.getWorking_tax_credit());
		bii.setWorkingTaxCreditReq(bi.isWorking_tax_credit_cb());
		bii.setReasonNoBenIncomeId(bi.getReason_no_ben_income_id());
		bii.setOtherIncomeDetails(bi.getOther_income_details());
	}

	/**
	 * This method returns true if the validation service executed successfully
	 * @return boolean
	 */
	private boolean isBenefactorIncomeValidationSuccessful() {
		return this.getValidateBenefactorIncome().getResult().getError_boolean().equalsIgnoreCase("false");
	}

	/**
	 * This method returns true if the benefactor data passed validation service checks 
	 * @return boolean
	 */
	private boolean isCurrentBenefactorIncomeTransactionValid() {
		return this.getValidateBenefactorIncome().getResult().isIsValidIncome();
	}

	/**
	 * This method copies the validation messages passed to the portlets Validation bean
	 * @param validationMessages
	 */
	private void collectValidationMessages(String[] validationMessages) {
		this.getValidation().release();
		this.getValidation().setIsValid(false);
		for (int i = 0; i < validationMessages.length; i++){
			this.getValidation().getValidationMessages().add(validationMessages[i]);
		}
	}

	/**
	 * Get passed control parameter from current request
	 */
	private String getBenefactorNumber(){
		return PortalServlet.getCurrentRequest().getParameter("benefactorNumber");	
	}

	/**
	 * Get passed control parameter from current request
	 */
	private String getTransactionType(){
		return PortalServlet.getCurrentRequest().getParameter("transactionType");	
	}

	/**
	 * This method returns the name associated with a particular benefactor
	 * @param benefactorNumber
	 * @return String
	 */
	private String getBenefactorName(String benefactorNumber) {
		String name = "";
		if(benefactorNumber.equalsIgnoreCase("1")) {
			name = this.getGetBenefactorIncomeInfo().getResult().getBenefactorOneIncome().getBenefactor_name();
		} else if(benefactorNumber.equalsIgnoreCase("2")) {
			name = this.getGetBenefactorIncomeInfo().getResult().getBenefactorOneIncome().getBenefactor_name();
		} else {
			this.createMessage("Benefactor Income", "error", "There has been an error determining the benefactor to select. Please try again");
		}
		return name;
	}

	/**
	 * This method copies the value of the portlets preferences to the data items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.setStudSessionId(this.getBenefactorIncome().getStud_session_id());
		} catch (Exception e) {
			log(e);
		}
		
	}

	/**
	 * This method resets the portlets managed beans
	 */
	private void resetManagedBeans() {
		this.getValidation().release();
		this.getSummaryOfIncome().release();
		this.getBenefactorIncomeDetails().release();
	}

	/**
	 * This method resets the error reporting outputs of the portlets web services
	 */
	private void resetServiceErrors() {
		this.getGetIncomeMenuInfo().getResult().setError_boolean("false");
		this.getGetIncomeMenuInfo().getResult().setError_text("");
		this.getGetBenefactorIncomeInfo().getResult().setError_boolean("false");
		this.getGetBenefactorIncomeInfo().getResult().setError_text("");
		this.getSetBenefactorIncome().getResult().setError_boolean("false");
		this.getSetBenefactorIncome().getResult().setError_text("");
		this.getInsertBenefactorIncome().getResult().setError_boolean("false");
		this.getInsertBenefactorIncome().getResult().setError_text("");
		this.getValidateBenefactorIncome().getResult().setError_boolean("false");
		this.getValidateBenefactorIncome().getResult().setError_text("");
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and sets the portlet flag to false
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
		
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}
	
	/**
	 * This utility method returns if the current request is an asynchronous request
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}



}