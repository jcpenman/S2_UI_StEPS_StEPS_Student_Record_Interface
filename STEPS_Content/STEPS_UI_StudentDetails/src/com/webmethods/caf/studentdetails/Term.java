package com.webmethods.caf.studentdetails;

public class Term extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String temNo;
	private String startDate;
	private String endDate;
	private String days;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public String getTemNo()  {
		
		return temNo;
	}

	public void setTemNo(String temNo)  {
		this.temNo = temNo;
	}

	public String getStartDate()  {
		
		return startDate;
	}

	public void setStartDate(String startDate)  {
		this.startDate = startDate;
	}

	public String getEndDate()  {
		
		return endDate;
	}

	public void setEndDate(String endDate)  {
		this.endDate = endDate;
	}

	public String getDays()  {
		
		return days;
	}

	public void setDays(String days)  {
		this.days = days;
	};
}