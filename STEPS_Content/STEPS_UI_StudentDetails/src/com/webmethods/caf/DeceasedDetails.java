package com.webmethods.caf;

public class DeceasedDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String sourceofnoti;
	private String dateofdeath;
	private boolean deceasedFlag;
	private String stud_crse_year_id;
	private boolean noTermDates;
	private boolean deceasedSaved;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public String getSourceofnoti()  {
		
		return sourceofnoti;
	}

	public void setSourceofnoti(String sourceofnoti)  {
		this.sourceofnoti = sourceofnoti;
	}

	public String getDateofdeath()  {
		
		return dateofdeath;
	}

	public void setDateofdeath(String dateofdeath)  {
		this.dateofdeath = dateofdeath;
	}

	public boolean getDeceasedFlag()  {
		
		return deceasedFlag;
	}

	public void setDeceasedFlag(boolean deceasedFlag)  {
		this.deceasedFlag = deceasedFlag;
	}

	public String getStud_crse_year_id()  {
		
		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(String stud_crse_year_id)  {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public boolean getNoTermDates()  {
		
		return noTermDates;
	}

	public void setNoTermDates(boolean noTermDates)  {
		this.noTermDates = noTermDates;
	}

	public boolean getDeceasedSaved()  {
		
		return deceasedSaved;
	}

	public void setDeceasedSaved(boolean deceasedSaved)  {
		this.deceasedSaved = deceasedSaved;
	};
}