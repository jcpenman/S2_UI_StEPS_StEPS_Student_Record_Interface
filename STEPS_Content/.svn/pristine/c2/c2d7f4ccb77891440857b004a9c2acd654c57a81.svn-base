package com.webmethods.caf.studyabroad;

public class StudyAbroadInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	private java.lang.Boolean isStudyAbroad;
	private java.lang.String studyCountry;
	private java.lang.String startDate;
	private java.lang.String endDate;
	private com.webmethods.caf.studyabroad.ExchangeType exchangeType = null;
	private static final String[][] EXCHANGETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setIsStudyAbroad(false);
    	this.setStudyCountry("");
    	this.getExchangeType().release();
    	this.setStartDate("");
    	this.setEndDate("");
    }

	public java.lang.Boolean getIsStudyAbroad()  {
		
		return isStudyAbroad;
	}

	public void setIsStudyAbroad(java.lang.Boolean isStudyAbroad)  {
		this.isStudyAbroad = isStudyAbroad;
	}

	public java.lang.String getStudyCountry()  {
		
		return studyCountry;
	}

	public void setStudyCountry(java.lang.String studyCountry)  {
		this.studyCountry = studyCountry;
	}

	public com.webmethods.caf.studyabroad.ExchangeType getExchangeType()  {
		if (exchangeType == null) {
			exchangeType = new com.webmethods.caf.studyabroad.ExchangeType();
		}
	
	    resolveDataBinding(EXCHANGETYPE_PROPERTY_BINDINGS, exchangeType, "exchangeType", false, false);
		return exchangeType;
	}

	public void setExchangeType(com.webmethods.caf.studyabroad.ExchangeType exchangeType)  {
		this.exchangeType = exchangeType;
	}

	public java.lang.String getStartDate()  {
		
		return startDate;
	}

	public void setStartDate(java.lang.String startDate)  {
		this.startDate = startDate;
	}

	public java.lang.String getEndDate()  {
		
		return endDate;
	}

	public void setEndDate(java.lang.String endDate)  {
		this.endDate = endDate;
	};
}