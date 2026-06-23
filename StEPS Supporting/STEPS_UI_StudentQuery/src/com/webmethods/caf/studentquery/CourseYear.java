package com.webmethods.caf.studentquery;

public class CourseYear extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String studCrseYear;
	private com.webmethods.caf.studentquery.Course course = null;
	private static final String[][] COURSE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.DisabledStudentsAllowance disabledStudentsAllowance = null;
	private static final String[][] DISABLEDSTUDENTSALLOWANCE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.Contribution contribution = null;
	private static final String[][] CONTRIBUTION_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.StudyAbroad studyAbroad = null;
	private static final String[][] STUDYABROAD_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.Loan loan = null;
	private static final String[][] LOAN_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<com.webmethods.caf.studentquery.Instalment> instalments = null;
	private static final String[][] INSTALMENTS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.Attendance attendance = null;
	private static final String[][] ATTENDANCE_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.studCrseYear = null;
    	this.getCourse().release();
    	this.getDisabledStudentsAllowance().release();
    	this.getContribution().release();
    	this.getStudyAbroad().release();
    	this.getLoan().release();
    	this.getInstalments().clear();
    	this.getAttendance().release();
    }

	public java.lang.String getStudCrseYear()  {
		
		return studCrseYear;
	}

	public void setStudCrseYear(java.lang.String studCrseYear) {
		this.studCrseYear = studCrseYear;
	}

	public com.webmethods.caf.studentquery.Course getCourse()  {
		if (course == null) {
		    course = (com.webmethods.caf.studentquery.Course)resolveExpression("#{Course}");
		}
	
	    resolveDataBinding(COURSE_PROPERTY_BINDINGS, course, "course", false, false);
		return course;
	}

	public com.webmethods.caf.studentquery.DisabledStudentsAllowance getDisabledStudentsAllowance()  {
		if (disabledStudentsAllowance == null) {
		    disabledStudentsAllowance = (com.webmethods.caf.studentquery.DisabledStudentsAllowance)resolveExpression("#{DisabledStudentsAllowance}");
		}
	
	    resolveDataBinding(DISABLEDSTUDENTSALLOWANCE_PROPERTY_BINDINGS, disabledStudentsAllowance, "disabledStudentsAllowance", false, false);
		return disabledStudentsAllowance;
	}

	public com.webmethods.caf.studentquery.Contribution getContribution()  {
		if (contribution == null) {
		    contribution = (com.webmethods.caf.studentquery.Contribution)resolveExpression("#{Contribution}");
		}
	
	    resolveDataBinding(CONTRIBUTION_PROPERTY_BINDINGS, contribution, "contribution", false, false);
		return contribution;
	}

	public com.webmethods.caf.studentquery.StudyAbroad getStudyAbroad()  {
		if (studyAbroad == null) {
		    studyAbroad = (com.webmethods.caf.studentquery.StudyAbroad)resolveExpression("#{StudyAbroad}");
		}
	
	    resolveDataBinding(STUDYABROAD_PROPERTY_BINDINGS, studyAbroad, "studyAbroad", false, false);
		return studyAbroad;
	}

	public com.webmethods.caf.studentquery.Loan getLoan()  {
		if (loan == null) {
		    loan = (com.webmethods.caf.studentquery.Loan)resolveExpression("#{Loan}");
		}
	
	    resolveDataBinding(LOAN_PROPERTY_BINDINGS, loan, "loan", false, false);
		return loan;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.Instalment> getInstalments()  {
		if (instalments == null) {
			instalments = new java.util.ArrayList<com.webmethods.caf.studentquery.Instalment>();
		}
	
	    resolveDataBinding(INSTALMENTS_PROPERTY_BINDINGS, instalments, "instalments", false, false);
		return instalments;
	}

	public com.webmethods.caf.studentquery.Attendance getAttendance()  {
		if (attendance == null) {
		    attendance = (com.webmethods.caf.studentquery.Attendance)resolveExpression("#{Attendance}");
		}
	
	    resolveDataBinding(ATTENDANCE_PROPERTY_BINDINGS, attendance, "attendance", false, false);
		return attendance;
	};
}