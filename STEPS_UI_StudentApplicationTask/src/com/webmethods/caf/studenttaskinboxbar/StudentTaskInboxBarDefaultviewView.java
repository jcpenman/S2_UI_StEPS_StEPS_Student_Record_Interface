/**
 * 
 */
package com.webmethods.caf.studenttaskinboxbar;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.object.DateRange;
import com.webmethods.caf.faces.search.saved.DboSavedSearchProvider;
import com.webmethods.caf.faces.search.saved.ISavedSearchProvider;
import com.webmethods.caf.faces.search.query.ISearchQuery;

import java.util.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.*;

import com.webmethods.caf.portlet.IPortletURL;

public class StudentTaskInboxBarDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxBarPageBean {
 
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studenttaskinboxbar.StudentTaskInboxBar studentTaskInboxBar = null;
	private static boolean initialised = false;
	private java.lang.Boolean markForSearch;
	private java.lang.String searchAndRefreshResultsScript;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.WorkQRole_WSC getAvailableWorkQsByUserRole = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC getTaskTypes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getTaskStatuses = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCatForInbox_WSC getTaskTypeCategoriesForInbox = null;
	private com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider taskPriorityMapProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider appStatProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider appTypesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider categoriesByTaskTypeProviderInboxView = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availableWorkQsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskPriorityMapProvider.labelFieldName}", "label"},
		{"#{TaskPriorityMapProvider.array}", "#{TaskDisplayProvider.taskPriorityItems}"},
		{"#{TaskPriorityMapProvider.valueFieldName}", "value"},
	};
	
	private static final String[][] APPLICATIONTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ApplicationTypesProvider.rowVariable}", "applicationType"},
		{"#{ApplicationTypesProvider.valueBinding}", "#{applicationType}"},
		{"#{ApplicationTypesProvider.labelBinding}", "#{applicationType}"},
		{"#{ApplicationTypesProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getAppTypes_WSC.result.applicationTypes}"},
	};

	private static final String[][] APPLICATIONSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{applicationStatusProvider.rowVariable}", "applicationStatu"},
		{"#{applicationStatusProvider.valueBinding}", "#{applicationStatu.status}"},
		{"#{applicationStatusProvider.labelBinding}", "#{applicationStatu.status}"},
		{"#{applicationStatusProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getAppStatus_WSC.result.applicationStatus}"},
	};

	private static final String[][] APPSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AppStatusProvider.rowVariable}", "applicationStatu"},
		{"#{AppStatusProvider.valueBinding}", "#{applicationStatu.status}"},
		{"#{AppStatusProvider.labelBinding}", "#{applicationStatu.status}"},
		{"#{AppStatusProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getAppStatus_WSC.result.applicationStatus}"},
	};

	private static final String[][] CREATESEARCHANDREFRESHRESULTSSCRIPT_PROPERTY_BINDINGS = new String[][] {
	};

	private static final String[][] GETDSACATEGORIESWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getDSACategoriesWSC.authCredentials.requiresAuth}", "true"},
		{"#{getDSACategoriesWSC.autoRefresh}", "true"},
	};

	private static final String[][] DSACATEGORIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{dsaCategoriesProvider.rowVariable}", "DSACategorie"},
		{"#{dsaCategoriesProvider.valueBinding}", "#{DSACategorie.value}"},
		{"#{dsaCategoriesProvider.labelBinding}", "#{DSACategorie.label}"},
		{"#{dsaCategoriesProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getDSACategoriesWSC.result.DSACategories}"},
	};

	private static final String[][] GETCATEGORIESBYTASKTYPEINBOXVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{getCategoriesByTaskTypeInboxView.authCredentials.requiresAuth}", "true"},
		{"#{getCategoriesByTaskTypeInboxView.autoRefresh}", "false"},
	};
	private static final String[][] GETAPPSTATUS_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatus_WSC.authCredentials.requiresAuth}", "true"},
		{"#{getAppStatus_WSC.autoRefresh}", "false"},
	};
	private static final String[][] GETAPPTYPES_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppTypes_WSC.authCredentials.requiresAuth}", "true"},
		{"#{getAppTypes_WSC.autoRefresh}", "false"},
	};
	private static final String[][] AVAILABLEWORKQSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AvailableWorkQsProvider.rowVariable}", "availableWorkQ"},
		{"#{AvailableWorkQsProvider.valueBinding}", "#{availableWorkQ}"},
		{"#{AvailableWorkQsProvider.labelBinding}", "#{availableWorkQ}"},
		{"#{AvailableWorkQsProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getAvailableWorkQsByUserRole.result.availableWorkQs}"},
	};
	private static final String[][] CATEGORIESBYTASKTYPEPROVIDERINBOXVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{categoriesByTaskTypeProviderInboxView.rowVariable}", "categoriesByTaskType"},
		{"#{categoriesByTaskTypeProviderInboxView.valueBinding}", "#{categoriesByTaskType.categoryName}"},
		{"#{categoriesByTaskTypeProviderInboxView.labelBinding}", "#{categoriesByTaskType.categoryNameDisplayLabel}"},
		{"#{categoriesByTaskTypeProviderInboxView.array}", "#{StudentTaskInboxBarDefaultviewView.getTaskTypeCategoriesForInbox.result.categoriesByTaskType}"},
	};
	private static final String[][] APPSTATPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{appStatProvider.rowVariable}", "applicationStatu"},
		{"#{appStatProvider.valueBinding}", "#{applicationStatu.value}"},
		{"#{appStatProvider.labelBinding}", "#{applicationStatu.label}"},
		{"#{appStatProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getTaskStatuses.result.taskStatuses}"},
	};
	private static final String[][] APPTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{appTypesProvider.rowVariable}", "applicationType"},
		{"#{appTypesProvider.valueBinding}", "#{applicationType.value}"},
		{"#{appTypesProvider.array}", "#{StudentTaskInboxBarDefaultviewView.getTaskTypes.result.taskTypes}"},
		{"#{appTypesProvider.labelBinding}", "#{applicationType.label}"},
	};
	public static String[][] SEARCH_QUERY_PROPERTIES = new String[][] {{"studRefNum.field", "student_Data.studRefNum"},{"studRefNum.operator", "="},{"forenames.field", "student_Data.forenames"},{"forenames.operator", "like"},{"surname.field", "student_Data.surname"},{"surname.operator", "like"},{"dob.field", "student_Data.dob"},{"dob.operator", "="},{"slc_ref_no.field", "student_Data.slc_ref_no"},{"slc_ref_no.operator", "="},{"postCode.field", "student_Data.postCode"},{"postCode.operator", "="},{"nino.operator", "="},{"nino.field", "student_Data.nino"},{"taskType.field", "task_Data.taskType"},{"taskType.operator", "="},{"taskTypeDisplayLabel.operator", "="},{"taskTypeDisplayLabel.field", "task_Data.taskTypeDisplayLabel"},{"status.operator", "="},{"status.field", "task_Data.status"},{"instCode.field", "student_Data.instCode"},{"instCode.operator", "="},{"instName.operator", "like"},{"instName.field", "student_Data.instName"},{"crseCode.operator", "="},{"crseCode.field", "student_Data.crseCode"},{"crseName.field", "student_Data.crseName"},{"crseName.operator", "like"},{"category.operator", "="},{"category.field", "task_Data.category"},{"workQueue.field", "task_Data.workQueue"},{"workQueue.operator", "="},
	};
	private static final String[][] GETAVAILABLEWORKQSBYUSERROLE_PROPERTY_BINDINGS = new String[][] {
		{"#{getAvailableWorkQsByUserRole.authCredentials.requiresAuth}", "true"},
		{"#{getAvailableWorkQsByUserRole.parameters.getAvailableWorkQsByUserRole.userId}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{getAvailableWorkQsByUserRole.autoRefresh}", "false"},
		{"#{getAvailableWorkQsByUserRole.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getAvailableWorkQaByUserRole_WSD"},
		{"#{getAvailableWorkQsByUserRole.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAvailableWorkQsByUserRole.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETTASKTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskTypes.authCredentials.requiresAuth}", "true"},
		{"#{getTaskTypes.autoRefresh}", "false"},
		{"#{getTaskTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskTypes"},
		{"#{getTaskTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETTASKSTATUSES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskStatuses.authCredentials.requiresAuth}", "true"},
		{"#{getTaskStatuses.autoRefresh}", "false"},
		{"#{getTaskStatuses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskStatuses_WSD"},
		{"#{getTaskStatuses.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskStatuses.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETTASKTYPECATEGORIESFORINBOX_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskTypeCategoriesForInbox.authCredentials.requiresAuth}", "true"},
		{"#{getTaskTypeCategoriesForInbox.autoRefresh}", "false"},
		{"#{getTaskTypeCategoriesForInbox.parameters.getCategoriesByTaskType.taskType}", "#{StudentTaskInboxBarDefaultviewView.activeSearchQuery.refineFields.taskType}"},
		{"#{getTaskTypeCategoriesForInbox.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskTypeCategories_WSD"},
		{"#{getTaskTypeCategoriesForInbox.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskTypeCategoriesForInbox.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	@SuppressWarnings("unchecked")
	//This managed bean has request scope so a new bean should be initialized every time the page is requested.
	//Therefore we can set taskType in the refine field search criteria here
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
	
		    //Get the task type from the preference if necessary
		    String taskType = this.getTaskTypeForRefineFields();
	
		    //Update the refine fields with that value
		    if(taskType!=null)
		    {
			    Map searchFields = this.getActiveSearchQuery().getRefineFields();
				searchFields.put("taskType", taskType);		    	
		    }
		    
		    String status = (String) this.getActiveSearchQuery().getRefineFields().get("status");
		    if (status == null || status.equalsIgnoreCase("Any")) {
				Map searchFields = this.getActiveSearchQuery().getRefineFields();
				searchFields.put("status", "Available");
			}
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.studenttaskinboxbar.StudentTaskInboxBar getStudentTaskInboxBar()  {
		if (studentTaskInboxBar == null) {
		    studentTaskInboxBar = (com.webmethods.caf.studenttaskinboxbar.StudentTaskInboxBar)resolveExpression("#{StudentTaskInboxBar}");
		}
		return studentTaskInboxBar;
	}

	public java.lang.String getSearchAndRefreshResultsScript()  {
		
		return searchAndRefreshResultsScript;
	}

	public void setSearchAndRefreshResultsScript(java.lang.String searchAndRefreshResultsScript)  {
		this.searchAndRefreshResultsScript = searchAndRefreshResultsScript;
	}

	@SuppressWarnings("unchecked")
	public DateRange getCreatedRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "createdDateRange" );
	}

	@SuppressWarnings("unchecked")
	public void setCreatedRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "createdDateRange", newVal );
	}

	@SuppressWarnings("unchecked")
	public DateRange getModifiedRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "modifiedDateRange" );
	}

	@SuppressWarnings("unchecked")
	public void setModifiedRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "modifiedDateRange", newVal );
	}

	@SuppressWarnings("unchecked")
	public DateRange getExpiredRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "expirationDateRange" );
	}

	@SuppressWarnings("unchecked")
	public void setExpiredRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "expirationDateRange", newVal );
	}

	@SuppressWarnings("unchecked")
	public Boolean getAcceptedByCurrentUser() {
		Boolean retVal = null;
		Object o = getActiveSearchQuery().getRefineFields().get( "acceptedByCurrentUser" ); //$NON-NLS-1$
		if( o != null && o instanceof Boolean ) {
			retVal = ((Boolean)o);
		}
		return retVal;
	}

	@SuppressWarnings("unchecked")
	public void setAcceptedByCurrentUser( Boolean newVal ) {
		// Only store a true value, false value is stored as null
		// (to prevent only displaying search results where acceptedByCurrent is false)
		if( newVal != null && newVal.booleanValue() ) {
			// 
			getActiveSearchQuery().getRefineFields().put( "acceptedByCurrentUser", newVal ); //$NON-NLS-1$
		}
		else {
			getActiveSearchQuery().getRefineFields().remove( "acceptedByCurrentUser" ); //$NON-NLS-1$
		}
	}

	//Automatically generated getters and setters for portlet properties
	
	public java.lang.Boolean getMarkForSearch()  {
		
		return markForSearch;
	}

	public void setMarkForSearch(java.lang.Boolean markForSearch)  {
		this.markForSearch = markForSearch;
	}

	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
	}

	public void loadSearchQueryDefaults(ISearchQuery searchQuery) {
		super.loadSearchQueryDefaults(searchQuery);
		//assign default search query properties
	
		for (int i = 0; i < SEARCH_QUERY_PROPERTIES.length; i++) {
			String[] properties = SEARCH_QUERY_PROPERTIES[i];
			searchQuery.getRefineFields().put(properties[0], properties[1]);
		}
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.WorkQRole_WSC getGetAvailableWorkQsByUserRole()  {
		if (getAvailableWorkQsByUserRole == null) {
		    getAvailableWorkQsByUserRole = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.WorkQRole_WSC)resolveExpression("#{GetAvailableWorkQsByUserRole}");
		}
	
	    resolveDataBinding(GETAVAILABLEWORKQSBYUSERROLE_PROPERTY_BINDINGS, getAvailableWorkQsByUserRole, "getAvailableWorkQsByUserRole", false, false);
		return getAvailableWorkQsByUserRole;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC getGetTaskTypes()  {
		if (getTaskTypes == null) {
		    getTaskTypes = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC)resolveExpression("#{GetTaskTypes}");
		}
	
	    resolveDataBinding(GETTASKTYPES_PROPERTY_BINDINGS, getTaskTypes, "getTaskTypes", false, false);
		return getTaskTypes;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getGetTaskStatuses()  {
		if (getTaskStatuses == null) {
		    getTaskStatuses = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC)resolveExpression("#{GetTaskStatuses}");
		}
	
	    resolveDataBinding(GETTASKSTATUSES_PROPERTY_BINDINGS, getTaskStatuses, "getTaskStatuses", false, false);
		return getTaskStatuses;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCatForInbox_WSC getGetTaskTypeCategoriesForInbox()  {
		if (getTaskTypeCategoriesForInbox == null) {
		    getTaskTypeCategoriesForInbox = (com.webmethods.caf.is.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCatForInbox_WSC)resolveExpression("#{GetTaskTypeCategoriesForInbox}");
		}
	
	    resolveDataBinding(GETTASKTYPECATEGORIESFORINBOX_PROPERTY_BINDINGS, getTaskTypeCategoriesForInbox, "getTaskTypeCategoriesForInbox", false, false);
		return getTaskTypeCategoriesForInbox;
	}

	public com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider getTaskPriorityMapProvider()  {
		if (taskPriorityMapProvider == null) {
		    taskPriorityMapProvider = (com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider)resolveExpression("#{TaskPriorityMapProvider}");
		}
	
	    resolveDataBinding(TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS, taskPriorityMapProvider, null, false, true);
		return taskPriorityMapProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.search.BaseSearchBarPageBean#getSavedSearchProvider()
	 */
	public ISavedSearchProvider getSavedSearchProvider() {
		if (fSavedSearchProvider == null) {
			fSavedSearchProvider = new DboSavedSearchProvider(getSearchQueryFactory(), "Student Task Saved Searches" );
		}
		return fSavedSearchProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCategoriesByTaskTypeProviderInboxView()  {
		if (categoriesByTaskTypeProviderInboxView == null) {
		    categoriesByTaskTypeProviderInboxView = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CategoriesByTaskTypeProviderInboxView}");
		}
	
	    resolveDataBinding(CATEGORIESBYTASKTYPEPROVIDERINBOXVIEW_PROPERTY_BINDINGS, categoriesByTaskTypeProviderInboxView, "categoriesByTaskTypeProviderInboxView", false, false);
		return categoriesByTaskTypeProviderInboxView;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailableWorkQsProvider()  {
		if (availableWorkQsProvider == null) {
		    availableWorkQsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AvailableWorkQsProvider}");
		}
	
	    resolveDataBinding(AVAILABLEWORKQSPROVIDER_PROPERTY_BINDINGS, availableWorkQsProvider, "availableWorkQsProvider", false, false);
		return availableWorkQsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAppStatProvider()  {
		if (appStatProvider == null) {
		    appStatProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AppStatProvider}");
		}
	
	    resolveDataBinding(APPSTATPROVIDER_PROPERTY_BINDINGS, appStatProvider, "appStatProvider", false, false);
		return appStatProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAppTypesProvider()  {
		if (appTypesProvider == null) {
		    appTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AppTypesProvider}");
		}
	
	    resolveDataBinding(APPTYPESPROVIDER_PROPERTY_BINDINGS, appTypesProvider, "appTypesProvider", false, false);
		return appTypesProvider;
	}

	/**
	 * Action method
	 * Amended doSearch() method saves preference values so that search related preferences are saved
	 * i.e. hideAccerptedByOthers and hideNonSearchResultsColumns
	 * @return performSearch()
	 */
	public String doSearch() {
		
		//Store the preferences
		try
		{
			this.getStudentTaskInboxBar().storePreferences();			
		}
		catch(Exception ex)
		{
			log("Exception in StudentTaskInboxBarDefaultviewView.java");
			log(ex.toString());			
		}
		
		//Perform the search
		return performSearch();
	}

	/**
	 * Action method
	 * This method creates the script which invokes a search from the client side so that the task type preference
	 * is used in the search criteria.  It is used in the beforeRenderResponse method
	 * @return OUTCOME_OK
	 */
	public String createSearchAndRefreshResultsScript() {
	
		String taskResultsPortletAlias = null;
		String scriptString = "";
		
		//Get the alias of the search results portlet from the preference
		try
		{
			taskResultsPortletAlias = this.getStudentTaskInboxBar().getTaskResultsPortletAlias();
		}
		catch(Exception ex)
		{
			log("Exception in StudentTaskInboxBarDefaultviewView.createSearchAndRefreshResultsScript()");
			log(ex.toString());
		}
	
		//If the preference exists construct the script string
		if(taskResultsPortletAlias!=null&&taskResultsPortletAlias.length()>0)
		{
		    scriptString = "Event.observe( window, 'load', function() {"+
	    		"var doSearchHiddenCommand = CAF.model(\""+this.getClientIds().getValue("doSearchHiddenCommand")+"\");"+
	    		"if(doSearchHiddenCommand!=null){doSearchHiddenCommand.go();}"+
	    		"var refreshPanel = CAF.model(\""+this.getClientIds().getValue((taskResultsPortletAlias)+"#searchResultsForm:refreshPanel").toString() + "\");"+
		    	"if(refreshPanel!=null){refreshPanel.refresh();}"+		    
	    		"})";
		}
		
		//Set the searchAndRefreshResultsScript property to the scriptString
		this.setSearchAndRefreshResultsScript(scriptString);
		
		return OUTCOME_OK;
	}

	/**
	 * This method sends to upper case all search fields so that the caseworker can
	 * input search criteria without having to consider case
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void beforeInvokeApplication() {
		super.beforeInvokeApplication();
		
		Map searchFields = this.getActiveSearchQuery().getRefineFields();
		Set entries = searchFields.entrySet();
		Iterator iter = entries.iterator();
		while(iter.hasNext())
		{
			Map.Entry entry = (Map.Entry)iter.next();
			Object key = entry.getKey();
			Object value = entry.getValue();
			//Exclude operator and field keys and also status which is case sensitive task data
			if(key.toString().indexOf(".operator")==-1&&key.toString().indexOf(".field")==-1&&!key.toString().equalsIgnoreCase("status"))
			{
				searchFields.put(key, value.toString().toUpperCase());				
			}
		}
	}

	/**
	 * This method is used as a stage for populating the client side script to perform a search if the request came from
	 * the navigation bar
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetTaskStatuses().refresh();
		this.getGetTaskTypes().refresh();
		this.getGetAvailableWorkQsByUserRole().refresh();
		//Refresh the Category By Task Type WSC for the drop down on the Inbox Bar portlet
		try
		{
			String taskType = this.getStudentTaskInboxBar().getTaskType();
			this.getGetTaskTypeCategoriesForInbox().getParameters().getGetCategoriesByTaskType().setTaskType(taskType);			
			this.getGetTaskTypeCategoriesForInbox().refresh();
		}
		catch(Exception ex)
		{
			log("Exception in StudentTaskInboxBarDefaultviewView.java");
			log(ex.toString());
		}
		
		//If Mark For Search is true the request for the page came from the navigation bar so we need
		//to invoke a search from the client side so that the task type preference is used in the search
		//criteria and the search results are appropriately filtered. Populate the script to do this
		
		if(this.getMarkForSearch())
		{
			this.createSearchAndRefreshResultsScript();			
		}
	}

	/**
	 * Returns the result of a check for date range being set
	 * @param range
	 * @return boolean
	 */
	protected boolean isDateRangeSet( DateRange range ) {
		if( range == null ) {
			return false;
		}
		if( range.getRelativeRange() == null ) {
			return false;
		}
		// range is non empty if it isn't set to "All"
		boolean setToAll = range.getRelativeRange() == DateRange.FIXED && range.getFixedRange() == 0L;
		return !setToAll;
	}

	/**
	 * This method returns the taskType search criteria required from the taskType preference.
	 * @return String
	 */
	@SuppressWarnings("static-access")
	private String getTaskTypeForRefineFields()
	{
	
		String taskType = null;
		
		//Get the taskType preference if any
		try
		{
			taskType = this.getStudentTaskInboxBar().getTaskType();
		}
		catch(Exception ex)
		{
			log("Exception in StudentTaskInboxBarDefaultviewView.getTaskTypeForRefineFields()");
			log(ex.toString());
		}
		
		//Get the request source.  This will be a value of "NAVIGATIONBAR" if the request for the page came from
		//the navigation bar
		HttpServletRequest request = (HttpServletRequest)this.getFacesContext().getExternalContext().getRequest();
		String requestSource = request.getParameter("requestSource");
		
		//If the request has come from the navigation bar set the task type to the TaskType preference 
		if(requestSource!=null&&requestSource.equalsIgnoreCase("NAVIGATIONBAR")&&taskType!=null&&!taskType.equalsIgnoreCase("NOTSPECIFIED")&&taskType.length()>0)
		{
			//If the TaskType preference value is not "NOTSPECIFIED" the request has come for a specific task type so use the TaskType preference
			//Also mark the request for a search to be requested from client on page load.  This makes sure search results are always as requested
			this.setMarkForSearch(true);
			return taskType.toUpperCase();
		}
		//If the TaskType preference value is "NOTSPECIFIED" the request has come from the navigation bar for all task types so return a zero length String
		//Also mark the request for a search to be requested from client on page load.  This makes sure search results are always as requested
		else if(requestSource!=null&&requestSource.equalsIgnoreCase("NAVIGATIONBAR")&&taskType!=null&&taskType.equalsIgnoreCase("NOTSPECIFIED"))
		{
			this.setMarkForSearch(true);
			return "";
		}
		//Otherwise return null so the task type chosen in the dropdown can be used as search criteria
		//Also mark the request so a search is not requested from client on page load as the request wasn't made from the navigation bar
		else
		{
			
			this.initialised = true;
			try {
				this.getStudentTaskInboxBar().setHeaderTitle("My");
			} catch (Exception e) {
				log(e);
			}
			this.setMarkForSearch(false);
			return null;
		}
	}

	/**
	 * Original webMeethods doSearch() method renamed to be called in amended doSearch() method
	 * @return SearchQueryString
	 */
	private String performSearch() {
		return getSearchBarControl().getControlBean().constructSearchQueryString();
	}
}