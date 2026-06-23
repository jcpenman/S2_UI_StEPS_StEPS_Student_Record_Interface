package com.webmethods.caf.studentquery;

public class TimelineTree extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String rowID;
	private java.lang.String parentRowID;
	private java.lang.String nodeName;
	private java.lang.String studSessionId;
	private java.lang.String db;
	private java.lang.String sessionCode;
	private java.lang.String studCrseYearId;
	private java.lang.String instCode;
	private java.lang.String instName;
	private java.lang.String crseCode;
	private java.lang.String crseName;
	private java.lang.String crseYearNo;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setRowID("");
    	this.setParentRowID("");
    	this.setNodeName("");
    	this.setStudSessionId("");
    	this.setDb("");
    	this.setSessionCode("");
    	this.setStudCrseYearId("");
    	this.setInstCode("");
    	this.setInstName("");
    	this.setCrseCode("");
    	this.setCrseName("");
    	this.setCrseYearNo("");
    }

	public java.lang.String getNodeName() {
		return nodeName;
	}

	public void setNodeName(java.lang.String nodeName) {
		this.nodeName = nodeName;
	}

	public java.lang.String getRowID()  {
		
		return rowID;
	}

	public void setRowID(java.lang.String rowID)  {
		this.rowID = rowID;
	}

	public java.lang.String getParentRowID()  {
		
		return parentRowID;
	}

	public void setParentRowID(java.lang.String parentRowID)  {
		this.parentRowID = parentRowID;
	}

	public java.lang.String getStudSessionId()  {
		
		return studSessionId;
	}

	public void setStudSessionId(java.lang.String studSessionId)  {
		this.studSessionId = studSessionId;
	}

	public java.lang.String getDb()  {
		
		return db;
	}

	public void setDb(java.lang.String db)  {
		this.db = db;
	}

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}

	public java.lang.String getStudCrseYearId()  {
		
		return studCrseYearId;
	}

	public void setStudCrseYearId(java.lang.String studCrseYearId)  {
		this.studCrseYearId = studCrseYearId;
	}

	public java.lang.String getInstCode()  {
		
		return instCode;
	}

	public void setInstCode(java.lang.String instCode)  {
		this.instCode = instCode;
	}

	public java.lang.String getInstName()  {
		
		return instName;
	}

	public void setInstName(java.lang.String instName)  {
		this.instName = instName;
	}

	public java.lang.String getCrseCode()  {
		
		return crseCode;
	}

	public void setCrseCode(java.lang.String crseCode)  {
		this.crseCode = crseCode;
	}

	public java.lang.String getCrseName()  {
		
		return crseName;
	}

	public void setCrseName(java.lang.String crseName)  {
		this.crseName = crseName;
	}

	public java.lang.String getCrseYearNo()  {
		
		return crseYearNo;
	}

	public void setCrseYearNo(java.lang.String crseYearNo)  {
		this.crseYearNo = crseYearNo;
	};
}