package com.webmethods.caf.studentmanualregistration;

public class Student extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String debt_only;
	private java.lang.String nino;
	private java.lang.String title;
	private java.lang.String forenames;
	private java.lang.String surname;
	private java.lang.String dateOfBirth;
	private java.lang.String sex;
	private java.lang.String maritalStatus;
	private java.lang.String birthDistrict;
	private java.lang.String birthCountry;
	private java.lang.String nationality;
	private java.lang.String residenceCountry;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }
    
    public java.lang.String getDebt_only() {
		return debt_only;
	}

	public void setDebt_only(java.lang.String debt_only) {
		this.debt_only = debt_only;
	}

	public java.lang.String getNino()  {
		
		return nino;
	}

	public void setNino(java.lang.String nino)  {
		this.nino = nino;
	}

	public java.lang.String getTitle()  {
		
		return title;
	}

	public void setTitle(java.lang.String title)  {
		this.title = title;
	}

	public java.lang.String getForenames()  {
		
		return forenames;
	}

	public void setForenames(java.lang.String forenames)  {
		this.forenames = forenames;
	}

	public java.lang.String getSurname()  {
		
		return surname;
	}

	public void setSurname(java.lang.String surname)  {
		this.surname = surname;
	}

	public java.lang.String getDateOfBirth()  {
		
		return dateOfBirth;
	}

	public void setDateOfBirth(java.lang.String dateOfBirth)  {
		this.dateOfBirth = dateOfBirth;
	}

	public java.lang.String getSex()  {
		
		return sex;
	}

	public void setSex(java.lang.String sex)  {
		this.sex = sex;
	}

	public java.lang.String getMaritalStatus()  {
		
		return maritalStatus;
	}

	public void setMaritalStatus(java.lang.String maritalStatus)  {
		this.maritalStatus = maritalStatus;
	}

	public java.lang.String getBirthDistrict()  {
		
		return birthDistrict;
	}

	public void setBirthDistrict(java.lang.String birthDistrict)  {
		this.birthDistrict = birthDistrict;
	}

	public java.lang.String getBirthCountry()  {
		
		return birthCountry;
	}

	public void setBirthCountry(java.lang.String birthCountry)  {
		this.birthCountry = birthCountry;
	}

	public java.lang.String getNationality()  {
		
		return nationality;
	}

	public void setNationality(java.lang.String nationality)  {
		this.nationality = nationality;
	}

	public java.lang.String getResidenceCountry()  {
		
		return residenceCountry;
	}

	public void setResidenceCountry(java.lang.String residenceCountry)  {
		this.residenceCountry = residenceCountry;
	};
}