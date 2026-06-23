package com.webmethods.caf.studyabroad;

public class ExchangeType extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean erasmus;
	private java.lang.Boolean nonErasmus;
	private java.lang.Boolean nonExchange;
	private java.lang.String exchangeType;
	private static final String[][] CHANGEEXCHANGETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REFRESHEXCHANGETYPE_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setErasmus(false);
    	this.setNonErasmus(false);
    	this.setNonExchange(false);
    }

	public java.lang.Boolean getErasmus()  {
		
		return erasmus;
	}

	public void setErasmus(java.lang.Boolean erasmus)  {
		this.erasmus = erasmus;
	}

	public java.lang.Boolean getNonErasmus()  {
		
		return nonErasmus;
	}

	public void setNonErasmus(java.lang.Boolean nonErasmus)  {
		this.nonErasmus = nonErasmus;
	}

	public java.lang.Boolean getNonExchange()  {
		
		return nonExchange;
	}

	public void setNonExchange(java.lang.Boolean nonExchange)  {
		this.nonExchange = nonExchange;
	}

	public java.lang.String getExchangeType()  {
		
		return exchangeType;
	}

	public void setExchangeType(java.lang.String exchangeType)  {
		this.exchangeType = exchangeType;
	}

	public String changeExchangeType() {
		if(this.getExchangeType().equalsIgnoreCase("ERASMUS")) {
	    	this.setErasmus(true);
	    	this.setNonErasmus(false);
	    	this.setNonExchange(false);
	    } else if(this.getExchangeType().equalsIgnoreCase("NONERASMUS")) {
	    	this.setErasmus(false);
	    	this.setNonErasmus(true);
	    	this.setNonExchange(false);
	    } else {//this.getExchangeType().equalsIgnoreCase("NONEXCHANGE")
	    	this.setErasmus(false);
	    	this.setNonErasmus(false);
	    	this.setNonExchange(true);
	    }
	    
		return OUTCOME_OK;
	}

	public String refreshExchangeType() {
	    if(this.getErasmus()) {
	    	this.setExchangeType("ERASMUS");
	    } else if(this.getNonErasmus()) {
	    	this.setExchangeType("NONERASMUS");
	    } else { // if(this.getNonExchange()) 
	    	this.setExchangeType("NONEXCHANGE");
	    }
	    
		return OUTCOME_OK;
	}
}