/**
 * 
 */
package com.webmethods.caf.docregister;

/**
 * @author SAAS02
 *
 */

public class DocRegisterDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.docregister.DocRegister docRegister = null;
	private java.lang.String stud_ref_no;
	private static final String[][] DOCREGOUTPUTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DocRegOutputProvider.object}", "#{DocRegisterDefaultviewView.getDocRegister.result.docRegOutput}"},
	};
	private static final String[][] GETDOCREGISTER_PROPERTY_BINDINGS = new String[][] {
		{"#{getDocRegister.authCredentials.requiresAuth}", "true"},
		{"#{getDocRegister.parameters.getDocRegister.stud_ref_no}", "#{DocRegisterDefaultviewView.stud_ref_no}"},
		{"#{getDocRegister.autoRefresh}", "true"},
	};
	private com.webmethods.caf.is.wsclient.grass_ui.docregister.wsd.getdocreg_wsd.GetDocReg_WSC getDocReg = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider documentRegisterProvider = null;
	private static final String[][] DOCUMENTREGISTERPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DocumentRegisterProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.docregister.wsd.getdocreg_wsd.DocumentRegisterRow"},
		{"#{DocumentRegisterProvider.rowVariable}", "documentRegister"},
		{"#{DocumentRegisterProvider.array}", "#{DocRegisterDefaultviewView.getDocReg.result.documentRegister}"},
	};
	private static final String[][] GETDOCREG_PROPERTY_BINDINGS = new String[][] {
		{"#{getDocReg.authCredentials.requiresAuth}", "true"},
		{"#{getDocReg.autoRefresh}", "false"},
		{"#{getDocReg.parameters.getDocReg.stud_ref_no_in}", "#{DocRegisterDefaultviewView.stud_ref_no}"},
		{"#{getDocReg.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.DocRegister.WSD:getDocReg_WSD"},
		{"#{getDocReg.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDocReg.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.docregister.DocRegister getDocRegister()  {
		if (docRegister == null) {
		    docRegister = (com.webmethods.caf.docregister.DocRegister)resolveExpression("#{DocRegister}");
		}
		return docRegister;
	}

	public java.lang.String getStud_ref_no()  {
		
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.docregister.wsd.getdocreg_wsd.GetDocReg_WSC getGetDocReg()  {
		if (getDocReg == null) {
		    getDocReg = (com.webmethods.caf.is.wsclient.grass_ui.docregister.wsd.getdocreg_wsd.GetDocReg_WSC)resolveExpression("#{GetDocReg}");
		}
	
	    resolveDataBinding(GETDOCREG_PROPERTY_BINDINGS, getDocReg, "getDocReg", false, false);
		return getDocReg;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getDocumentRegisterProvider()  {
		if (documentRegisterProvider == null) {
		    documentRegisterProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{DocumentRegisterProvider}");
		}
	
	    resolveDataBinding(DOCUMENTREGISTERPROVIDER_PROPERTY_BINDINGS, documentRegisterProvider, "documentRegisterProvider", false, false);
		return documentRegisterProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		this.getGetDocReg().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_ref_no(this.getDocRegister().getStud_ref_no());
			}
		catch (Exception e) {
			log(e);
		}
	}
	
}