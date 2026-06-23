/**
 * 
 */
package com.webmethods.caf.allunattachedfiles;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */

@ManagedBean(name = "AllUnattachedFilesDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "AllUnattachedFiles/default", beanType = BeanType.PAGE)
public class AllUnattachedFilesDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.allunattachedfiles.AllUnattachedFiles allUnattachedFiles = null;
	private java.lang.String unattachedShellCount;
	private java.lang.String unattachedShellCountColour;
	private java.lang.Boolean unattachedFilesPresent;
	private java.util.ArrayList<com.webmethods.caf.allunattachedfiles.AllUnattached> allUnattachedShellLetters = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.GetAllUnattachedFiles_WSC getAllUnattachedFiles = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider allUnattachedShellLettersProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ALLUNATTACHEDFILES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ALLUNATTACHED_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PROPERTY_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ALLUNATTACHEDSHELLLETTERS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ALLUNATTACHEDSHELLLETTERSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{allUnattachedShellLettersProvider.rowType}", "com.webmethods.caf.allunattachedfiles.AllUnattached"},
		{"#{allUnattachedShellLettersProvider.rowVariable}", "allUnattachedShellLetter"},
		{"#{allUnattachedShellLettersProvider.rowIdBinding}", "#{allUnattachedShellLetter.rowID}"},
		{"#{allUnattachedShellLettersProvider.list}", "#{AllUnattachedFilesDefaultviewView.allUnattachedShellLetters}"},
		{"#{allUnattachedShellLettersProvider.parentIdBinding}", "#{allUnattachedShellLetter.parentRowID}"},
	};
	private static final java.lang.String RED = "color: #FF8080";
	private static final java.lang.String BLACK = "color: #000000";
	private static final String[][] GETALLUNATTACHEDFILES_PROPERTY_BINDINGS = new String[][] {
		{"#{getAllUnattachedFiles.authCredentials.requiresAuth}", "true"},
		{"#{getAllUnattachedFiles.parameters.getAllUnattachedFiles.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{getAllUnattachedFiles.autoRefresh}", "false"},
		{"#{getAllUnattachedFiles.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ShellLetters.WSD:getUnattachedFiles_WSD"},
		{"#{getAllUnattachedFiles.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAllUnattachedFiles.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.setUnattachedShellCountColour(BLACK);
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.allunattachedfiles.AllUnattachedFiles getAllUnattachedFiles()  {
		if (allUnattachedFiles == null) {
		    allUnattachedFiles = (com.webmethods.caf.allunattachedfiles.AllUnattachedFiles)resolveExpression("#{AllUnattachedFiles}");
		}
		return allUnattachedFiles;
	}

	public java.util.ArrayList<com.webmethods.caf.allunattachedfiles.AllUnattached> getAllUnattachedShellLetters()  {
		if (allUnattachedShellLetters == null) {
			allUnattachedShellLetters = new java.util.ArrayList<com.webmethods.caf.allunattachedfiles.AllUnattached>();
		}
	
	    resolveDataBinding(ALLUNATTACHEDSHELLLETTERS_PROPERTY_BINDINGS, allUnattachedShellLetters, "allUnattachedShellLetters", false, false);
		return allUnattachedShellLetters;
	}

	public java.lang.Boolean getUnattachedFilesPresent()  {
		
		return unattachedFilesPresent;
	}

	public void setUnattachedFilesPresent(java.lang.Boolean unattachedFilesPresent)  {
		this.unattachedFilesPresent = unattachedFilesPresent;
	}

	public void setAllUnattachedShellLetters(java.util.ArrayList<com.webmethods.caf.allunattachedfiles.AllUnattached> allUnattachedShellLetters)  {
		this.allUnattachedShellLetters = allUnattachedShellLetters;
	}

	public java.lang.String getUnattachedShellCount()  {
		
		return unattachedShellCount;
	}

	public void setUnattachedShellCount(java.lang.String unattachedShellCount)  {
		this.unattachedShellCount = unattachedShellCount;
	}

	public java.lang.String getUnattachedShellCountColour()  {
		
		return unattachedShellCountColour;
	}

	public void setUnattachedShellCountColour(java.lang.String unattachedShellCountColour)  {
		this.unattachedShellCountColour = unattachedShellCountColour;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.GetAllUnattachedFiles_WSC getGetAllUnattachedFiles()  {
		if (getAllUnattachedFiles == null) {
		    getAllUnattachedFiles = (com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.GetAllUnattachedFiles_WSC)resolveExpression("#{GetAllUnattachedFiles}");
		}
	
	    resolveDataBinding(GETALLUNATTACHEDFILES_PROPERTY_BINDINGS, getAllUnattachedFiles, "getAllUnattachedFiles", false, false);
		return getAllUnattachedFiles;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getAllUnattachedShellLettersProvider()  {
		if (allUnattachedShellLettersProvider == null) {
		    allUnattachedShellLettersProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{AllUnattachedShellLettersProvider}");
		}
	
	    resolveDataBinding(ALLUNATTACHEDSHELLLETTERSPROVIDER_PROPERTY_BINDINGS, allUnattachedShellLettersProvider, "allUnattachedShellLettersProvider", false, false);
		return allUnattachedShellLettersProvider;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetAllUnattachedFiles().refresh();
		this.checkTreeRequired();
		if(this.getUnattachedFilesPresent()) {
			this.createTree();
			this.showCount();
		}
	}

	private void showCount() {
		if(this.getGetAllUnattachedFiles().getResult().getAllMyFiles() != null) {
			this.setUnattachedShellCount(Integer.toString(this.getGetAllUnattachedFiles().getResult().getAllMyFiles().length));
			if(this.getGetAllUnattachedFiles().getResult().getAllMyFiles().length > 9) {
				this.setUnattachedShellCountColour(RED);
			} else {
				this.setUnattachedShellCountColour(BLACK);
			}
		} else {
			this.setUnattachedShellCount("0");
			this.setUnattachedShellCountColour(BLACK);
		}
		
	}

	private void createTree() {
		if (this.getGetAllUnattachedFiles().getResult().getAllMyFiles() != null && this.getGetAllUnattachedFiles().getResult().getAllMyFiles().length > 0) {
			String nodeName = "";
			log("CHECK---------"+nodeName.equals(""));
			int row = 0;
			int parentRow = 0;
			this.setAllUnattachedShellLetters(null);
			AllUnattached au = null;
			com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.AllMyFile[] amf = this
					.getGetAllUnattachedFiles().getResult().getAllMyFiles();
			for (int i = 0; i < amf.length; i++) {
				au = new AllUnattached();
				if (amf[i]!=null && !nodeName.equals(amf[i].getStudRefNo())) {
					nodeName = amf[i].getStudRefNo();
					parentRow = row;
	
					au.setRowID(Integer.toString(row));
					au.setParentRowID("");
					au.setNodeName(nodeName);
					this.getAllUnattachedShellLetters().add(au);
					au = new AllUnattached();
					row++;
					nodeName = amf[i].getStudRefNo();
					au.setStudRefNo(amf[i].getStudRefNo());
					au.setFullName(amf[i].getFullName());
					au.setName(amf[i].getName());
					au.setCreated(amf[i].getCreated());
				} else if (amf[i]!=null){
					nodeName = amf[i].getStudRefNo();
					au.setStudRefNo(amf[i].getStudRefNo());
					au.setFullName(amf[i].getFullName());
					au.setName(amf[i].getName());
					au.setCreated(amf[i].getCreated());
	
				}
				au.setRowID(Integer.toString(row));
				au.setParentRowID(Integer.toString(parentRow));
				au.setNodeName(nodeName);
				this.getAllUnattachedShellLetters().add(au);
				au = null;
	
				row++;
	
			}
		}
	}

	private void checkTreeRequired() {
		if (this.getGetAllUnattachedFiles().getResult().getAllMyFiles() != null && this.getGetAllUnattachedFiles().getResult().getAllMyFiles().length > 0) 
		{
			com.webmethods.caf.is.wsclient.steps_ui_student.shellletters.wsd.getunattachedfiles_wsd.AllMyFile[] amf = this.getGetAllUnattachedFiles().getResult().getAllMyFiles();
			if((amf[0]!=null && amf[0].getStudRefNo() == null) || (amf[0]!=null && amf[0].getStudRefNo().equalsIgnoreCase(""))) {
				this.setUnattachedFilesPresent(false);
			} else {
				this.setUnattachedFilesPresent(true);
			}
		} else {
			this.setUnattachedFilesPresent(false);
		}
		
	}

}