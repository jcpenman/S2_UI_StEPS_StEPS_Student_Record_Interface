package com.webmethods.caf.studentquery;

public class Student extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String studRefNo;
	private java.lang.String NINO;
	private java.lang.String Name;
	private java.lang.String DateOfBirth;
	private java.lang.String Sex;
	private java.lang.String MaritalStatus;
	private java.lang.String ResidenceStatus;
	private java.lang.String CountryOfBirth;
	private java.lang.String CountryOfResidence;
	private java.lang.String Nationality;
	private java.lang.String BirthDistrict;
	private java.util.ArrayList<com.webmethods.caf.studentquery.EdmImages> edmImages = null;
	private java.util.ArrayList<com.webmethods.caf.studentquery.CaseNotes> caseNotes = null;
	private java.util.ArrayList<com.webmethods.caf.studentquery.DocumentRegister> documentRegister = null;
	private java.util.ArrayList<com.webmethods.caf.studentquery.StudentPayments> studentPayments = null;
	private com.webmethods.caf.studentquery.StudentAddresses studentAddresses = null;
	private com.webmethods.caf.studentquery.Session session = null;
	private static final String[][] SESSION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] EDMIMAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CASENOTES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] STUDENTPAYMENTS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] STUDENTADDRESSES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Override this method to release any resources associated with this
	 * session. Please note, the FacesContext is not valid for this function
	 */
	protected void release() {
		this.studRefNo = null;
		this.NINO = null;
		this.Name = null;
		this.DateOfBirth = null;
		this.Sex = null;
		this.MaritalStatus = null;
		this.ResidenceStatus = null;
		this.CountryOfBirth = null;
		this.CountryOfResidence = null;
		this.Nationality = null;
		this.BirthDistrict = null;
		this.getEdmImages().clear();
		this.getCaseNotes().clear();
		this.getDocumentRegister().clear();
		this.getStudentPayments().clear();
		this.getStudentAddresses().release();
		this.getSession().release();
	}

	public java.lang.String getStudRefNo() {

		return studRefNo;
	}

	public void setStudRefNo(java.lang.String studRefNo) {
		this.studRefNo = studRefNo;
	}

	public java.lang.String getNINO() {
		return NINO;
	}

	public void setNINO(java.lang.String nino) {
		NINO = nino;
	}

	public java.lang.String getName() {
		return Name;
	}

	public void setName(java.lang.String name) {
		Name = name;
	}

	public java.lang.String getDateOfBirth() {
		return DateOfBirth;
	}

	public void setDateOfBirth(java.lang.String dateOfBirth) {
		DateOfBirth = dateOfBirth;
	}

	public java.lang.String getSex() {
		return Sex;
	}

	public void setSex(java.lang.String sex) {
		Sex = sex;
	}

	public java.lang.String getMaritalStatus() {
		return MaritalStatus;
	}

	public void setMaritalStatus(java.lang.String maritalStatus) {
		MaritalStatus = maritalStatus;
	}

	public java.lang.String getResidenceStatus() {
		return ResidenceStatus;
	}

	public void setResidenceStatus(java.lang.String residenceStatus) {
		ResidenceStatus = residenceStatus;
	}

	public java.lang.String getCountryOfBirth() {
		return CountryOfBirth;
	}

	public void setCountryOfBirth(java.lang.String countryOfBirth) {
		CountryOfBirth = countryOfBirth;
	}

	public java.lang.String getCountryOfResidence() {
		return CountryOfResidence;
	}

	public void setCountryOfResidence(java.lang.String countryOfResidence) {
		CountryOfResidence = countryOfResidence;
	}

	public java.lang.String getNationality() {
		return Nationality;
	}

	public void setNationality(java.lang.String nationality) {
		Nationality = nationality;
	}

	public java.lang.String getBirthDistrict() {
		return BirthDistrict;
	}

	public void setBirthDistrict(java.lang.String birthDistrict) {
		BirthDistrict = birthDistrict;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.EdmImages> getEdmImages()  {
		if (edmImages == null) {
			edmImages = new java.util.ArrayList<com.webmethods.caf.studentquery.EdmImages>();
		}
	
	    resolveDataBinding(EDMIMAGES_PROPERTY_BINDINGS, edmImages, "edmImages", false, false);
		return edmImages;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.CaseNotes> getCaseNotes()  {
		if (caseNotes == null) {
			caseNotes = new java.util.ArrayList<com.webmethods.caf.studentquery.CaseNotes>();
		}
	
	    resolveDataBinding(CASENOTES_PROPERTY_BINDINGS, caseNotes, "caseNotes", false, false);
		return caseNotes;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.DocumentRegister> getDocumentRegister()  {
		if (documentRegister == null) {
			documentRegister = new java.util.ArrayList<com.webmethods.caf.studentquery.DocumentRegister>();
		}
	
	    resolveDataBinding(DOCUMENTREGISTER_PROPERTY_BINDINGS, documentRegister, "documentRegister", false, false);
		return documentRegister;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.StudentPayments> getStudentPayments()  {
		if (studentPayments == null) {
			studentPayments = new java.util.ArrayList<com.webmethods.caf.studentquery.StudentPayments>();
		}
	
	    resolveDataBinding(STUDENTPAYMENTS_PROPERTY_BINDINGS, studentPayments, "studentPayments", false, false);
		return studentPayments;
	}

	public com.webmethods.caf.studentquery.StudentAddresses getStudentAddresses()  {
		if (studentAddresses == null) {
		    studentAddresses = (com.webmethods.caf.studentquery.StudentAddresses)resolveExpression("#{StudentAddresses}");
		}
	
	    resolveDataBinding(STUDENTADDRESSES_PROPERTY_BINDINGS, studentAddresses, "studentAddresses", false, false);
		return studentAddresses;
	}

	public com.webmethods.caf.studentquery.Session getSession() {
		if (session == null) {
			session = (com.webmethods.caf.studentquery.Session) resolveExpression("#{Session}");
		}

		resolveDataBinding(SESSION_PROPERTY_BINDINGS, session, "session", false, false);
		return session;
	}

}