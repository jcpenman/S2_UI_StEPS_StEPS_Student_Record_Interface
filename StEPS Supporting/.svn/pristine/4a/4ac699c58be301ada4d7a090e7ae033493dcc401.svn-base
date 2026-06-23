package com.webmethods.caf.studentquery;

public class Session extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String studSessionId;
	private java.lang.String sessionCode;
	private java.lang.Boolean euFlag;
	private com.webmethods.caf.studentquery.Income income = null;
	private static final String[][] INCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.JointApplication jointApplication = null;
	private static final String[][] JOINTAPPLICATION_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.CourseYear courseYear = null;
	private static final String[][] COURSEYEAR_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.FamilyStudents familyStudents = null;
	private static final String[][] FAMILYSTUDENTS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.ComplexStudentIncome studentIncome = null;
	private static final String[][] STUDENTINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.BenefactorIncomes benefactorIncomes = null;
	private static final String[][] BENEFACTORINCOMES_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.studSessionId = null;
    	this.setSessionCode("");
    	this.setEuFlag(false);
    	this.getIncome().release();
    	this.getJointApplication().release();
    	this.getFamilyStudents().release();
    	this.getStudentIncome().release();
    	this.getBenefactorIncomes().release();
    	this.getCourseYear().release();
    }

	public java.lang.String getStudSessionId()  {
		
		return studSessionId;
	}

	public void setStudSessionId(java.lang.String studSessionId) {
		this.studSessionId = studSessionId;
	}

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode) {
		this.sessionCode = sessionCode;
	}

	public java.lang.Boolean getEuFlag()  {
		
		return euFlag;
	}

	/**
	 * @param euFlag the euFlag to set
	 */
	public void setEuFlag(java.lang.Boolean euFlag) {
		this.euFlag = euFlag;
	}

	public com.webmethods.caf.studentquery.Income getIncome()  {
		if (income == null) {
		    income = (com.webmethods.caf.studentquery.Income)resolveExpression("#{Income}");
		}
	
	    resolveDataBinding(INCOME_PROPERTY_BINDINGS, income, "income", false, false);
		return income;
	}

	public com.webmethods.caf.studentquery.JointApplication getJointApplication()  {
		if (jointApplication == null) {
		    jointApplication = (com.webmethods.caf.studentquery.JointApplication)resolveExpression("#{JointApplication}");
		}
	
	    resolveDataBinding(JOINTAPPLICATION_PROPERTY_BINDINGS, jointApplication, "jointApplication", false, false);
		return jointApplication;
	}

	public com.webmethods.caf.studentquery.CourseYear getCourseYear()  {
		if (courseYear == null) {
		    courseYear = (com.webmethods.caf.studentquery.CourseYear)resolveExpression("#{CourseYear}");
		}
	
	    resolveDataBinding(COURSEYEAR_PROPERTY_BINDINGS, courseYear, "courseYear", false, false);
		return courseYear;
	}

	public com.webmethods.caf.studentquery.FamilyStudents getFamilyStudents()  {
		if (familyStudents == null) {
			familyStudents = new com.webmethods.caf.studentquery.FamilyStudents();
		}
	
	    resolveDataBinding(FAMILYSTUDENTS_PROPERTY_BINDINGS, familyStudents, "familyStudents", false, false);
		return familyStudents;
	}

	public com.webmethods.caf.studentquery.ComplexStudentIncome getStudentIncome()  {
		if (studentIncome == null) {
			studentIncome = new com.webmethods.caf.studentquery.ComplexStudentIncome();
		}
	
	    resolveDataBinding(STUDENTINCOME_PROPERTY_BINDINGS, studentIncome, "studentIncome", false, false);
		return studentIncome;
	}

	public com.webmethods.caf.studentquery.BenefactorIncomes getBenefactorIncomes()  {
		if (benefactorIncomes == null) {
		    benefactorIncomes = (com.webmethods.caf.studentquery.BenefactorIncomes)resolveExpression("#{BenefactorIncomes}");
		}
	
	    resolveDataBinding(BENEFACTORINCOMES_PROPERTY_BINDINGS, benefactorIncomes, "benefactorIncomes", false, false);
		return benefactorIncomes;
	};
}