package com.webmethods.caf.studentquery;

public class Attendance extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String enrolReceivedDate;
	private String enrolAppliedDate;
	private String attendReceivedDate;
	private String attendAppliedDate;
	private String restrictPaymentsEnrol;
	private String releasePaymentsEnrol;
	private String restrictPaymentsAttend;
	private String releasePaymentsAttend;
	private String restrictFeeAttend;
	private String releaseFeeAttend;
	private Boolean isEnrolConfirmed;
	private Boolean isEnrolRequired;
	private Boolean isOngoingAttendanceConfirmed;
	private Boolean isOngoingRequired;
	private Boolean isRestrictSupportEnrol;
	private Boolean isRestrictSupportAttend;
	private Boolean isRestrictFeeSupportAttend;
	private java.util.ArrayList<com.webmethods.caf.studentquery.Received> received = null;
	private static final String[][] RECEIVED_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<com.webmethods.caf.studentquery.Message> message = null;
	private static final String[][] MESSAGE_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.enrolReceivedDate = "";
    	this.enrolAppliedDate = "";
    	this.attendReceivedDate = "";
    	this.attendAppliedDate = "";
    	this.restrictPaymentsEnrol = "";
    	this.releasePaymentsEnrol = "";
    	this.restrictPaymentsAttend = "";
    	this.releasePaymentsAttend = "";
    	this.restrictFeeAttend = "";
    	this.releaseFeeAttend = "";
    	this.isEnrolConfirmed = false;
    	this.isEnrolRequired = false;
    	this.isOngoingAttendanceConfirmed = false;
    	this.isOngoingRequired = false;
    	this.isRestrictSupportEnrol = false;
    	this.isRestrictSupportAttend = false;
    	this.isRestrictFeeSupportAttend = false;
    	this.getReceived().clear();
    	this.getMessage().clear();
    }

	public String getEnrolReceivedDate() {
		return enrolReceivedDate;
	}

	public void setEnrolReceivedDate(String enrolReceivedDate) {
		this.enrolReceivedDate = enrolReceivedDate;
	}

	public String getEnrolAppliedDate() {
		return enrolAppliedDate;
	}

	public void setEnrolAppliedDate(String enrolAppliedDate) {
		this.enrolAppliedDate = enrolAppliedDate;
	}

	public String getAttendReceivedDate() {
		return attendReceivedDate;
	}

	public void setAttendReceivedDate(String attendReceivedDate) {
		this.attendReceivedDate = attendReceivedDate;
	}

	public String getAttendAppliedDate() {
		return attendAppliedDate;
	}

	public void setAttendAppliedDate(String attendAppliedDate) {
		this.attendAppliedDate = attendAppliedDate;
	}

	public String getRestrictPaymentsEnrol() {
		return restrictPaymentsEnrol;
	}

	public void setRestrictPaymentsEnrol(String restrictPaymentsEnrol) {
		this.restrictPaymentsEnrol = restrictPaymentsEnrol;
	}

	public String getReleasePaymentsEnrol() {
		return releasePaymentsEnrol;
	}

	public void setReleasePaymentsEnrol(String releasePaymentsEnrol) {
		this.releasePaymentsEnrol = releasePaymentsEnrol;
	}

	public String getRestrictPaymentsAttend() {
		return restrictPaymentsAttend;
	}

	public void setRestrictPaymentsAttend(String restrictPaymentsAttend) {
		this.restrictPaymentsAttend = restrictPaymentsAttend;
	}

	public String getReleasePaymentsAttend() {
		return releasePaymentsAttend;
	}

	public void setReleasePaymentsAttend(String releasePaymentsAttend) {
		this.releasePaymentsAttend = releasePaymentsAttend;
	}

	public String getRestrictFeeAttend() {
		return restrictFeeAttend;
	}

	public void setRestrictFeeAttend(String restrictFeeAttend) {
		this.restrictFeeAttend = restrictFeeAttend;
	}

	public String getReleaseFeeAttend() {
		return releaseFeeAttend;
	}

	public void setReleaseFeeAttend(String releaseFeeAttend) {
		this.releaseFeeAttend = releaseFeeAttend;
	}

	public Boolean getIsEnrolConfirmed() {
		return isEnrolConfirmed;
	}

	public void setIsEnrolConfirmed(Boolean isEnrolConfirmed) {
		this.isEnrolConfirmed = isEnrolConfirmed;
	}

	public Boolean getIsEnrolRequired() {
		return isEnrolRequired;
	}

	public void setIsEnrolRequired(Boolean isEnrolRequired) {
		this.isEnrolRequired = isEnrolRequired;
	}

	public Boolean getIsOngoingAttendanceConfirmed() {
		return isOngoingAttendanceConfirmed;
	}

	public void setIsOngoingAttendanceConfirmed(Boolean isOngoingAttendanceConfirmed) {
		this.isOngoingAttendanceConfirmed = isOngoingAttendanceConfirmed;
	}

	public Boolean getIsOngoingRequired() {
		return isOngoingRequired;
	}

	public void setIsOngoingRequired(Boolean isOngoingRequired) {
		this.isOngoingRequired = isOngoingRequired;
	}

	public Boolean getIsRestrictSupportEnrol() {
		return isRestrictSupportEnrol;
	}

	public void setIsRestrictSupportEnrol(Boolean isRestrictSupportEnrol) {
		this.isRestrictSupportEnrol = isRestrictSupportEnrol;
	}

	public Boolean getIsRestrictSupportAttend() {
		return isRestrictSupportAttend;
	}

	public void setIsRestrictSupportAttend(Boolean isRestrictSupportAttend) {
		this.isRestrictSupportAttend = isRestrictSupportAttend;
	}

	public Boolean getIsRestrictFeeSupportAttend() {
		return isRestrictFeeSupportAttend;
	}

	public void setIsRestrictFeeSupportAttend(Boolean isRestrictFeeSupportAttend) {
		this.isRestrictFeeSupportAttend = isRestrictFeeSupportAttend;
	}

	public static String[][] getRECEIVED_PROPERTY_BINDINGS() {
		return RECEIVED_PROPERTY_BINDINGS;
	}

	public static String[][] getMESSAGE_PROPERTY_BINDINGS() {
		return MESSAGE_PROPERTY_BINDINGS;
	}

	public void setReceived(
			java.util.ArrayList<com.webmethods.caf.studentquery.Received> received) {
		this.received = received;
	}

	public void setMessage(
			java.util.ArrayList<com.webmethods.caf.studentquery.Message> message) {
		this.message = message;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.Received> getReceived()  {
		if (received == null) {
			received = new java.util.ArrayList<com.webmethods.caf.studentquery.Received>();
		}
	
	    resolveDataBinding(RECEIVED_PROPERTY_BINDINGS, received, "received", false, false);
		return received;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.Message> getMessage()  {
		if (message == null) {
			message = new java.util.ArrayList<com.webmethods.caf.studentquery.Message>();
		}
	
	    resolveDataBinding(MESSAGE_PROPERTY_BINDINGS, message, "message", false, false);
		return message;
	};
}