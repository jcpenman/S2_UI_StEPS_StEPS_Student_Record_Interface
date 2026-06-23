/**
 * 
 */
package com.webmethods.caf.dummycontentportlet;

import com.webmethods.caf.faces.data.portal.PortalItemModel;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.service.meta2.thing.IThingID;
import com.webmethods.portal.system.IURI;
import com.webmethods.portal.system.PortalSystem;

/**
 * @author Paddy
 *
 */

public class DummyContentPortletDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.dummycontentportlet.DummyContentPortlet dummyContentPortlet = null;
	private java.lang.String currentPageAlias;
	private java.lang.String currentPortletAlias;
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

	public com.webmethods.caf.dummycontentportlet.DummyContentPortlet getDummyContentPortlet()  {
		if (dummyContentPortlet == null) {
		    dummyContentPortlet = (com.webmethods.caf.dummycontentportlet.DummyContentPortlet)resolveExpression("#{DummyContentPortlet}");
		}
		return dummyContentPortlet;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			this.setCurrentPageAlias(this.getPageAlias());
			this.setCurrentPortletAlias(this.getPortletAlias());
		} catch (PortalException e) {
			log(e);
		}
	}
	
	private java.lang.String getPageAlias() throws PortalException {
		IURI myParentAlias = PortalSystem.getPortalSystem().acquireURI("current.resource.parent");

		String pageAlias = null;
		
		if(myParentAlias instanceof IThingID) {
			IThingID id = (IThingID) myParentAlias;
			PortalItemModel item = new PortalItemModel(id);
			
			String[] aliases = item.getAliases();
			if(aliases.length > 0) {
				pageAlias = aliases[0];
			} else {
				pageAlias = "No aliases for page";
			}
			
		}
		return pageAlias;
	}

	private java.lang.String getPortletAlias() throws PortalException {
		IURI myParentAlias = PortalSystem.getPortalSystem().acquireURI("current.resource");
		String portletAlias = null;
		
		if(myParentAlias instanceof IThingID) {
			IThingID id = (IThingID) myParentAlias;
			PortalItemModel item = new PortalItemModel(id);
			
			String[] aliases = item.getAliases();
			if(aliases.length > 0) {
				portletAlias = aliases[0];
			} else {
				portletAlias = "No aliases for portlet";
			}
			
		}
		return portletAlias;
	}

	public java.lang.String getCurrentPageAlias()  {
		
		return currentPageAlias;
	}

	public void setCurrentPageAlias(java.lang.String currentPageAlias)  {
		this.currentPageAlias = currentPageAlias;
	}

	public java.lang.String getCurrentPortletAlias()  {
		
		return currentPortletAlias;
	}

	public void setCurrentPortletAlias(java.lang.String currentPortletAlias)  {
		this.currentPortletAlias = currentPortletAlias;
	}
}