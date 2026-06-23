package com.webmethods.caf.recordlock;

public class RecordLockInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean executeDropLockOnUnload;
	private java.lang.Boolean executeRequestLockOnLoad;
	private java.lang.Boolean refreshOtherPortlets;
	private java.lang.String executeRecordLockSessionData;
	private java.lang.Integer refreshIntervalProperty;
	private java.lang.String recordLockingRefreshScript;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setExecuteDropLockOnUnload(false);
    	this.setExecuteRecordLockSessionData("false");
    	this.setExecuteRequestLockOnLoad(false);
    	this.setRecordLockingRefreshScript("");
    	this.setRefreshIntervalProperty(0);
    	this.setRefreshOtherPortlets(false);
    }

	public java.lang.Boolean getExecuteDropLockOnUnload()  {
		
		return executeDropLockOnUnload;
	}

	public void setExecuteDropLockOnUnload(java.lang.Boolean executeDropLockOnUnload)  {
		this.executeDropLockOnUnload = executeDropLockOnUnload;
	}

	public java.lang.Boolean getExecuteRequestLockOnLoad()  {
		
		return executeRequestLockOnLoad;
	}

	public void setExecuteRequestLockOnLoad(java.lang.Boolean executeRequestLockOnLoad)  {
		this.executeRequestLockOnLoad = executeRequestLockOnLoad;
	}

	public java.lang.Boolean getRefreshOtherPortlets()  {
		
		return refreshOtherPortlets;
	}

	public void setRefreshOtherPortlets(java.lang.Boolean refreshOtherPortlets)  {
		this.refreshOtherPortlets = refreshOtherPortlets;
	}

	public java.lang.String getExecuteRecordLockSessionData()  {
		
		return executeRecordLockSessionData;
	}

	public void setExecuteRecordLockSessionData(java.lang.String executeRecordLockSessionData)  {
		this.executeRecordLockSessionData = executeRecordLockSessionData;
	}

	public java.lang.Integer getRefreshIntervalProperty()  {
		
		return refreshIntervalProperty;
	}

	public void setRefreshIntervalProperty(java.lang.Integer refreshIntervalProperty)  {
		this.refreshIntervalProperty = refreshIntervalProperty;
	}

	public java.lang.String getRecordLockingRefreshScript()  {
		
		return recordLockingRefreshScript;
	}

	public void setRecordLockingRefreshScript(java.lang.String recordLockingRefreshScript)  {
		this.recordLockingRefreshScript = recordLockingRefreshScript;
	};
}