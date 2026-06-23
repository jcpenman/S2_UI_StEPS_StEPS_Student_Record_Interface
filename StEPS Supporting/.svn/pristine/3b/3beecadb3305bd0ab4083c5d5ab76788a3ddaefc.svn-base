/**
 * 
 */
package com.webmethods.caf.displayportlet;

/**
 * @author Paddy
 *
 */

public class DisplayPortletDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.displayportlet.DisplayPortlet displayPortlet = null;
	private java.lang.String refreshContentScript;
	private java.lang.String portletReceive;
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

	public com.webmethods.caf.displayportlet.DisplayPortlet getDisplayPortlet()  {
		if (displayPortlet == null) {
		    displayPortlet = (com.webmethods.caf.displayportlet.DisplayPortlet)resolveExpression("#{DisplayPortlet}");
		}
		return displayPortlet;
	}

	public java.lang.String getPortletReceive()  {
		
		return portletReceive;
	}

	public void setPortletReceive(java.lang.String portletReceive)  {
		this.portletReceive = portletReceive;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
	}
	
	private void updateVariables() {
		try {
			this.setPortletReceive(this.getDisplayPortlet().getPortletReceive());
		} catch (Exception e) {
			log(e);
		}
	}

}