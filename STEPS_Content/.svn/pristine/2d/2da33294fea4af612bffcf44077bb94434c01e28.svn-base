package com.webmethods.caf.dsa;

import java.io.Serializable;

import com.webmethods.portal.framework.impl.PortalServlet;


public class DsaattachNomineeView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean implements Serializable{

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.dsa.Dsa dsa = null;
	private com.webmethods.caf.dsa.StudentPrimaryKeys studentPrimaryKeys = null;
	private com.webmethods.caf.dsa.ClientSideError clientError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean renderAllocatedNominees;
	private java.lang.Boolean showSearchResults;
	private java.lang.Boolean validNomineeSearch;
	private com.webmethods.caf.dsa.DsaApplication dsaApplication = null;
	private com.webmethods.caf.dsa.Nominee nominee = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC searchNominee = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.RemoveAllocatedNominee_WSC removeAllocatedNominee = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstudnominee_wsd.InsertStudNominee_WSC insertStudNominee = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetStudNominees_WSC getStudNominees = null;
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider allocatedNomineeProvider = null;
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider nomineesProvider = null;
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessageProvider = null;
	private static final String[][] CLIENTERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTPRIMARYKEYS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DSAAPPLICATION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] NOMINEE_PROPERTY_BINDINGS = new String[][] {
	};

	private static final String[][] NOMINEESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{NomineesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.NomineeSearchResult"},
		{"#{NomineesProvider.rowVariable}", "nominee"},
		{"#{NomineesProvider.rowIdBinding}", "#{nominee.nominee_id}"},
		{"#{NomineesProvider.array}", "#{DsaattachNomineeView.searchNominee.result.nominees}"},
	};
	private static final String[][] ALLOCATEDNOMINEEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{allocatedNomineeProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.StudNominee"},
		{"#{allocatedNomineeProvider.rowVariable}", "studNominee"},
		{"#{allocatedNomineeProvider.rowIdBinding}", "#{studNominee.nominee_id}"},
		{"#{allocatedNomineeProvider.array}", "#{DsaattachNomineeView.getStudNominees.result.studNominees}"},
	};
	private static final String[][] VALIDATIONMESSAGEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessageProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessageProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessageProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessageProvider.array}", "#{DsaattachNomineeView.searchNominee.result.validationMessage}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SEARCHNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{searchNominee.authCredentials.requiresAuth}", "true"},
		{"#{searchNominee.autoRefresh}", "false"},
		{"#{searchNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:searchNominee_WSD"},
	};
	private static final String[][] GETSTUDNOMINEES_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudNominees.authCredentials.requiresAuth}", "true"},
		{"#{getStudNominees.autoRefresh}", "false"},
		{"#{getStudNominees.parameters.getStudNominees.studRefNo}", "#{DsaattachNomineeView.studentPrimaryKeys.stud_ref_no}"},
		{"#{getStudNominees.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getStudNominees_WSD"},
	};
	private static final String[][] INSERTSTUDNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{insertStudNominee.authCredentials.requiresAuth}", "true"},
		{"#{insertStudNominee.autoRefresh}", "false"},
		{"#{insertStudNominee.parameters.insertStudNominee.stud_ref_no_in}", "#{DsaattachNomineeView.studentPrimaryKeys.stud_ref_no}"},
		{"#{insertStudNominee.parameters.insertStudNominee.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertStudNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:insertStudNominee_WSD"},
	};
	private static final String[][] REMOVEALLOCATEDNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{removeAllocatedNominee.authCredentials.requiresAuth}", "true"},
		{"#{removeAllocatedNominee.parameters.removeAllocatedNominee.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{removeAllocatedNominee.autoRefresh}", "false"},
		{"#{removeAllocatedNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:removeAllocatedNominee_WSD"},
		{"#{removeAllocatedNominee.parameters.removeAllocatedNominee.stud_ref_no_in}", "#{DsaattachNomineeView.studentPrimaryKeys.stud_ref_no}"},
	};
	
	
	
	/**************************************************************************************************************************
	private static final String[][] RESETFLAGS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SEARCHNOMINEES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ATTACHNOMINEE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTATTACHNOMINEE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REMOVENOMINEE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ISDSAAPPRECORDPRESENT_PROPERTY_BINDINGS = new String[][] {
		{"#{IsDSAAppRecordPresent.authCredentials.userName}", "Administrator"},
		{"#{IsDSAAppRecordPresent.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MAINTAINNOMINEESEARCH_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainNomineeSearch.authCredentials.requiresAuth}", "true"},
	};
	*****************************************************************************************************************************/

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.setShowSearchResults(false);
		} catch (Exception e) {
			error(e);
			log(e);
		}	
		return null;
	}

	/*
	 * ******************************************************************************
	 * The following methods provide various getters and setters for the views beans,
	 * variables and services
	 * ******************************************************************************
	 */

	public com.webmethods.caf.dsa.Dsa getDsa()  {
		if (dsa == null) {
		    dsa = (com.webmethods.caf.dsa.Dsa)resolveExpression("#{Dsa}");
		}
		return dsa;
	}

	public com.webmethods.caf.dsa.DsaApplication getDsaApplication()  {
		if (dsaApplication == null) {
		    dsaApplication = (com.webmethods.caf.dsa.DsaApplication)resolveExpression("#{dsaApplication}");
		}
	
	    resolveDataBinding(DSAAPPLICATION_PROPERTY_BINDINGS, dsaApplication, "dsaApplication", false, false);
		return dsaApplication;
	}

	public com.webmethods.caf.dsa.StudentPrimaryKeys getStudentPrimaryKeys()  {
		if (studentPrimaryKeys == null) {
		    studentPrimaryKeys = (com.webmethods.caf.dsa.StudentPrimaryKeys)resolveExpression("#{studentPrimaryKeys}");
		}
	
	    resolveDataBinding(STUDENTPRIMARYKEYS_PROPERTY_BINDINGS, studentPrimaryKeys, "studentPrimaryKeys", false, false);
		return studentPrimaryKeys;
	}

	public com.webmethods.caf.dsa.ClientSideError getClientError()  {
		if (clientError == null) {
		    clientError = (com.webmethods.caf.dsa.ClientSideError)resolveExpression("#{clientError}");
		}
	
	    resolveDataBinding(CLIENTERROR_PROPERTY_BINDINGS, clientError, "clientError", false, false);
		return clientError;
	}

	public com.webmethods.caf.dsa.Nominee getNominee()  {
		if (nominee == null) {
		    nominee = (com.webmethods.caf.dsa.Nominee)resolveExpression("#{Nominee}");
		}
	
	    resolveDataBinding(NOMINEE_PROPERTY_BINDINGS, nominee, "nominee", false, false);
		return nominee;
	}

	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.Boolean getRenderAllocatedNominees()  {
		
		return renderAllocatedNominees;
	}

	public void setRenderAllocatedNominees(java.lang.Boolean renderAllocatedNominees)  {
		this.renderAllocatedNominees = renderAllocatedNominees;
	}

	public java.lang.Boolean getShowSearchResults()  {
		
		return showSearchResults;
	}

	public void setShowSearchResults(java.lang.Boolean showSearchResults)  {
		this.showSearchResults = showSearchResults;
	}

	public java.lang.Boolean getValidNomineeSearch()  {
		
		return validNomineeSearch;
	}

	public void setValidNomineeSearch(java.lang.Boolean validNomineeSearch)  {
		this.validNomineeSearch = validNomineeSearch;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC getSearchNominee()  {
		if (searchNominee == null) {
		    searchNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC)resolveExpression("#{SearchNominee}");
		}
	
	    resolveDataBinding(SEARCHNOMINEE_PROPERTY_BINDINGS, searchNominee, "searchNominee", false, false);
		return searchNominee;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetStudNominees_WSC getGetStudNominees()  {
		if (getStudNominees == null) {
		    getStudNominees = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetStudNominees_WSC)resolveExpression("#{GetStudNominees}");
		}
	
	    resolveDataBinding(GETSTUDNOMINEES_PROPERTY_BINDINGS, getStudNominees, "getStudNominees", false, false);
		return getStudNominees;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstudnominee_wsd.InsertStudNominee_WSC getInsertStudNominee()  {
		if (insertStudNominee == null) {
		    insertStudNominee = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstudnominee_wsd.InsertStudNominee_WSC)resolveExpression("#{InsertStudNominee}");
		}
	
	    resolveDataBinding(INSERTSTUDNOMINEE_PROPERTY_BINDINGS, insertStudNominee, "insertStudNominee", false, false);
		return insertStudNominee;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.RemoveAllocatedNominee_WSC getRemoveAllocatedNominee()  {
		if (removeAllocatedNominee == null) {
		    removeAllocatedNominee = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.removeallocatednominee_wsd.RemoveAllocatedNominee_WSC)resolveExpression("#{RemoveAllocatedNominee}");
		}
	
	    resolveDataBinding(REMOVEALLOCATEDNOMINEE_PROPERTY_BINDINGS, removeAllocatedNominee, "removeAllocatedNominee", false, false);
		return removeAllocatedNominee;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getNomineesProvider()  {
		if (nomineesProvider == null) {
		    nomineesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{NomineesProvider}");
		}
	
	    resolveDataBinding(NOMINEESPROVIDER_PROPERTY_BINDINGS, nomineesProvider, "nomineesProvider", false, false);
		return nomineesProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getAllocatedNomineeProvider()  {
		if (allocatedNomineeProvider == null) {
		    allocatedNomineeProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{allocatedNomineeProvider}");
		}
	
	    resolveDataBinding(ALLOCATEDNOMINEEPROVIDER_PROPERTY_BINDINGS, allocatedNomineeProvider, "allocatedNomineeProvider", false, false);
		return allocatedNomineeProvider;
	}

	public String createClientSideError() {
	    this.createMessage(this.getClientError().getTitle(), this.getClientError().getStyle(), this.getClientError().getMessage());
	    this.setIsClientSideMessageRequested(true);
		return null;
	}

	public String searchNominees() {
		
	    this.getSearchNominee().refresh();
	    if (this.getSearchNominee().getResult().isIsValid()){
		    if(this.getSearchNominee().getResult().getNominees() != null) {
		    	if (!isSearchEmpty()) {
		    		this.setShowSearchResults(true);
				} else {
					this.setShowSearchResults(false);
					this.createMessage("Maintain Nominee", "prompt", "No Nominees have been found with those search criteria");
				}
		    } else {
		    	this.setShowSearchResults(false);
		    }	    	
	    } else {
	    	this.setValidNomineeSearch(false);
			this.setShowSearchResults(false);			
	    }
	    
		return null;
	}

	public String requestAttachNominee() {
	    String nomineeId = this.getNomineeId();
	    this.getInsertStudNominee().getParameters().getInsertStudNominee().setNominee_id_in(nomineeId);
	    com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.NomineeSearchResult[] nsr = this.getSearchNominee().getResult().getNominees();
	    this.getNominee().release();
	    for(int i = 0; i < nsr.length; i++) {
	    	if(nsr[i].getNominee_id().equalsIgnoreCase(nomineeId)) {
	    		this.getNominee().setForename(nsr[i].getNominee().getForename());
	    		this.getNominee().setSurname(nsr[i].getNominee().getSurname());
	    		this.getNominee().setCompanyName(nsr[i].getNominee().getCompanyName());
	    		this.getNominee().setPayeeName(nsr[i].getNominee().getPayeeName());
	    		this.getNominee().setHouseNoName(nsr[i].getNominee().getHouseNoName());
	    		this.getNominee().setAddr1(nsr[i].getNominee().getAddr1());
	    		this.getNominee().setAddr2(nsr[i].getNominee().getAddr2());
	    		this.getNominee().setAddr3(nsr[i].getNominee().getAddr3());
	    		this.getNominee().setAddr4(nsr[i].getNominee().getAddr4());
	    		this.getNominee().setPostCode(nsr[i].getNominee().getPostCode());
	    		this.getNominee().setTeleNo(nsr[i].getNominee().getTeleNo());
	    		this.getNominee().setPaymentMethod(nsr[i].getNominee().getPaymentMethod());
	    		this.getNominee().setBankAccount(nsr[i].getNominee().getBankAccount());
	    		this.getNominee().setSortCode(nsr[i].getNominee().getSortCode());
	    	}
	    }
	    
		return null;
	}

	public String attachNominee() {
	    this.getInsertStudNominee().refresh();
	    this.getGetStudNominees().refresh();
	    
		return null;
	}

	public String removeNominee() {
	    String nomineeId = this.getNomineeId();
	    this.getRemoveAllocatedNominee().getParameters().getRemoveAllocatedNominee().setNom_id_in(nomineeId);
		this.getRemoveAllocatedNominee().refresh();
		this.searchForStudNominees();
	    
		return null;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessageProvider()  {
		if (validationMessageProvider == null) {
		    validationMessageProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessageProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGEPROVIDER_PROPERTY_BINDINGS, validationMessageProvider, "validationMessageProvider", false, false);
		return validationMessageProvider;
	}

	public String resetFlags() {
		this.setValidNomineeSearch(true);
		this.setShowSearchResults(false);			
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.searchForStudNominees();
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetClientSideMessages();
		this.resetServiceErrors();
	}

	/*
	 * ******************************************************************************
	 * The following methods provide various processsing operations for the view
	 * ******************************************************************************
	 */

	/**
	 * @return
	 */
	private boolean isSearchEmpty() {
		boolean isEmpty = true;
		if(this.getSearchNominee().getResult().getNominees() != null) {
			if(  this.getSearchNominee().getResult().getNominees()[0] != null
					&& this.getSearchNominee().getResult().getNominees()[0].getNominee_id() != null ) {
				isEmpty = false;
			}
		}
		return isEmpty;
	}

	private void searchForStudNominees() {
		this.getGetStudNominees().refresh();
	    com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.StudNominee sn[] = this.getGetStudNominees().getResult().getStudNominees();
	    if(sn == null || sn[0] == null || sn[0].getNominee_id() == null || sn[0].getNominee_id().length() == 0) {
	    	this.setRenderAllocatedNominees(false);
	    } else {
	    	this.setRenderAllocatedNominees(true);
	    }
	}

	/**
	 * This method clears the error output fields of any appropriate services
	 */
	private void resetServiceErrors() {
		this.getGetStudNominees().getResult().setError_boolean("false");
		this.getGetStudNominees().getResult().setError_text(null);
		this.getInsertStudNominee().getResult().setError_boolean("false");
		this.getInsertStudNominee().getResult().setError_text(null);
		this.getRemoveAllocatedNominee().getResult().setError_boolean("false");
		this.getRemoveAllocatedNominee().getResult().setError_text(null);
		this.getSearchNominee().getResult().setError_boolean("false");
		this.getSearchNominee().getResult().setError_text(null);
	}

	/**
	 * @return nomineeId
	 */
	private String getNomineeId() {
		return PortalServlet.getCurrentRequest().getParameter("nomineeId");
	}

	/**
	 * This method is used to create the java script tag from the three
	 * parameters
	 * 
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
	 * This method clears the fields used for creating client side messages
	 */
	private void resetClientSideMessages() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.setIsClientSideMessageRequested(false);
	}

}