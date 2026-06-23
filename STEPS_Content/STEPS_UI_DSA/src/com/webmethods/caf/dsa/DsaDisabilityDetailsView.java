package com.webmethods.caf.dsa;

import java.util.ArrayList;
import java.util.Objects;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.DisabilityMap;
import com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstuddisabilitytypes_wsd.studDisabilityTypes;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "DsaDisabilityDetailsView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Dsa/DisabilityDetails", beanType = BeanType.PAGE)
public class DsaDisabilityDetailsView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	
	private ArrayList<DisabilityCategoryAndTypeList> disabilityList = null;

	private com.webmethods.caf.dsa.StudentPrimaryKeys studentPrimaryKeys = null;
	
	private com.webmethods.caf.dsa.ClientSideError clientSideError = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider disabilityListProvider = null;

	
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	
	private transient com.webmethods.caf.dsa.Dsa dsa = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.GetDefaultDisabilities_WSC getDefaultDisabilities = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.InsertStudDisabilityTypes_WSC insertStudDisabilityTypes = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstuddisabilitytypes_wsd.GetStudDisabilityTypes_WSC getStudDisabilityTypes = null;

	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CREATECLIENTSIDEMESSAGE_PROPERTY_BINDINGS = new String[][] {};
	
	
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.authenticationMethod}", "1"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
	};

	private static final String[][] DISABILITYLIST_PROPERTY_BINDINGS = new String[][] {
	};
	
	private static final String[][] STUDENTPRIMARYKEYS_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] INSERTSTUDDISABILITYTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{insertStudDisabilityTypes.authCredentials.authenticationMethod}", "1"},
		{"#{insertStudDisabilityTypes.authCredentials.requiresAuth}", "true"},
		{"#{insertStudDisabilityTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:insertStudDisabilityTypes_WSD"},
		{"#{insertStudDisabilityTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertStudDisabilityTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertStudDisabilityTypes.autoRefresh}", "true"},
	};


	private static final String[][] GETSTUDDISABILITYTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudDisabilityTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getStudDisabilityTypes.authCredentials.requiresAuth}", "true"},
		{"#{getStudDisabilityTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getStudDisabilityTypes_WSD"},
		{"#{getStudDisabilityTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudDisabilityTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudDisabilityTypes.autoRefresh}", "true"},
	};

	private static final String[][] UPDATEDISABILITYTYPES_PROPERTY_BINDINGS = new String[][] {
	};

	private static final String[][] DISABILITYLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{disabilityListProvider.rowType}", "com.webmethods.caf.dsa.DisabilityCategoryAndTypeList"},
		{"#{disabilityListProvider.rowVariable}", "disabilityList"},
		{"#{disabilityListProvider.rowIdBinding}", "#{disabilityList.rowId}"},
		{"#{disabilityListProvider.list}", "#{DsaDisabilityDetailsView.disabilityList}"},
		{"#{disabilityListProvider.parentIdBinding}", "#{disabilityList.parentId}"},
		{"#{disabilityListProvider.autoRefresh}", "false"},
	};

	private static final String[][] GETDEFAULTDISABILITIES_PROPERTY_BINDINGS = new String[][] {
		{"#{getDefaultDisabilities.authCredentials.authenticationMethod}", "1"},
		{"#{getDefaultDisabilities.authCredentials.requiresAuth}", "true"},
		{"#{getDefaultDisabilities.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDefaultDisabilities_WSD"},
		{"#{getDefaultDisabilities.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDefaultDisabilities.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDefaultDisabilities.autoRefresh}", "true"},
	};


	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	public com.webmethods.caf.dsa.Dsa getDsa()  {
		if (dsa == null) {
		    dsa = (com.webmethods.caf.dsa.Dsa)resolveExpression("#{Dsa}");
		}
		return dsa;
	}

	public String action() {
	    
		return null;
	}
	
	public com.webmethods.caf.dsa.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.dsa.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}
	
	public String createClientSideMessage() {

		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());

		resolveDataBinding(CREATECLIENTSIDEMESSAGE_PROPERTY_BINDINGS, this, "createClientSideMessage.this", true, false);
		return null;
	}
	

	/**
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

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.GetDefaultDisabilities_WSC getGetDefaultDisabilities()  {
		if (getDefaultDisabilities == null) {
		    getDefaultDisabilities = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdefaultdisabilities_wsd.GetDefaultDisabilities_WSC)resolveExpression("#{GetDefaultDisabilities}");
		}
	
	    resolveDataBinding(GETDEFAULTDISABILITIES_PROPERTY_BINDINGS, getDefaultDisabilities, "getDefaultDisabilities", false, false);
		return getDefaultDisabilities;
	}
	
	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getDisabilityListProvider() {
		if (disabilityListProvider == null) {
			disabilityListProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider) resolveExpression("#{DisabilityListProvider}");
		}

		resolveDataBinding(DISABILITYLISTPROVIDER_PROPERTY_BINDINGS, disabilityListProvider, "disabilityListProvider", false, false);
		return disabilityListProvider;
	}
	
	public com.webmethods.caf.dsa.StudentPrimaryKeys getStudentPrimaryKeys() {
		if (studentPrimaryKeys == null) {
			studentPrimaryKeys = (com.webmethods.caf.dsa.StudentPrimaryKeys) resolveExpression("#{studentPrimaryKeys}");
		}

		resolveDataBinding(STUDENTPRIMARYKEYS_PROPERTY_BINDINGS, studentPrimaryKeys, "studentPrimaryKeys", false, false);
		return studentPrimaryKeys;
	}
	
	public ArrayList<DisabilityCategoryAndTypeList> getDisabilityList()  {
		if (disabilityList == null) {
			disabilityList = new ArrayList<DisabilityCategoryAndTypeList>();
		}
	
	    resolveDataBinding(DISABILITYLIST_PROPERTY_BINDINGS, disabilityList, "disabilityList", false, false);
		return disabilityList;
	}

	public void setDisabilityList(ArrayList<DisabilityCategoryAndTypeList> disabilityList)  {
		this.disabilityList = disabilityList;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.InsertStudDisabilityTypes_WSC getInsertStudDisabilityTypes()  {
		if (insertStudDisabilityTypes == null) {
		    insertStudDisabilityTypes = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.InsertStudDisabilityTypes_WSC)resolveExpression("#{InsertStudDisabilityTypes}");
		}
	
	    resolveDataBinding(INSERTSTUDDISABILITYTYPES_PROPERTY_BINDINGS, insertStudDisabilityTypes, "insertStudDisabilityTypes", false, false);
		return insertStudDisabilityTypes;
	}


	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstuddisabilitytypes_wsd.GetStudDisabilityTypes_WSC getGetStudDisabilityTypes()  {
		if (getStudDisabilityTypes == null) {
		    getStudDisabilityTypes = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstuddisabilitytypes_wsd.GetStudDisabilityTypes_WSC)resolveExpression("#{GetStudDisabilityTypes}");
		}
	
	    resolveDataBinding(GETSTUDDISABILITYTYPES_PROPERTY_BINDINGS, getStudDisabilityTypes, "getStudDisabilityTypes", false, false);
		return getStudDisabilityTypes;
	}

	

	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetDefaultDisabilities().refresh();
		this.loadDisabilityMap();
		
		this.getDisabilityListProvider().refresh();
		this.getGetStudDisabilityTypes().getParameters().getGetStudDisabilityTypes().setStudRef(this.getStudentPrimaryKeys().getStud_ref_no());
		this.getGetStudDisabilityTypes().getParameters().getGetStudDisabilityTypes().setSession(this.getStudentPrimaryKeys().getSession_code());
		this.getGetStudDisabilityTypes().refresh();
		this.loadStudDisabilityTypes();
	
	}

	/**
	 * If any existing disability types exist set them to selected in the {@linkplain DisabilityMap}
	 */
	private void loadStudDisabilityTypes() {
		// Check types exist
		if (!Objects.equals(this.getGetStudDisabilityTypes().getResult()[0], null)) {

			studDisabilityTypes sdTypes[] = this.getGetStudDisabilityTypes().getResult(); 
		
			log("Disability types exist ");
			for (int i = 0; i < sdTypes.length; i++) {
				
				// Set this row as selected on the {@link getDisabilityListProvider()} as the 
				// select row checkbox has nowhere to bind a value
				int rowIndex = getDisabilityListProviderRowForTypeId(Integer.parseInt(sdTypes[i].getTypeId()));
				if (rowIndex > 0) {
					this.getDisabilityListProvider().setRowIndex(rowIndex);
					this.getDisabilityListProvider().setRowSelected(true); // Set the row to selected
					this.getDisabilityList().get(rowIndex).setSelected(true);
					// Add any custom information 
					this.getDisabilityList().get(rowIndex).setNotListedInfo(sdTypes[i].getNotListedInfo());
				}
				
			}
		}
		
	}
	
	/**
	 * Get the row index of this disability type
	 * 
	 * @param typeId disability type Id
	 * @return row index
	 */
	private int getDisabilityListProviderRowForTypeId (int typeId) {
		
		for (int i = 0; i < this.getDisabilityListProvider().getRowCount(); i++) {
			this.getDisabilityListProvider().setRowIndex(i);
			DisabilityCategoryAndTypeList list = (DisabilityCategoryAndTypeList) this.getDisabilityListProvider().getCurrentRow();
			if (list.getTypeId() == typeId) {
				return i;
			}
				
		}
		return -1;
	}
	
	public String updateDisabilityTypes() {
		// Get the selected rows
		log("Updating Disability Types************************");
		com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.studDisabilityTypes[] sdTypes = 
				new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.studDisabilityTypes[this.getDisabilityList().size()];
		int i=0;
		
		// Functions for ordinary checkbox
		for (DisabilityCategoryAndTypeList ob : this.getDisabilityList()) {
			
			if (ob.isSelected()) {
				com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.studDisabilityTypes type = 
						new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.studDisabilityTypes();
				log("INSERT LIST = " + ob.getTypeId());
				log("setNotListedInfo = " + ob.getNotListedInfo());
				log("***************I = "+i);
				type.setTypeId(Integer.toString(ob.getTypeId()));
				type.setNotListedInfo(ob.getNotListedInfo());
				sdTypes[i] = type;
				i++;
			}
			
		}
		//copy array into smaller version
		com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.studDisabilityTypes[] sdTypesTrimmed = 
				new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertstuddisabilitytypes_wsd.studDisabilityTypes[i];
		System.arraycopy(sdTypes, 0, sdTypesTrimmed, 0, i);

		this.getInsertStudDisabilityTypes().getParameters().getInsertStudDisabilityTypes().setStudRefIn(this.getStudentPrimaryKeys().getStud_ref_no());
		this.getInsertStudDisabilityTypes().getParameters().getInsertStudDisabilityTypes().setSessionIn(this.getStudentPrimaryKeys().getSession_code());
		this.getInsertStudDisabilityTypes().getParameters().getInsertStudDisabilityTypes()
				.setLastUpdatedBy(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
		
		this.getInsertStudDisabilityTypes().getParameters().getInsertStudDisabilityTypes().setStudDisabilityTypes(sdTypesTrimmed);
		this.getInsertStudDisabilityTypes().refresh();
		
	    resolveDataBinding(UPDATEDISABILITYTYPES_PROPERTY_BINDINGS, this, "updateDisabilityTypes.this", true, false);
		return null;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		
	}
	
	/**
	 * Set up the list for the data tree
	 */
	protected void loadDisabilityMap() {
		
		ArrayList<DisabilityCategoryAndTypeList> disCatTypeList = new ArrayList<DisabilityCategoryAndTypeList>();
		
		DisabilityMap dmap[] = this.getGetDefaultDisabilities().getResult();

		// track parent id
		int treeParentId = 0;
		// track the row
		int treeRowId = 1;
		// category and type on same row so we repeat row after adding new category to get the type
		boolean repeatRow = false;
		
		for (int i = 0; i < dmap.length; i++) {
			DisabilityCategoryAndTypeList list = new DisabilityCategoryAndTypeList();
			
			if (i != 0 && dmap[i].getCategoryId().equalsIgnoreCase(dmap[i-1].getCategoryId()) || repeatRow) {
				list.setParentId(treeParentId);
				list.setRowId(treeRowId);
				list.setTypeName(dmap[i].getTypeName());
				list.setTypeId(Integer.parseInt(dmap[i].getTypeId()));
				repeatRow = false;
			} else {
				list.setParentId(0);
				list.setRowId(treeRowId);
				list.setCategoryName(dmap[i].getCategoryName());
				treeParentId = list.getRowId(); //Set new category row as parent ID
				repeatRow = true; //Include type for this row
				i--;
				
			}
			treeRowId++;
			disCatTypeList.add(list);
			//log(list.getParentId() + "| " +list.getCategoryName() + "| "+ list.getRowId()+"| " + list.getTypeName());
			list = null;
		}
		this.setDisabilityList(disCatTypeList);
		
	}
	
	

	
}