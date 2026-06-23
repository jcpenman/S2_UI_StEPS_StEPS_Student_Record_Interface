/**
 * 
 */
package com.webmethods.caf.caseworkernotes;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.STEPS_UI_CaseWorkerNotes.SearchCriteria;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author John
 *
 */



@ManagedBean(name = "CaseworkernotesDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Caseworkernotes/default", beanType = BeanType.PAGE)
public class CaseworkernotesDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.caseworkernotes.Caseworkernotes caseworkernotes = null;
	private java.lang.String stud_ref_no;
	private java.lang.String sensitiveReason;
	private java.lang.Boolean showNotesTable;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.caseworkernotes.ClientSideError clientSideError = null;
	private com.webmethods.caf.caseworkernotes.Transaction transaction = null;
	private com.webmethods.caf.caseworkernotes.AllCaseNotes allCaseNotes = null;
	private com.webmethods.caf.caseworkernotes.CaseNote selectedNote = null;
	private java.util.ArrayList<java.lang.String[]> caseNoteTypes = null;
	
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getAvailableSessions = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.AddCaseNotes_WSC addCaseNotes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.DeleteCaseNotes_WSC deleteCaseNotes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.GetCaseNotes_WSC getCaseNotes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.GetProblemCase_WSC getProblemCase = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.SetCaseNote_WSC setCaseNote = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setproblemcase_wsd.SetProblemCase_WSC setProblemCase = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.validatecasenote_wsd.ValidateCaseNote_WSC validateCaseNote = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availSessProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider caseNoteTypeProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider caseNotesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SELECTEDNOTE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CASENOTETYPES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ALLCASENOTES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REFRESH_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] AVAILSESSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{availSessProvider.rowVariable}", "availableSession"},
		{"#{availSessProvider.valueBinding}", "#{availableSession.value}"},
		{"#{availSessProvider.labelBinding}", "#{availableSession.label}"},
		{"#{availSessProvider.array}", "#{CaseworkernotesDefaultviewView.getAvailableSessions.result.availableSessions}"},
	};
	private static final String[][] CASENOTETYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{caseNoteTypeProvider.rowVariable}", "caseNoteType"},
		{"#{caseNoteTypeProvider.valueBinding}", "#{caseNoteType[0]}"},
		{"#{caseNoteTypeProvider.labelBinding}", "#{caseNoteType[1]}"},
		{"#{caseNoteTypeProvider.list}", "#{CaseworkernotesDefaultviewView.caseNoteTypes}"},
	};
	private static final String[][] CASENOTESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{caseNotesProvider.rowType}", "com.webmethods.caf.caseworkernotes.CaseNote"},
		{"#{caseNotesProvider.rowVariable}", "note"},
		{"#{caseNotesProvider.rowIdBinding}", "#{note.id}"},
		{"#{caseNotesProvider.list}", "#{CaseworkernotesDefaultviewView.allCaseNotes.notes}"},
	};
	private static final String[][] GETCASENOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{getCaseNotes.authCredentials.requiresAuth}", "true"},
		{"#{getCaseNotes.autoRefresh}", "false"},
		{"#{getCaseNotes.parameters.getCaseNotes.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
		{"#{getCaseNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:getCaseNotes_WSD"},
		{"#{getCaseNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCaseNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
	};
	private static final String[][] GETAVAILABLESESSIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAvailableSessions.authCredentials.requiresAuth}", "true"},
		{"#{getAvailableSessions.autoRefresh}", "false"},
		{"#{getAvailableSessions.parameters.getAvailableSessions.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
		{"#{getAvailableSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getAvailableSessions_WSD"},
		{"#{getAvailableSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAvailableSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETCASENOTE_PROPERTY_BINDINGS = new String[][] {
		{"#{setCaseNote.authCredentials.requiresAuth}", "true"},
		{"#{setCaseNote.autoRefresh}", "false"},
		{"#{setCaseNote.parameters.setCaseNotes.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
		{"#{setCaseNote.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:setCaseNote_WSD"},
		{"#{setCaseNote.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setCaseNote.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] SETPROBLEMCASE_PROPERTY_BINDINGS = new String[][] {
		{"#{setProblemCase.authCredentials.requiresAuth}", "true"},
		{"#{setProblemCase.parameters.setProblemCase.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
		{"#{setProblemCase.parameters.setProblemCase.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setProblemCase.autoRefresh}", "false"},
		{"#{setProblemCase.parameters.setProblemCase.problem_case_in}", "#{CaseworkernotesDefaultviewView.getProblemCase.result.problem_case_out}"},
		{"#{setProblemCase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:setProblemCase_WSD"},
		{"#{setProblemCase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setProblemCase.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATECASENOTE_PROPERTY_BINDINGS = new String[][] {
		{"#{validateCaseNote.authCredentials.requiresAuth}", "true"},
		{"#{validateCaseNote.autoRefresh}", "false"},
		{"#{validateCaseNote.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:validateCaseNote_WSD"},
		{"#{validateCaseNote.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{validateCaseNote.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] DELETECASENOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteCaseNotes.authCredentials.requiresAuth}", "true"},
		{"#{deleteCaseNotes.autoRefresh}", "false"},
		{"#{deleteCaseNotes.parameters.deleteCaseNotes.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{deleteCaseNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:deleteCaseNotes_WSD"},
		{"#{deleteCaseNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteCaseNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] ADDCASENOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{addCaseNotes.authCredentials.requiresAuth}", "true"},
		{"#{addCaseNotes.parameters.addCaseNotes.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
		{"#{addCaseNotes.autoRefresh}", "false"},
		{"#{addCaseNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:addCaseNotes_WSD"},
		{"#{addCaseNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addCaseNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETPROBLEMCASE_PROPERTY_BINDINGS = new String[][] {
		{"#{getProblemCase.authCredentials.requiresAuth}", "true"},
		{"#{getProblemCase.parameters.getProblemCase.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
		{"#{getProblemCase.autoRefresh}", "false"},
		{"#{getProblemCase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:getProblemCase_WSD"},
		{"#{getProblemCase.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProblemCase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private java.util.ArrayList<java.lang.String[]> searchNoteTypes = null;
	private static final String[][] SEARCHNOTETYPES_PROPERTY_BINDINGS = new String[][] {
		
	};
	private java.util.ArrayList<java.lang.String[]> allNotesTypes = null;
	private static final String[][] ALLNOTESTYPES_PROPERTY_BINDINGS = new String[][] {
		
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider allNotesTypesProvider = null;
	private static final String[][] ALLNOTESTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{allNotesTypesProvider.rowVariable}", "allNotesType"},
		{"#{allNotesTypesProvider.valueBinding}", "#{allNotesType[0]}"},
		{"#{allNotesTypesProvider.labelBinding}", "#{allNotesType[1]}"},
		{"#{allNotesTypesProvider.list}", "#{CaseworkernotesDefaultviewView.allNotesTypes}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider searchNoteTypeProvider = null;
	private static final String[][] SEARCHNOTETYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{searchNoteTypeProvider.rowVariable}", "searchNoteType"},
		{"#{searchNoteTypeProvider.valueBinding}", "#{searchNoteType[0]}"},
		{"#{searchNoteTypeProvider.labelBinding}", "#{searchNoteType[1]}"},
		{"#{searchNoteTypeProvider.list}", "#{CaseworkernotesDefaultviewView.searchNoteTypes}"},
	};
	private java.util.ArrayList<java.lang.String[]> searchCreatedBy = null;
	private static final String[][] SEARCHCREATEDBY_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider searchCreatedByProvider = null;
	private static final String[][] SEARCHCREATEDBYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{searchCreatedByProvider.rowVariable}", "searchCreatedBy"},
		{"#{searchCreatedByProvider.valueBinding}", "#{searchCreatedBy[0]}"},
		{"#{searchCreatedByProvider.labelBinding}", "#{searchCreatedBy[1]}"},
		{"#{searchCreatedByProvider.list}", "#{CaseworkernotesDefaultviewView.searchCreatedBy}"},
	};
	private transient caf.war.STEPS_UI_CaseWorkerNotes.SearchCriteria searchCriteria = null;
	private static final String[][] SEARCHCRITERIA_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.SearchCaseNotes_WSC searchCaseNotes = null;
	private static final String[][] SEARCHCASENOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{searchCaseNotes.authCredentials.authenticationMethod}", "1"},
		{"#{searchCaseNotes.authCredentials.requiresAuth}", "true"},
		{"#{searchCaseNotes.autoRefresh}", "false"},
		{"#{searchCaseNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CaseNotes.WSD:searchCaseNotes_WSD"},
		{"#{searchCaseNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{searchCaseNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{searchCaseNotes.parameters.searchCaseNotes.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
	};

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.initialiseVariables();
		    this.updateVariables();
		    this.refreshServices();
		    this.determineNoteTypes();
		    
		    //This function will merge old and new case notes types. Only the new ones are to be used in ADD CASE NOTE process. CR 126.
		    this.determineAllNoteTypes();
		    //log("size of all notes type list" + this.getAllNotesTypes().size());
		    //log("size of all notes type list provider" + this.getAllNotesTypesProvider().getList().size());
		    
		    //This function will generate a dynamic list for search note types. CR 126. Moved to beforerenderresponse.
		    //this.determinSearchNoteTypes();
		    //log("size of all notes type list provider" + this.getAllNotesTypesProvider().getList().size());
		    
		    this.refreshNotes();
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
	    return null;
	}


	public com.webmethods.caf.caseworkernotes.Caseworkernotes getCaseworkernotes()  {
		if (caseworkernotes == null) {
		    caseworkernotes = (com.webmethods.caf.caseworkernotes.Caseworkernotes)resolveExpression("#{Caseworkernotes}");
		}
		return caseworkernotes;
	}

	public java.lang.String getStud_ref_no()  {
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getSensitiveReason()  {
		return sensitiveReason;
	}

	public void setSensitiveReason(java.lang.String sensitiveReason)  {
		this.sensitiveReason = sensitiveReason;
	}

	public java.lang.Boolean getIsClientSideMessageRequested()  {
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.caseworkernotes.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.caseworkernotes.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.util.ArrayList<java.lang.String[]> getCaseNoteTypes()  {
		if (caseNoteTypes == null) {
			caseNoteTypes = new java.util.ArrayList<java.lang.String[]>();
		}
	
	    resolveDataBinding(CASENOTETYPES_PROPERTY_BINDINGS, caseNoteTypes, "caseNoteTypes", false, false);
		return caseNoteTypes;
	}

	public java.lang.Boolean getShowNotesTable()  {
		return showNotesTable;
	}

	public void setShowNotesTable(java.lang.Boolean showNotesTable)  {
		this.showNotesTable = showNotesTable;
	}
	
	public com.webmethods.caf.caseworkernotes.AllCaseNotes getAllCaseNotes()  {
		if (allCaseNotes == null) {
		    allCaseNotes = (com.webmethods.caf.caseworkernotes.AllCaseNotes)resolveExpression("#{AllCaseNotes}");
		}
	
	    resolveDataBinding(ALLCASENOTES_PROPERTY_BINDINGS, allCaseNotes, "allCaseNotes", false, false);
		return allCaseNotes;
	}

	public CaseNote getSelectedNote()  {
		if (selectedNote == null) {
		    selectedNote = (com.webmethods.caf.caseworkernotes.CaseNote)resolveExpression("#{SelectedNote}");
		}
	
	    resolveDataBinding(SELECTEDNOTE_PROPERTY_BINDINGS, selectedNote, "selectedNote", false, false);
		return selectedNote;
	}
	
	
	public void setSelectedNote(CaseNote selectedNote) {
		this.selectedNote = selectedNote;
	}

	public com.webmethods.caf.caseworkernotes.Transaction getTransaction()  {
		if (transaction == null) {
		    transaction = (com.webmethods.caf.caseworkernotes.Transaction)resolveExpression("#{Transaction}");
		}
	
	    resolveDataBinding(TRANSACTION_PROPERTY_BINDINGS, transaction, "transaction", false, false);
		return transaction;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC getGetAvailableSessions()  {
		if (getAvailableSessions == null) {
		    getAvailableSessions = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GetAvailableSessions_WSC)resolveExpression("#{GetAvailableSessions}");
		}
	
	    resolveDataBinding(GETAVAILABLESESSIONS_PROPERTY_BINDINGS, getAvailableSessions, "getAvailableSessions", false, false);
		return getAvailableSessions;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.GetCaseNotes_WSC getGetCaseNotes()  {
		if (getCaseNotes == null) {
		    getCaseNotes = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.GetCaseNotes_WSC)resolveExpression("#{GetCaseNotes}");
		}
	
	    resolveDataBinding(GETCASENOTES_PROPERTY_BINDINGS, getCaseNotes, "getCaseNotes", false, false);
		return getCaseNotes;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.SetCaseNote_WSC getSetCaseNote()  {
		if (setCaseNote == null) {
		    setCaseNote = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.SetCaseNote_WSC)resolveExpression("#{SetCaseNote}");
		}
	
	    resolveDataBinding(SETCASENOTE_PROPERTY_BINDINGS, setCaseNote, "setCaseNote", false, false);
		return setCaseNote;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.AddCaseNotes_WSC getAddCaseNotes()  {
		if (addCaseNotes == null) {
		    addCaseNotes = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.AddCaseNotes_WSC)resolveExpression("#{AddCaseNotes}");
		}
	
	    resolveDataBinding(ADDCASENOTES_PROPERTY_BINDINGS, addCaseNotes, "addCaseNotes", false, false);
		return addCaseNotes;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.DeleteCaseNotes_WSC getDeleteCaseNotes()  {
		if (deleteCaseNotes == null) {
		    deleteCaseNotes = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.deletecasenotes_wsd.DeleteCaseNotes_WSC)resolveExpression("#{DeleteCaseNotes}");
		}
	
	    resolveDataBinding(DELETECASENOTES_PROPERTY_BINDINGS, deleteCaseNotes, "deleteCaseNotes", false, false);
		return deleteCaseNotes;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.validatecasenote_wsd.ValidateCaseNote_WSC getValidateCaseNote()  {
		if (validateCaseNote == null) {
		    validateCaseNote = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.validatecasenote_wsd.ValidateCaseNote_WSC)resolveExpression("#{ValidateCaseNote}");
		}
	
	    resolveDataBinding(VALIDATECASENOTE_PROPERTY_BINDINGS, validateCaseNote, "validateCaseNote", false, false);
		return validateCaseNote;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.GetProblemCase_WSC getGetProblemCase()  {
		if (getProblemCase == null) {
		    getProblemCase = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getproblemcase_wsd.GetProblemCase_WSC)resolveExpression("#{GetProblemCase}");
		}
	
	    resolveDataBinding(GETPROBLEMCASE_PROPERTY_BINDINGS, getProblemCase, "getProblemCase", false, false);
		return getProblemCase;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setproblemcase_wsd.SetProblemCase_WSC getSetProblemCase()  {
		if (setProblemCase == null) {
		    setProblemCase = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setproblemcase_wsd.SetProblemCase_WSC)resolveExpression("#{SetProblemCase}");
		}
	
	    resolveDataBinding(SETPROBLEMCASE_PROPERTY_BINDINGS, setProblemCase, "setProblemCase", false, false);
		return setProblemCase;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailSessProvider()  {
		if (availSessProvider == null) {
		    availSessProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AvailSessProvider}");
		}
	
	    resolveDataBinding(AVAILSESSPROVIDER_PROPERTY_BINDINGS, availSessProvider, "availSessProvider", false, false);
		return availSessProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCaseNotesProvider()  {
		if (caseNotesProvider == null) {
		    caseNotesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CaseNotesProvider}");
		}
	
	    resolveDataBinding(CASENOTESPROVIDER_PROPERTY_BINDINGS, caseNotesProvider, "caseNotesProvider", false, false);
		return caseNotesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCaseNoteTypeProvider()  {
		if (caseNoteTypeProvider == null) {
		    caseNoteTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CaseNoteTypeProvider}");
		}
	
	    resolveDataBinding(CASENOTETYPEPROVIDER_PROPERTY_BINDINGS, caseNoteTypeProvider, "caseNoteTypeProvider", false, false);
		return caseNoteTypeProvider;
	}

	public String createClientSideError() {
	    this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
		return null;
	}

	/**
	 * Action method.
	 * This method allows a user to toggle the Sensitive Case flag. The reason given will then be added as a case note to the students record.
	 */
	public String updateProblemCase() {
		if(this.getSensitiveReason().length() > 0 && this.getSensitiveReason().length() <= 200) {
			this.addProblemCaseToggleNote();
			this.invokeAndRefreshProblemCase();
		    this.refreshNotes();
		} else {
			this.createMessage("Case Notes", "error", "Reason must be greater than 0 and less that 200 characters");
		}
	    this.setSensitiveReason("");
	    this.getGetProblemCase().refresh();
	    
		return null;
	}

	/**
	 * Action method.
	 * This method is used to initialise the selectedCaseNote managed bean with default data for adding a new note.
	 */
	public String requestAddNote() {
		this.initialiseTransaction(this.getTransactionType());
		this.createNewNote();
		
		return null;
	}

	
	/**
	 * Action method.
	 * This method copies the data from the selected note to the selectedNote managed bean so the user can edit the details.
	 */
	public String requestSelectedNote() {
		this.initialiseTransaction(this.getTransactionType());
		this.retreiveExistingNote();

		return null;
	}

	
	/**
	 * Action method.
	 * This method will perform the chosen transaction on the Students case notes. It will invoke the validation service, and if valid, will invoke the setter or insert service as appropriate.
	 */
	public String performTransaction() {
		if(this.getTransaction().getType().equalsIgnoreCase("ADD")) {
			this.updateAddCaseNote();
	    	this.validateAndPerformTransaction(this.getAddCaseNotes());
	    } else if(this.getTransaction().getType().equalsIgnoreCase("EDIT")) {
	    	this.updateSetCaseNote();
	    	this.validateAndPerformTransaction(this.getSetCaseNote());
	    } else { // if(this.getTransaction().getType().equalsIgnoreCase("DELETE"))
	    	this.updateDeleteCaseNote();			
		    this.getDeleteCaseNotes().refresh();
			this.refreshNotes();
	    }
	    this.determinSearchNoteTypes();
	    this.determinCreatedBy();
		this.getTransaction().setIsTransactionComplete(true);
	    
		
		return null;
	}

	
	public String refresh() {
	    resolveDataBinding(REFRESH_PROPERTY_BINDINGS, this, "refresh.this", true, false);
	    this.getGetProblemCase().refresh();
		return null;
	}

	/**
	 * Action method.
	 * This method will clear the validationMessages array and set the Transaction.IsValid flag to true
	 */
	public String clearValidationMessages() {
		this.getTransaction().getValidationMessages().clear();		
		return null;
	}
	
	

	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the case note getters 
	 * service if the last request was synchronise and synchronising the managed beans where appropriate.
	 */
	@Override
	protected void beforeRenderResponse() {
		this.updateVariables();
		if(this.isNotAsyncCall()){
			this.refreshNotes();
			
			
			this.determinSearchNoteTypes();//CR 126.
			this.determinCreatedBy();//CR 126.
			
			if(this.getSearchCriteria()==null){//CR 126
				this.searchCriteria= new SearchCriteria();
			}
			this.clearSearchCriteria();//CR 126.
			
			// CR527
			try {
				this.getSelectAllFromFutureReviewReason().refresh();
				this.getSelectAllFromFutureReview().refresh();
			}
			catch (Exception e) {
				log("Error with initialise of Future Review: " + e.getMessage());
			}
	
		}
		//log("size of search notes type list" + this.getSearchCreatedBy().size());
		this.checkNotesExist();
		
		this.checkFutureReviewsExist();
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
	 * Get passed CaseNoteId from control parameter
	 */
	private String getSelectedNoteId(){
		return PortalServlet.getCurrentRequest().getParameter("CaseNoteId");		
	}

	/**
	 * Get passed Transaction Type from control parameter
	 */
	private String getTransactionType(){
		return PortalServlet.getCurrentRequest().getParameter("transactionType");		
	}

	/**
	 * This method updates the selectedNote managed bean with default data. This is used for adding a new note to a Students record.
	 */
	private void createNewNote() {
		this.getSelectedNote().setId("");
		this.getSelectedNote().setNotes_date(this.determineTodaysDate());
		this.getSelectedNote().setSession_code(this.determineLatestSession());
		this.getSelectedNote().setNotes_type("PROGEN");
		this.getSelectedNote().setNotes_text("");
		this.getSelectedNote().setCreated_by(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		this.getSelectedNote().setLast_updated_by(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		this.getSelectedNote().setLast_updated_on(this.determineTodaysDate());
	}

	
	/**
	 * This method updates a blank selected note entry and updates it with details for a Sensitive Case update.
	 */
	private void createProblemCaseUpdateNote() {
		this.getSelectedNote().setNotes_type("SYS VALIDATION");
		this.getSelectedNote().setLast_updated_by("SGAS");
		this.getSelectedNote().setNotes_text(this.determineProblemcaseNotesText());
	}

	/**
	 * This method copies the selected note from the AllCaseNotes list to the selectedNote managed bean for editing by the user.
	 * 
	 * Note : This method also removes all return carriages if it is called during an EDIT transaction. This is to remove ones that were added to format the text for display in the UI.
	 */
	private void retreiveExistingNote() {
		this.setSelectedNote(this.getAllCaseNotes().getCaseNote(this.getSelectedNoteId()));
		if (this.getTransaction().getType().equalsIgnoreCase("EDIT")) {
			this.getSelectedNote().setNotes_text(this.unformatNotesText(this.getSelectedNote().getNotes_text()));
			this.getSelectedNote().setLast_updated_by(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		}
	}	
	
	/**
	 * This method resets the transaction managed bean and then sets the Transaction type to the type retrieved from the current request.
	 * @param transactionType
	 */
	private void initialiseTransaction(String transactionType) {
		this.getTransaction().release();
		this.getTransaction().setType(transactionType);
	}

	/**
	 * This method validates the data for the transaction and, if valid, invokes the appropriate service depending on the transaction type.
	 * @param service
	 */
	private void validateAndPerformTransaction(com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider service) {
		this.validateTransaction();
		if (this.getTransaction().getIsValidNote()){
			service.refresh();
			this.refreshNotes();
		} else {
			this.collectValidationMessages();								
		}
	}

	/**
	 * This method moves the data for the transaction to the validation service parameters and invokes it.. If the data is invalid, it updates the validation messages to the list for display.
	 */
	private void validateTransaction() {
		this.updateValidateCaseNote();
		this.getValidateCaseNote().refresh();
		this.getTransaction().setIsValidNote(this.getValidateCaseNote().getResult().isIsValid());
	}

	/**
	 * This method clears the validation messages list and adds new validation messages from the validation service to the list.
	 */
	private void collectValidationMessages() {
		String[] validationMessages = this.getValidateCaseNote().getResult().getValidationMessages();
		this.getTransaction().getValidationMessages().clear();
		for (int i = 0; i < validationMessages.length; i++){
			this.getTransaction().getValidationMessages().add(validationMessages[i]);
		}
	}	
	
	/**
	 * This method performs all the functions to update the Students case notes with the reason for the Problem Case toggle.
	 */
	private void addProblemCaseToggleNote() {
		this.initialiseTransaction("ADD");
		this.createNewNote();
		this.createProblemCaseUpdateNote();
		this.performTransaction();
	}

	/**
	 * This method invokes the setter service for the Problem Case flag and refreshes the portlets data.
	 */
	private void invokeAndRefreshProblemCase() {
		this.getSetProblemCase().refresh();
		this.getGetProblemCase().refresh();
	}

	/**
	 * This method moves data from the selectedNote managed bean to the addCaseNote service parameters.
	 */
	private void updateAddCaseNote() {
		com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.addcasenotes_wsd.CaseNote newCaseNote = this.getAddCaseNotes().getParameters().getAddCaseNotes().getNewCaseNote();
		newCaseNote.setId(this.getSelectedNote().getId());
		newCaseNote.setSession_code(this.getSelectedNote().getSession_code());
		newCaseNote.setNotes_date(this.getSelectedNote().getNotes_date());
		newCaseNote.setCreated_by(this.getSelectedNote().getCreated_by());
		newCaseNote.setLast_updated_by(this.getSelectedNote().getLast_updated_by());
		newCaseNote.setLast_updated_on(this.getSelectedNote().getLast_updated_on());
		newCaseNote.setNotes_type(this.getSelectedNote().getNotes_type());
		newCaseNote.setNotes_text(this.getSelectedNote().getNotes_text());
	}

	/**
	 * This method moves data from the selectedNote managed bean to the setCaseNote service parameters.
	 */
	private void updateSetCaseNote() {
		com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.setcasenote_wsd.CaseNote amendedCaseNote = this.getSetCaseNote().getParameters().getSetCaseNotes().getAmendedCaseNote();
		amendedCaseNote.setId(this.getSelectedNote().getId());
		amendedCaseNote.setSession_code(this.getSelectedNote().getSession_code());
		amendedCaseNote.setNotes_date(this.getSelectedNote().getNotes_date());
		amendedCaseNote.setCreated_by(this.getSelectedNote().getCreated_by());
		amendedCaseNote.setLast_updated_by(this.getSelectedNote().getLast_updated_by());
		amendedCaseNote.setLast_updated_on(this.getSelectedNote().getLast_updated_on());
		amendedCaseNote.setNotes_type(this.getSelectedNote().getNotes_type());
		amendedCaseNote.setNotes_text(this.getSelectedNote().getNotes_text());
	}

	/**
	 * This method moves data from the selectedNote managed bean to the deleteCaseNote service parameters.
	 */
	private void updateDeleteCaseNote() {
		this.getDeleteCaseNotes().getParameters().getDeleteCaseNotes().setId_in(this.getSelectedNote().getId());
	}	
	
	/**
	 * This method moves data from the selectedNote managed bean to the validateCaseNote service parameters.
	 */
	private void updateValidateCaseNote() {
		com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.validatecasenote_wsd.CaseNote validateCaseNote = this.getValidateCaseNote().getParameters().getValidateCaseNote().getValidateCaseNote();
		validateCaseNote.setId(this.getSelectedNote().getId());
		validateCaseNote.setNotes_date(this.getSelectedNote().getNotes_date());
		validateCaseNote.setSession_code(this.getSelectedNote().getSession_code());
		validateCaseNote.setCreated_by(this.getSelectedNote().getCreated_by());
		validateCaseNote.setLast_updated_by(this.getSelectedNote().getLast_updated_by());
		validateCaseNote.setLast_updated_on(this.getSelectedNote().getLast_updated_on());
		validateCaseNote.setNotes_type(this.getSelectedNote().getNotes_type());
		validateCaseNote.setNotes_text(this.getSelectedNote().getNotes_text());
	}	
	
	/**
	 * This method checks the list of notes returned from the getCaseNotes service and sets the showNotesTable boolean if the list is empty.
	 */
	private void checkNotesExist() {
		if(((this.getAllCaseNotes().getNotes() == null)) || (this.getAllCaseNotes().getNotes().size() < 2 && 
	    		(this.getAllCaseNotes().getNotes().get(0).getNotes_date() == null ||
					this.getAllCaseNotes().getNotes().get(0).getNotes_date().equalsIgnoreCase("")))) {
			this.setShowNotesTable(false);
		} else {
			this.setShowNotesTable(true);
		}
	}

	/**
	 * This utility method is used to determine the Students latest session.
	 */
	private String determineLatestSession() {
		String sessionCode = "";
		Integer session = 0;
		com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GenericDD[] availableSessions = this.getGetAvailableSessions().getResult().getAvailableSessions();
		for(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getavailablesessions_wsd.GenericDD sessionDD : availableSessions) {
			if(session < Integer.parseInt(sessionDD.getValue())) {
				sessionCode = sessionDD.getValue();
			}
			session = Integer.parseInt(sessionDD.getValue());
		}
		return sessionCode;
	}

	/**
	 * This utility method is used to clear and re-populate the CaseNotesType list. Method is commented to include new LOV for notes type. CR 126.
	 */
	/*private void determineNoteTypes() {
		this.getCaseNoteTypes().clear();
	    this.getCaseNoteTypes().add(new String[] {"SYS VALIDATION", "System Validation", "Validation performed by the system during processing Application or Correspondence"});
		this.getCaseNoteTypes().add(new String[] {"CW VALIDATION", "Caseworker", "Validation or miscellaneous notes added by a caseworker"});
		this.getCaseNoteTypes().add(new String[] {"TELEPHONE", "Telephone Call", "Note regarding incoming/outgoing telephone call"});
		this.getCaseNoteTypes().add(new String[] {"EMAIL", "Email", "Note regarding incoming/outgoing email"});
		this.getCaseNoteTypes().add(new String[] {"CORRES", "Written Correspondence", "Note regarding incoming/outgoing written correspondence"});
		this.getCaseNoteTypes().add(new String[] {"FAX", "Fax Correspondence", "Note regarding incoming/outgoing fax"});
		this.getCaseNoteTypes().add(new String[] {"RAG", "RAG", "Notes concerning a RAG complaint"});
		this.getCaseNoteTypes().add(new String[] {"MANAGE", "Management Note", "Notes concerning a management decision"});
		this.getCaseNoteTypes().add(new String[] {"OVERPAYMENT", "Overpayment", "Notes concerning a students overpayment"});
	}*/
	
	
	//The list now contains new list of notes type as part of CR 126.
	private void determineNoteTypes() {
		this.getCaseNoteTypes().clear();
		
		this.getCaseNoteTypes().add(new String[] {"AWARD", "Award", "Notes concerning a students award"});
		this.getCaseNoteTypes().add(new String[] {"EVIDENCE", "Evidence", "Notes concerning a students evidence"});
		this.getCaseNoteTypes().add(new String[] {"INCOME", "Income", "Notes concerning a students income"});
		this.getCaseNoteTypes().add(new String[] {"MANAGE", "Management Note", "Notes concerning a management decision"});
		this.getCaseNoteTypes().add(new String[] {"ONLINE", "Online", "Notes concerning a students online account"});
		this.getCaseNoteTypes().add(new String[] {"OVERPAYMENT", "Overpayment", "Notes concerning a students overpayment"});
		this.getCaseNoteTypes().add(new String[] {"PROGEN", "Processing/General", "Notes concerning General Processing of the case"});
		this.getCaseNoteTypes().add(new String[] {"RAG", "RAG/Complaint", "Notes concerning a RAG complaint"});
		this.getCaseNoteTypes().add(new String[] {"RESIDENCE", "Residence", "Notes concerning a students residence"});
		this.getCaseNoteTypes().add(new String[] {"SYS VALIDATION", "System Validation", "Validation performed by the system during processing Application or Correspondence"});
		this.getCaseNoteTypes().add(new String[] {"TELEPHONE", "Telephone Call", "Note regarding incoming/outgoing telephone call"});
		
	}
	
	private void determineAllNoteTypes() {
		this.getAllNotesTypes().clear();
		
		//These note types existed before search function and will remain after search function is added.(common note types from old and new one.) CR126
		this.getAllNotesTypes().add(new String[] {"SYS VALIDATION", "System Validation", "Validation performed by the system during processing Application or Correspondence"});
		this.getAllNotesTypes().add(new String[] {"TELEPHONE", "Telephone Call", "Note regarding incoming/outgoing telephone call"});
		this.getAllNotesTypes().add(new String[] {"MANAGE", "Management Note", "Notes concerning a management decision"});
		this.getAllNotesTypes().add(new String[] {"RAG", "RAG/Complaint", "Notes concerning a RAG complaint"});
		this.getAllNotesTypes().add(new String[] {"OVERPAYMENT", "Overpayment", "Notes concerning a students overpayment"});
		
		//These note types are new ones added as part of search function CR. (new note types added.) CR 126.
		this.getAllNotesTypes().add(new String[] {"AWARD", "Award", "Notes concerning a students award"});
		this.getAllNotesTypes().add(new String[] {"EVIDENCE", "Evidence", "Notes concerning a students evidence"});
		this.getAllNotesTypes().add(new String[] {"INCOME", "Income", "Notes concerning a students income"});
		this.getAllNotesTypes().add(new String[] {"ONLINE", "Online", "Notes concerning a students online account"});
		this.getAllNotesTypes().add(new String[] {"RESIDENCE", "Residence", "Notes concerning a students residence"});
		this.getAllNotesTypes().add(new String[] {"PROGEN", "Processing/General", "Notes concerning General Processing of the case"});
		this.getAllNotesTypes().add(new String[] {"SYS LOAN VALIDATION", "System Loan Validation", "Validation performed by the system during processing Loan Application"});

		//These note types are removed after case notes search function added. No new notes created with these note type.(Old note type removed.) CR 126.
		this.getAllNotesTypes().add(new String[] {"CW VALIDATION", "Caseworker", "Validation or miscellaneous notes added by a caseworker"});
		this.getAllNotesTypes().add(new String[] {"EMAIL", "Email", "Note regarding incoming/outgoing email"});
		this.getAllNotesTypes().add(new String[] {"CORRES", "Written Correspondence", "Note regarding incoming/outgoing written correspondence"});
		this.getAllNotesTypes().add(new String[] {"FAX", "Fax Correspondence", "Note regarding incoming/outgoing fax"});
	}
	
		
	/**
	 * This method generates dynamic search note types list for search function. CR 126.
	 */
	private void determinSearchNoteTypes(){
		this.getSearchNoteTypes().clear();
		//this.getGetCaseNotes().refresh();
		com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.CaseNote[] studentsNotes = this.getGetCaseNotes().getResult().getCaseNotes();
		//log("Inside determinSearchNoteTypes " +studentsNotes.length);
		for (int i = 0; i < studentsNotes.length; i++) {
			if (studentsNotes[i] != null) {
				
					String newNote= studentsNotes[i].getNotes_type();
					//log("**********Iteration " + i + "   *************Note type " + newNote);
					
					if(this.getSearchNoteTypes().size()==0){
						//log("Adding first element in search list");
						this.getSearchNoteTypes().add(new String[]{newNote,this.getTypeText(newNote),this.getTooltipText(newNote)});
					}
					String appendNote = null;
					for(String[] a:this.getSearchNoteTypes()){
						if(a[0].equalsIgnoreCase(newNote)){
							//log("Not adding this one.");
							appendNote="No";
							break;
						}
						else{
							//log("Adding this one.");
							appendNote="Yes";
						}
					}
					if(appendNote.equalsIgnoreCase("Yes")){
						this.getSearchNoteTypes().add(new String[]{newNote,this.getTypeText(newNote),this.getTooltipText(newNote)});
					}
			}
		}
		
		
	}
	
	
	/**
	 * 
	 */
	private void determinCreatedBy(){
		this.getSearchCreatedBy().clear();
		
		//this.getGetCaseNotes().refresh();
		com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.CaseNote[] studentsNotes = this.getGetCaseNotes().getResult().getCaseNotes();
		//log("Inside determinCreatedBy " +studentsNotes.length);
		for (int i = 0; i < studentsNotes.length; i++) {
			if (studentsNotes[i] != null) {
		
				String newUser= studentsNotes[i].getCreated_by();
					//log("**********Iteration " + i + "   *************Note type " + newNote);
					if(this.getSearchCreatedBy().size()==0){
						//log("Adding first element in search list");
						this.getSearchCreatedBy().add(new String[]{newUser,newUser});
					}
					String appendNote = null;
					for(String[] a:this.getSearchCreatedBy()){
						if(a[0].equalsIgnoreCase(newUser)){
							//log("Not adding this one.");
							appendNote="No";
							break;
						}
						else{
							//log("Adding this one.");
							appendNote="Yes";
						}
					}
					if(appendNote.equalsIgnoreCase("Yes")){
						this.getSearchCreatedBy().add(new String[]{newUser,newUser});
					}
			}
		}
		
	}

	
	//This method will clear search criteria each time page is entered.
	private void clearSearchCriteria(){
		this.getSearchCriteria().setNotesDateFrom("");
		this.getSearchCriteria().setNotesDateTo("");
		this.getSearchCriteria().setSessionCode("");
		this.getSearchCriteria().setNotesType("");
		this.getSearchCriteria().setNotesCreatedBy("");
		this.getSearchCriteria().setLastUpdatedFrom("");
		this.getSearchCriteria().setLastUpdatedTo("");
		this.getSearchCriteria().setNotesText("");
	}
	
	
	/**
	 * This utility method is used to create the case note for toggling the Sensitive/problem Case flag.
	 */
	private String determineProblemcaseNotesText() {
		return "Caseworker " + this.getSelectedNote().getCreated_by() + "\nSensitive Case flag changed  to "
												+ this.getSetProblemCase().getParameters().getSetProblemCase().getProblem_case_in()
													+ "\nReason : " + this.getSensitiveReason();
	}

	/**
	 * This utility method is used to convert the Notes Type from the value to the label.
	 * @param notesType
	 */
	private String getTypeText(String notesType) {
		String typeText = "";
		//for(String[] a : this.getCaseNoteTypes()) {//Updated as part of CR 126.
		for(String[] a : this.getAllNotesTypes()) {
			if(a[0].equalsIgnoreCase(notesType)) {
				typeText = a[1];
			}
		}
		return typeText;
	}

	/**
	 * This utility method is used to convert the Notes Type from the value to the tool tip descriptive text.
	 * @param notesType
	 */
	private String getTooltipText(String notesType) {
		String tooltipText = "";
		//for(String[] a : this.getCaseNoteTypes()) {//Updated as part of CR 126.
		for(String[] a : this.getAllNotesTypes()) {
			if(a[0].equalsIgnoreCase(notesType)) {
				tooltipText = a[2];
			}
		}
		return tooltipText;
	}

	/**
	 * This is a utility method for returning todays date as a String
	 */
	private String determineTodaysDate() {
		Date today = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(today);
	}

	/**
	 * This method resets the Transaction and AllCaseNotes managed beans and resets the showNotesTable and SensitiveReason data items.
	 */
	private void initialiseVariables() {
		this.getTransaction().release();		
		this.getAllCaseNotes().release();
		this.getTransaction().setIsValidNote(true);
		this.setShowNotesTable(false);
		this.setShowFutureReviewTable(false);
		this.setSensitiveReason("");
	}

	/**
	 * This method copies the value of the stud_ref_no preference to the portlets Stud_ref_no data item.
	 */
	private void updateVariables() {
		try {
			this.setStud_ref_no(this.getCaseworkernotes().getStud_ref_no());
		} catch (Exception e) {
			log(e);
		}		
	}	
	
	/**
	 * This method clears the AllCaseNotes list and invokes the getCaseNotes
	 * service. The output from the service is then iterated through, adding
	 * them to the AllCaseNotes list.
	 */
	private void refreshNotes() {
		if (this.getAllCaseNotes() == null) {
			log("What happened to the case notes?");
		} else {
			this.getAllCaseNotes().release();
			this.getGetCaseNotes().refresh();

			com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.getcasenotes_wsd.CaseNote[] studentsNotes = this.getGetCaseNotes().getResult().getCaseNotes();
			if (studentsNotes != null) {
				for (int i = 0; i < studentsNotes.length; i++) {
					if (studentsNotes[i] != null) {
						com.webmethods.caf.caseworkernotes.CaseNote note = new com.webmethods.caf.caseworkernotes.CaseNote();
						note.release();
						note.setId(studentsNotes[i].getId());
						note.setNotes_date(studentsNotes[i].getNotes_date());
						note.setSession_code(studentsNotes[i].getSession_code());
						note.setCreated_by(studentsNotes[i].getCreated_by());
						note.setLast_updated_by(studentsNotes[i].getLast_updated_by());
						note.setLast_updated_on(studentsNotes[i].getLast_updated_on());
						note.setNotes_type(studentsNotes[i].getNotes_type());
						note.setType_text(this.getTypeText(studentsNotes[i].getNotes_type()));
						note.setTooltipText(this.getTooltipText(note.getNotes_type()));
						if (studentsNotes[i].getNotes_text() != null && !studentsNotes[i].getNotes_text().equalsIgnoreCase("")) {
							note.setNotes_text(this.formatNotesText(studentsNotes[i].getNotes_text()));
						}
						this.getAllCaseNotes().addNote(note);
						note = null;
					}
				}
				this.getCaseNotesProvider().refresh();
			}
		}
	}

	/**
	 * This method formats the Case Note to display correctly within the UI. The method can handle up to 500 characters over 10 lines, 
	 * although the actual field will only contain up to 300.
	 * The method checks the length of string and tokenises it by Spaces. Each token is then checked to ensure they can fit on one line and if not, are split further. 
	 * Once the text is broken into Strings that can fit on one line, they are concatenated with return carriages and returned to the caller of the method.
	 * @param notesText
	 */
	private String formatNotesText(String notesText) {
		int maxCharsPerLine = 50;
		int maxLines = 10;
		String[] lines = new String[maxLines];
		String formattedText = "";
		int size = notesText.length();
		if (size > maxCharsPerLine) {
			StringTokenizer st = new StringTokenizer(notesText, " ");
			int lineNumber = 0;
			String lineText = new String();
			while (st.hasMoreTokens()) {
				String nextToken = st.nextToken();
				if (nextToken.length() < maxCharsPerLine) {
					if ((lineText + nextToken).length() > maxCharsPerLine) {
						lines[lineNumber] = lineText + "\n";
						lineText = "";
						lineNumber++;
						lineText = lineText + " " + nextToken;
					} else {
						// StEPSDefects 307
						if (lineText.equalsIgnoreCase("")) {
							lineText = nextToken;
						}
						else {
							lineText = lineText + " " + nextToken;
						}
					}
				} else {
					String totalToken = nextToken;
					ArrayList<String> brokenTokens = new ArrayList<String>();
					while (totalToken.length() > 0) {
						String brokenToken;
						int brokenTokenSize;
						if (totalToken.length() > maxCharsPerLine) {
							brokenTokenSize = maxCharsPerLine;
						} else {
							brokenTokenSize = totalToken.length();
						}
						brokenToken = totalToken.substring(0, brokenTokenSize);
						brokenTokens.add(brokenToken);
						totalToken = totalToken.substring(brokenTokenSize, totalToken.length());
					}
					for(String s : brokenTokens) {
						lineText = lineText + s;
						lines[lineNumber] = lineText + "\n";
						lineText = "";
						lineNumber++;
					}
				}
	
			}
			lines[lineNumber] = lineText;
			for (int i = 0; i < 10; i++) {
				if (lines[i] != null && !lines[i].equalsIgnoreCase("")) {
					formattedText = formattedText + lines[i];
				}
			}
		} else {
			formattedText = notesText;
		}
		return formattedText;
	}

	/**
	 * This method removed all return carriages from the text that were inserted to display the text correctly in the UI
	 * 
	 * @param notesText
	 * @return notesText.replace("\n", "")
	 */
	private String unformatNotesText (String notesText) {
		return notesText.replace("\n", "");
	}

	/**
	 * This method invokes the portlets getter services.
	 */
	private void refreshServices() {
		this.getGetAvailableSessions().refresh();
		this.getGetCaseNotes().refresh();
		this.getGetProblemCase().refresh();
		this.getSelectAllFromFutureReview().refresh();
	}

	
	/**
	 * This method sets all services error checking variables to default values.
	 */
	private void resetServiceErrors() {
		this.getAddCaseNotes().getResult().setError_boolean("false");
		this.getAddCaseNotes().getResult().setError_text(null);
		this.getSetCaseNote().getResult().setError_boolean("false");
		this.getSetCaseNote().getResult().setError_text(null);
		this.getDeleteCaseNotes().getResult().setError_boolean("false");
		this.getDeleteCaseNotes().getResult().setError_text(null);
		this.getSetProblemCase().getResult().setError_boolean("false");
		this.getSetProblemCase().getResult().setError_text(null);
	}

	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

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


	/**
	 * Action Event Handler for the control with id='cancelUpdateButton'
	 */
	public String cancelUpdateButton() {
	    // TODO: perform your action logic here
		this.refreshNotes();
	    return null;
	}


	public java.util.ArrayList<java.lang.String[]> getSearchNoteTypes()  {
		if (searchNoteTypes == null) {
			searchNoteTypes = new java.util.ArrayList<java.lang.String[]>();
		}
	
	    resolveDataBinding(SEARCHNOTETYPES_PROPERTY_BINDINGS, searchNoteTypes, "searchNoteTypes", false, false);
		return searchNoteTypes;
	}


	public void setSearchNoteTypes(java.util.ArrayList<java.lang.String[]> searchNoteTypes)  {
		this.searchNoteTypes = searchNoteTypes;
	}


	public java.util.ArrayList<java.lang.String[]> getAllNotesTypes()  {
		if (allNotesTypes == null) {
			allNotesTypes = new java.util.ArrayList<java.lang.String[]>();
		}
	
	    resolveDataBinding(ALLNOTESTYPES_PROPERTY_BINDINGS, allNotesTypes, "allNotesTypes", false, false);
		return allNotesTypes;
	}


	public void setAllNotesTypes(java.util.ArrayList<java.lang.String[]> allNotesTypes)  {
		this.allNotesTypes = allNotesTypes;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAllNotesTypesProvider()  {
		if (allNotesTypesProvider == null) {
		    allNotesTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AllNotesTypesProvider}");
		}
	
	    resolveDataBinding(ALLNOTESTYPESPROVIDER_PROPERTY_BINDINGS, allNotesTypesProvider, "allNotesTypesProvider", false, false);
		return allNotesTypesProvider;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSearchNoteTypeProvider()  {
		if (searchNoteTypeProvider == null) {
		    searchNoteTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SearchNoteTypeProvider}");
		}
	
	    resolveDataBinding(SEARCHNOTETYPEPROVIDER_PROPERTY_BINDINGS, searchNoteTypeProvider, "searchNoteTypeProvider", false, false);
		return searchNoteTypeProvider;
	}


	public java.util.ArrayList<java.lang.String[]> getSearchCreatedBy()  {
		if (searchCreatedBy == null) {
			searchCreatedBy = new java.util.ArrayList<java.lang.String[]>();
		}
	
	    resolveDataBinding(SEARCHCREATEDBY_PROPERTY_BINDINGS, searchCreatedBy, "searchCreatedBy", false, false);
		return searchCreatedBy;
	}


	public void setSearchCreatedBy(java.util.ArrayList<java.lang.String[]> searchCreatedBy)  {
		this.searchCreatedBy = searchCreatedBy;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSearchCreatedByProvider()  {
		if (searchCreatedByProvider == null) {
		    searchCreatedByProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SearchCreatedByProvider}");
		}
	
	    resolveDataBinding(SEARCHCREATEDBYPROVIDER_PROPERTY_BINDINGS, searchCreatedByProvider, "searchCreatedByProvider", false, false);
		return searchCreatedByProvider;
	}


	public caf.war.STEPS_UI_CaseWorkerNotes.SearchCriteria getSearchCriteria()  {
		if (searchCriteria == null) {
		    searchCriteria = (caf.war.STEPS_UI_CaseWorkerNotes.SearchCriteria)resolveExpression("#{searchCriteria}");
		}
	
	    resolveDataBinding(SEARCHCRITERIA_PROPERTY_BINDINGS, searchCriteria, "searchCriteria", false, false);
		return searchCriteria;
	}

	/**
	 * Action Event Handler for the control with id='Search'
	 */
	public String SearchAction() {
	    // TODO: perform your action logic here
	    /*
	    log("search values value 1 " + this.getSearchCriteria().getNotesDateFrom());
	    log("search values value 2 " + this.getSearchCriteria().getNotesDateTo());
	    log("search values value 3 " + this.getSearchCriteria().getSessionCode());
	    log("search values value 4 " + this.getSearchCriteria().getNotesType());
	    log("search values value 5 " + this.getSearchCriteria().getNotesCreatedBy());
	    log("search values value 6 " + this.getSearchCriteria().getLastUpdatedFrom());
	    log("search values value 7 " + this.getSearchCriteria().getLastUpdatedTo());
	    log("search values value 8 " + this.getSearchCriteria().getNotesText());
	    */
	    
		
		
		
	    if(this.getSearchCriteria().getNotesDateFrom()==null){
	    	this.getSearchCriteria().setNotesDateFrom("");
	    }
	    if(this.getSearchCriteria().getNotesDateTo()==null){
	    	this.getSearchCriteria().setNotesDateTo("");
	    }
	    if(this.getSearchCriteria().getLastUpdatedFrom()==null){
	    	this.getSearchCriteria().setLastUpdatedFrom("");
	    }
	    if(this.getSearchCriteria().getLastUpdatedTo()==null){
	    	this.getSearchCriteria().setLastUpdatedTo("");
	    }
	  
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_date_from_in(this.getSearchCriteria().getNotesDateFrom());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_date_to_in(this.getSearchCriteria().getNotesDateTo());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setSesion_code_in(this.getSearchCriteria().getSessionCode());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_type_in(this.getSearchCriteria().getNotesType());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setCreated_by_in(this.getSearchCriteria().getNotesCreatedBy());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setLast_updated_date_from(this.getSearchCriteria().getLastUpdatedFrom());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setLast_updated_date_to(this.getSearchCriteria().getLastUpdatedTo());
	    this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_text_in(this.getSearchCriteria().getNotesText());
	    
	    this.getSearchCaseNotes().refresh();
		
		//log("******************  Result from search notes " +this.getSearchCaseNotes().getResult().getSearchCaseNotes().length);
		this.refreshSearchNotes();
		this.checkNotesExist();
		return null;
	    
	    /*this.getSearchCaseNotes().getParameters().setSearchCaseNotes(searchCaseNote);
	    //this.getSearchCaseNotes().refresh();
	    //this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setStud_ref_no_in(this.stud_ref_no);
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setLast_updated_date_from("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setLast_updated_date_to("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setCreated_by_in("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_date_from_in("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_date_to_in("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_text_in("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setNotes_type_in("");
		this.getSearchCaseNotes().getParameters().getSearchCaseNotes().setSesion_code_in("");
		/*com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes searchCaseNote =this.getSearchCaseNotes().getParameters().getSearchCaseNotes(); 
	    com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.searchCaseNotes searchCaseNote = this.getSearchCaseNotes().getParameters().getSearchCaseNotes();
	    searchCaseNote.setNotes_date_from_in(this.getSearchCriteria().getNotesDateFrom());
	    searchCaseNote.setNotes_date_to_in(this.getSearchCriteria().getNotesDateTo());
	    searchCaseNote.setSesion_code_in(this.getSearchCriteria().getSessionCode());
	    searchCaseNote.setNotes_type_in(this.getSearchCriteria().getNotesType());
	    searchCaseNote.setCreated_by_in(this.getSearchCriteria().getNotesCreatedBy());
	    searchCaseNote.setLast_updated_date_from(this.getSearchCriteria().getLastUpdatedFrom());
	    searchCaseNote.setLast_updated_date_to(this.getSearchCriteria().getLastUpdatedTo());
	    searchCaseNote.setNotes_text_in(this.getSearchCriteria().getNotesText());
	  */
	}
	
	private void refreshSearchNotes() {
		if (this.getAllCaseNotes() == null) {
			log("What happened to the case notes?");
		} else {
			this.getAllCaseNotes().release();
			com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.CaseNote[] studentsNotes = this.getSearchCaseNotes().getResult().getSearchCaseNotes();
			
			if (studentsNotes != null) {
				for (int i = 0; i < studentsNotes.length; i++) {
					if (studentsNotes[i] != null) {
						com.webmethods.caf.caseworkernotes.CaseNote note = new com.webmethods.caf.caseworkernotes.CaseNote();
						note.release();
						note.setId(studentsNotes[i].getId());
						note.setNotes_date(studentsNotes[i].getNotes_date());
						note.setSession_code(studentsNotes[i].getSession_code());
						note.setCreated_by(studentsNotes[i].getCreated_by());
						note.setLast_updated_by(studentsNotes[i].getLast_updated_by());
						note.setLast_updated_on(studentsNotes[i].getLast_updated_on());
						note.setNotes_type(studentsNotes[i].getNotes_type());
						note.setType_text(this.getTypeText(studentsNotes[i].getNotes_type()));
						note.setTooltipText(this.getTooltipText(note.getNotes_type()));
						if (studentsNotes[i].getNotes_text() != null && !studentsNotes[i].getNotes_text().equalsIgnoreCase("")) {
							note.setNotes_text(this.formatNotesText(studentsNotes[i].getNotes_text()));
						}
						this.getAllCaseNotes().addNote(note);
						note = null;
					}
				}
				//log("**************Length of case notes list " + this.getAllCaseNotes().getNotes().size());
			//This part adds an empty record in allcasenotes array if search does not return anything. This is because getcasenotes service always returns at least one 
			//record. This results in empty list check being "<2" instead of "<1".CR 126.
				
				if(this.getAllCaseNotes().getNotes().size()==0){
					com.webmethods.caf.caseworkernotes.CaseNote note = new com.webmethods.caf.caseworkernotes.CaseNote();
					note.release();
					note.setId("");
					note.setNotes_date("");
					note.setSession_code("");
					note.setCreated_by("");
					note.setLast_updated_by("");
					note.setLast_updated_on("");
					note.setNotes_type("");
					note.setType_text(this.getTypeText(""));
					note.setTooltipText(this.getTooltipText(""));
					note.setNotes_text("");
					this.getAllCaseNotes().addNote(note);
					note=null;
				}
				//log("**************Length of case notes list " + this.getAllCaseNotes().getNotes().size());				
				this.getCaseNotesProvider().refresh();
			}
		}
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.SearchCaseNotes_WSC getSearchCaseNotes()  {
		if (searchCaseNotes == null) {
		    searchCaseNotes = (com.webmethods.caf.is.wsclient.steps_ui_student.casenotes.wsd.searchcasenotes_wsd.SearchCaseNotes_WSC)resolveExpression("#{SearchCaseNotes}");
		}
	
	    resolveDataBinding(SEARCHCASENOTES_PROPERTY_BINDINGS, searchCaseNotes, "searchCaseNotes", false, false);
		return searchCaseNotes;
	}


	/**
	 * Action method.
	 * This method is used to clear search results on case notes page and display all case notes.
	 */
	public String clearSearchAction() {
		//this.initialiseTransaction(this.getTransactionType());
		//this.createNewNote();
		this.clearSearchCriteria();
		this.refreshNotes();
		this.checkNotesExist();
		
		return null;
	}
	
	
	// FUTURE REVIEW

	// SELECT ALL FROM FUTURE REVIEW
	private transient com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.SelectAllFromFutureReview_WSC selectAllFromFutureReview = null;
	private static final String[][] SELECTALLFROMFUTUREREVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{selectAllFromFutureReview.authCredentials.authenticationMethod}", "1"},
		{"#{selectAllFromFutureReview.authCredentials.requiresAuth}", "true"},
		{"#{selectAllFromFutureReview.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{selectAllFromFutureReview.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{selectAllFromFutureReview.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_FutureReview.WSD:selectAllFromFutureReview_WSD"},
		{"#{selectAllFromFutureReview.parameters.fs_selectallfromfuturereview.stud_ref_no}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
	};
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.SelectAllFromFutureReview_WSC getSelectAllFromFutureReview()  {
		if (selectAllFromFutureReview == null) {
		    selectAllFromFutureReview = (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.SelectAllFromFutureReview_WSC)resolveExpression("#{SelectAllFromFutureReview}");
		}	
	    resolveDataBinding(SELECTALLFROMFUTUREREVIEW_PROPERTY_BINDINGS, selectAllFromFutureReview, "selectAllFromFutureReview", false, false);
		return selectAllFromFutureReview;
	}
	
	// SELECT ALL FROM FUTURE REVIEW LIST PROVIDER
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider futureReviewListProvider = null;
	private static final String[][] FUTUREREVIEWLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{FutureReviewListProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.fr_cursor"},
		{"#{FutureReviewListProvider.rowVariable}", "fr_cursor"},
		{"#{FutureReviewListProvider.array}", "#{CaseworkernotesDefaultviewView.selectAllFromFutureReview.result.fr_cursor}"},
	};
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getFutureReviewListProvider()  {
		if (futureReviewListProvider == null) {
		    futureReviewListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{FutureReviewListProvider}");
		}	
	    resolveDataBinding(FUTUREREVIEWLISTPROVIDER_PROPERTY_BINDINGS, futureReviewListProvider, "futureReviewListProvider", false, false);
		return futureReviewListProvider;
	}
	
	// SELECT ALL FROM FUTURE REVIEW REASON
	private static final String[][] SELECTALLFROMFUTUREREVIEWREASON_PROPERTY_BINDINGS = new String[][] {
		{"#{selectAllFromFutureReviewReason.authCredentials.authenticationMethod}", "1"},
		{"#{selectAllFromFutureReviewReason.authCredentials.requiresAuth}", "true"},
		{"#{selectAllFromFutureReviewReason.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{selectAllFromFutureReviewReason.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{selectAllFromFutureReviewReason.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_FutureReview.WSD:selectAllFromFutureReviewReason_WSD"},
	};	
	private transient com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.SelectAllFromFutureReviewReason_WSC selectAllFromFutureReviewReason = null;
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.SelectAllFromFutureReviewReason_WSC getSelectAllFromFutureReviewReason()  {
		if (selectAllFromFutureReviewReason == null) {
		    selectAllFromFutureReviewReason = (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.SelectAllFromFutureReviewReason_WSC)resolveExpression("#{SelectAllFromFutureReviewReason}");
		}	
	    resolveDataBinding(SELECTALLFROMFUTUREREVIEWREASON_PROPERTY_BINDINGS, selectAllFromFutureReviewReason, "selectAllFromFutureReviewReason", false, false);
		return selectAllFromFutureReviewReason;
	}	

	// SELECT ALL FROM FUTURE REVIEW REASON LIST PROVIDER
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider futureReviewReasonListProvider = null;
	private static final String[][] FUTUREREVIEWREASONLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{FutureReviewReasonListProvider.rowVariable}", "fr_reason_cursor"},
		{"#{FutureReviewReasonListProvider.valueBinding}", "#{fr_reason_cursor.label}"},
		{"#{FutureReviewReasonListProvider.labelBinding}", "#{fr_reason_cursor.label}"},
		{"#{FutureReviewReasonListProvider.array}", "#{CaseworkernotesDefaultviewView.selectAllFromFutureReviewReason.result.fr_reason_cursor}"},
	};
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getFutureReviewReasonListProvider()  {
		if (futureReviewReasonListProvider == null) {
		    futureReviewReasonListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{FutureReviewReasonListProvider}");
		}
	    resolveDataBinding(FUTUREREVIEWREASONLISTPROVIDER_PROPERTY_BINDINGS, futureReviewReasonListProvider, "futureReviewReasonListProvider", false, false);
		return futureReviewReasonListProvider;
	}	
		
	// INSERT FUTURE REVIEW
	private transient com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.InsertOneIntoFutureReview_WSC insertOneIntoFutureReview = null;
	private static final String[][] INSERTONEINTOFUTUREREVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{insertOneIntoFutureReview.authCredentials.authenticationMethod}", "1"},
		{"#{insertOneIntoFutureReview.authCredentials.requiresAuth}", "true"},
		{"#{insertOneIntoFutureReview.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertOneIntoFutureReview.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertOneIntoFutureReview.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_FutureReview.WSD:insertOneIntoFutureReview_WSD"},
		{"#{insertOneIntoFutureReview.parameters.fs_insertoneintofuturereview.created_by_in}", "#{CaseworkernotesDefaultviewView.futureReview.createdByUser}"},
		{"#{insertOneIntoFutureReview.parameters.fs_insertoneintofuturereview.action_date_in}", "#{CaseworkernotesDefaultviewView.futureReview.actionDate}"},
		{"#{insertOneIntoFutureReview.parameters.fs_insertoneintofuturereview.review_reason_in}", "#{CaseworkernotesDefaultviewView.futureReview.reviewReason}"},
		{"#{insertOneIntoFutureReview.parameters.fs_insertoneintofuturereview.other_info_in}", "#{CaseworkernotesDefaultviewView.futureReview.otherInfo}"},
		{"#{insertOneIntoFutureReview.parameters.fs_insertoneintofuturereview.task_stop_in}", "#{CaseworkernotesDefaultviewView.futureReview.taskStop}"},
		{"#{insertOneIntoFutureReview.parameters.fs_insertoneintofuturereview.stud_ref_no_in}", "#{CaseworkernotesDefaultviewView.stud_ref_no}"},
	};	
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.InsertOneIntoFutureReview_WSC getInsertOneIntoFutureReview()  {
		if (insertOneIntoFutureReview == null) {
		    insertOneIntoFutureReview = (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.InsertOneIntoFutureReview_WSC)resolveExpression("#{InsertOneIntoFutureReview}");
		}
	    resolveDataBinding(INSERTONEINTOFUTUREREVIEW_PROPERTY_BINDINGS, insertOneIntoFutureReview, "insertOneIntoFutureReview", false, false);
		return insertOneIntoFutureReview;
	}

	public com.webmethods.caf.caseworkernotes.FutureReview getFutureReview()  {
		if (futureReview == null) {
		    futureReview = (com.webmethods.caf.caseworkernotes.FutureReview)resolveExpression("#{FutureReview}");
		}
	    resolveDataBinding(FUTUREREVIEW_PROPERTY_BINDINGS, futureReview, "futureReview", false, false);
		return futureReview;
	}
	
	// UPDATE FUTURE REVIEW
	private transient com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.UpdateOneInFutureReview_WSC updateOneInFutureReview = null;
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.UpdateOneInFutureReview_WSC getUpdateOneInFutureReview()  {
		if (updateOneInFutureReview == null) {
		    updateOneInFutureReview = (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.UpdateOneInFutureReview_WSC)resolveExpression("#{UpdateOneInFutureReview}");
		}	
	    resolveDataBinding(UPDATEONEINFUTUREREVIEW_PROPERTY_BINDINGS, updateOneInFutureReview, "updateOneInFutureReview", false, false);
		return updateOneInFutureReview;
	}	
	private static final String[][] UPDATEONEINFUTUREREVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{updateOneInFutureReview.authCredentials.authenticationMethod}", "1"},
		{"#{updateOneInFutureReview.authCredentials.requiresAuth}", "true"},
		{"#{updateOneInFutureReview.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateOneInFutureReview.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateOneInFutureReview.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_FutureReview.WSD:updateOneInFutureReview_WSD"},
		{"#{updateOneInFutureReview.parameters.fs_updateoneinfuturereview.task_stop_in}", "#{CaseworkernotesDefaultviewView.futureReview.taskStop}"},
		{"#{updateOneInFutureReview.parameters.fs_updateoneinfuturereview.other_info_in}", "#{CaseworkernotesDefaultviewView.futureReview.otherInfo}"},
		{"#{updateOneInFutureReview.parameters.fs_updateoneinfuturereview.review_reason_in}", "#{CaseworkernotesDefaultviewView.futureReview.reviewReason}"},
		{"#{updateOneInFutureReview.parameters.fs_updateoneinfuturereview.action_date_in}", "#{CaseworkernotesDefaultviewView.futureReview.actionDate}"},
		{"#{updateOneInFutureReview.parameters.fs_updateoneinfuturereview.last_updated_by_in}", "#{CaseworkernotesDefaultviewView.futureReview.lastUpdatedByUser}"},
		{"#{updateOneInFutureReview.parameters.fs_updateoneinfuturereview.future_review_id_in}", "#{CaseworkernotesDefaultviewView.futureReview.futureReviewId}"},
	};	
	
	// DELETE FUTURE REVIEW
	private transient com.webmethods.caf.is.wsclient.steps_futurereview.wsd.deleteonefromfuturereview_wsd.DeleteOneFromFutureReview_WSC deleteOneFromFutureReview = null;
	private static final String[][] DELETEONEFROMFUTUREREVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteOneFromFutureReview.authCredentials.authenticationMethod}", "1"},
		{"#{deleteOneFromFutureReview.authCredentials.requiresAuth}", "true"},
		{"#{deleteOneFromFutureReview.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteOneFromFutureReview.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteOneFromFutureReview.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_FutureReview.WSD:deleteOneFromFutureReview_WSD"},
	};
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.deleteonefromfuturereview_wsd.DeleteOneFromFutureReview_WSC getDeleteOneFromFutureReview()  {
		if (deleteOneFromFutureReview == null) {
		    deleteOneFromFutureReview = (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.deleteonefromfuturereview_wsd.DeleteOneFromFutureReview_WSC)resolveExpression("#{DeleteOneFromFutureReview}");
		}
	    resolveDataBinding(DELETEONEFROMFUTUREREVIEW_PROPERTY_BINDINGS, deleteOneFromFutureReview, "deleteOneFromFutureReview", false, false);
		return deleteOneFromFutureReview;
	}

	// FUTURE REVIEW
	private transient com.webmethods.caf.caseworkernotes.FutureReview futureReview = null;
	private static final String[][] FUTUREREVIEW_PROPERTY_BINDINGS = new String[][] {
	};
	
	private String selectedFutureReviewId = "";
	private java.util.Date todaysDate = new Date();
	private java.lang.String currentUser = this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase();
	private java.lang.Boolean showFutureReviewTable;

	public java.util.Date getTodaysDate()  {	
		return todaysDate;
	}
		
	public java.lang.String getCurrentUser()  {		
		return currentUser;
	}
	
	private void setSelectedFutureReviewId(String futureReviewId) {		
		this.selectedFutureReviewId = futureReviewId;
	}

	/**
	 * Get passed CaseNoteId from control parameter
	 */
	private String getSelectedFutureReviewId(){
		return this.selectedFutureReviewId;		
	}
	
	public java.lang.Boolean getShowFutureReviewTable()  {	
		return showFutureReviewTable;
	}

	public void setShowFutureReviewTable(java.lang.Boolean showFutureReviewTable)  {
		this.showFutureReviewTable = showFutureReviewTable;
	}
	
	/**
	 * This method checks if Future Reviews have been returned and sets the showFutureReviewTable boolean if the list is empty
	 */
	private void checkFutureReviewsExist() {
		if(((this.getFutureReviewListProvider() == null 
				|| this.getFutureReviewListProvider().getList() == null 
				|| this.getSelectAllFromFutureReview() == null 
				|| this.getSelectAllFromFutureReview().getResult() == null 
				|| this.getSelectAllFromFutureReview().getResult().getFr_cursor() == null 
				|| this.getSelectAllFromFutureReview().getResult().getFr_cursor()[0] == null 
				|| this.getFutureReviewListProvider().getList().size() < 2 
				&& (this.getSelectAllFromFutureReview().getResult().getFr_cursor()[0].getCreated_on() == null ||
				this.getSelectAllFromFutureReview().getResult().getFr_cursor()[0].getCreated_on().equalsIgnoreCase("") ) ) ) ) {	
			this.setShowFutureReviewTable(false);
		} else {
			this.setShowFutureReviewTable(true);
		}
				
	}	
	
	private void initialiseAddFutureReview() {
		this.getFutureReview().release();
		this.getFutureReview().setCreatedByUser(this.getCurrentUser());	
		this.getFutureReview().setCreatedOn(this.determineTodaysDate());
		this.getFutureReview().setTaskStop("N");
	}
	
	private void initialiseEditFutureReview() {
		this.getFutureReview().setFutureReviewId(getSelectedFutureReviewId());
		this.getFutureReview().setLastUpdatedByUser(this.getCurrentUser());	
		this.getFutureReview().setLastUpdatedOn(this.determineTodaysDate());
	}
	
	private String convertTaskStopValue(String taskStopVal) {
		if (taskStopVal.equalsIgnoreCase("Y")) {
			return "true";
		}
		else {
			return "false";
		}		
	}
	
	private void initialiseViewFutureReview() {
		this.setSelectedFutureReviewId(PortalServlet.getCurrentRequest().getParameter("futureReviewId"));
		//log("Future Review Id is: " + this.getSelectedFutureReviewId());	
		//log("createdBy: " + PortalServlet.getCurrentRequest().getParameter("createdBy"));
		this.getFutureReview().setCreatedByUser(PortalServlet.getCurrentRequest().getParameter("createdBy"));
		//log("createdOn: " + PortalServlet.getCurrentRequest().getParameter("createdOn"));
		this.getFutureReview().setCreatedOn(PortalServlet.getCurrentRequest().getParameter("createdOn"));		
		//log("lastUpdatedOn: " + PortalServlet.getCurrentRequest().getParameter("lastUpdatedOn"));
		this.getFutureReview().setLastUpdatedOn(PortalServlet.getCurrentRequest().getParameter("lastUpdatedOn"));
		//log("lastUpdatedBy: " + PortalServlet.getCurrentRequest().getParameter("lastUpdatedBy"));
		this.getFutureReview().setLastUpdatedByUser(PortalServlet.getCurrentRequest().getParameter("lastUpdatedBy"));
		//log("actionDate: " + PortalServlet.getCurrentRequest().getParameter("actionDate"));
		this.getFutureReview().setActionDate(PortalServlet.getCurrentRequest().getParameter("actionDate"));
		//log("reviewReason: " + PortalServlet.getCurrentRequest().getParameter("reviewReason"));
		this.getFutureReview().setReviewReason(PortalServlet.getCurrentRequest().getParameter("reviewReason"));		
		//log("otherInfo: " + PortalServlet.getCurrentRequest().getParameter("otherInfo"));
		this.getFutureReview().setOtherInfo(PortalServlet.getCurrentRequest().getParameter("otherInfo"));	
		//log("taskStop: " + PortalServlet.getCurrentRequest().getParameter("taskStop"));
		this.getFutureReview().setTaskStop(convertTaskStopValue(PortalServlet.getCurrentRequest().getParameter("taskStop")));		
	}	

	/**
	 * Action method.
	 * This method is used to set properties for the showing of the Add perspective of the Future Review form
	 */
	public String showAddFutureReviewForm() {
		//log("Show add future review form");
		//log("Transaction Type is " + this.getTransactionType());
		this.initialiseTransaction(this.getTransactionType());
		this.initialiseAddFutureReview();	
		return null;
	}

	/**
	 * Action method.
	 * This method is used to set properties for the showing of the View perspective of the Future Review form
	 */
	public String showViewFutureReviewForm() {
		//log("Show view future review form");
		//log("Transaction Type is " + this.getTransactionType());
		this.initialiseTransaction(this.getTransactionType());
		this.initialiseViewFutureReview();
		return null;
	}
	
	/**
	 * Action method.
	 * This method is used to set properties for the showing of the Edit perspective of the Future Review form
	 */
	public String showEditFutureReviewForm() {
		//log("Show edit future review form");
		//log("Transaction Type is " + this.getTransactionType());
		this.initialiseTransaction(this.getTransactionType());
		this.initialiseEditFutureReview();
		//log("Future Review Id is: " + this.getSelectedFutureReviewId());
		return null;
	}
	
	private boolean isActionDateInPast(String actionDateStr) {
		boolean isActionDateInPast = false;
		try {
			Date actionDate = new SimpleDateFormat("dd/MM/yyyy").parse(actionDateStr);
			Date currentDateTime = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date currentDate = formatter.parse(formatter.format(currentDateTime));
			
			if (actionDate.compareTo(currentDate) <= 0) {
				isActionDateInPast = true;
			}
		}
		catch (Exception e) {
			log("Error in isActionDateInPast: " + e.getMessage());
		}		
		return isActionDateInPast;
	}	
	
	private boolean validateFutureReview() {
		boolean isFutureReviewValid = true;	
		if (this.getFutureReview().getActionDate() == null) {
			//log("Action Date must be populated");			
			this.getTransaction().getValidationMessages().add("Action Date must be populated");
			isFutureReviewValid = false;
		}
		else if (isActionDateInPast(this.getFutureReview().getActionDate())) {
			//log("Action Date must be on or after ‘sysdate +1’");
			this.getTransaction().getValidationMessages().add("Action Date must be on or after ‘sysdate +1’");
			isFutureReviewValid = false;
		}
		if (this.getFutureReview().getReviewReason().equalsIgnoreCase("Please Select")) {
			//log("Reason must be selected");
			this.getTransaction().getValidationMessages().add("Reason must be selected");
			isFutureReviewValid = false;
		}
		if (this.getFutureReview().getOtherInfo().equalsIgnoreCase("")) { 
			//log("Please provide Other Information");
			this.getTransaction().getValidationMessages().add("Please provide Other Information");
			isFutureReviewValid = false;
		}		
		return isFutureReviewValid;
	}

	/**
	 * Action method.
	 * This method will perform the save of the future review entry. It will invoke the validation service, and if valid, will invoke the setter or insert service as appropriate.
	 */
	public String saveFutureReviewEntry() {
		this.getTransaction().getValidationMessages().clear();		
		this.getTransaction().setIsTransactionComplete(false);
		//log("Future Review Id is: " + this.getSelectedFutureReviewId());
		if(this.getTransaction().getType().equalsIgnoreCase("ADD")) {
			if (this.validateFutureReview()) {
				//log("Inserting Future Review Entry");
				this.getTransaction().setIsValidFutureReview(true);
				this.getInsertOneIntoFutureReview().refresh();
				this.getSelectAllFromFutureReview().refresh();
			}
			else {
				this.getTransaction().setIsValidFutureReview(false);
				//log("Displaying validation messages");
			}
	    } else if(this.getTransaction().getType().equalsIgnoreCase("EDIT")) {
	    	if (this.validateFutureReview()) {
	    		//log("Updating Future Review Entry");
				this.getTransaction().setIsValidFutureReview(true);
				this.getUpdateOneInFutureReview().refresh();
				this.getSelectAllFromFutureReview().refresh();
			}
			else {
				this.getTransaction().setIsValidFutureReview(false);
			}	    	
	    } else { 
	    	log("Transaction Type Unknown");
	    }
		this.getTransaction().setIsTransactionComplete(true);		
		return null;
	}
	
	/**
	 * Action method.
	 * This method is used to delete the Future Review entry
	 */
	public String deleteFutureReviewEntry() {
		//log("Future Review Id is: " + this.getSelectedFutureReviewId());
		//log("Deleting Future Review Entry");
		this.getDeleteOneFromFutureReview().getParameters().getFs_deleteonefromfuturereview().setFuture_review_id_in(this.getSelectedFutureReviewId());
		this.getDeleteOneFromFutureReview().getParameters().getFs_deleteonefromfuturereview().setLast_updated_by_in(this.getCurrentUser());
		this.getDeleteOneFromFutureReview().refresh();
		this.getSelectAllFromFutureReview().refresh();
		return null;
	}

	public String closeFutureReviewEntry() {
	    this.getTransaction().release();
		return null;
	}




}