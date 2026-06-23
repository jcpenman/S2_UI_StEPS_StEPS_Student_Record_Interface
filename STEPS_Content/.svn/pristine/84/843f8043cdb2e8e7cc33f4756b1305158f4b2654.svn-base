package com.webmethods.caf.caseworkernotes;

import java.text.SimpleDateFormat;
import java.util.Date;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "SelectedNote")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CaseNote extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	 /**
	 * This field is used to hold the notes Id from the database
	 */
	private java.lang.String id;
    /**
	 * This field contains the notes date from the database. This represents the date that the note was created.
	 */
	private java.lang.String notes_date;
    /**
	 * This field contains the session ccde that the note is relevant to.
	 */
	private java.lang.String session_code;
    /**
	 * This field hold the user id of the caseworker that created the note initially. It is not updatable subsequently.
	 */
	private java.lang.String created_by;
	/**
	 * This field holds the user id of the last caseworker to update the case note.
	 */
	private java.lang.String last_updated_by;
	/**
	 * This field holds the date of the last update to the note.
	 */
	private java.lang.String last_updated_on;
    /**
	 * This notes type field contains a short describtion of the type of note. It is populated from a pre-determined list of possible entries.
	 */
	private java.lang.String notes_type;
    /**
	 * The type text field holds the label description of the notes_type field. It is used in the table for presentation purposes. it is not persisted in the database.
	 */
	private java.lang.String type_text;
    /**
	 * The tooltip text contains descriptive text derived from the notes type. it is displayed as a tooltip when the user hovers over the edit or delete button.
	 */
	private java.lang.String tooltipText;
    /**
	 * This field contains the actual note that the user added regarding the student.
	 */
	private java.lang.String notes_text;
	
	private java.lang.String sortableNotesDate; // added as part of fix for defect 178
	private static final String ORIGINAL_UNSORTABLE_DATE_FORMAT = "dd/MM/yyyy"; // format that dates are returned to StEPS   
	private static final String UPDATED_SORTABLE_DATE_FORMAT = "yyyy/MM/dd"; // format to convert dates into which are sortable 

	/**
	 * This method is used for setting the attributes of a CaseNote object to default values.
	 */
	@Override
	protected void release() {
		this.setId("");
		this.setNotes_date("");
		this.setSession_code("");
		this.setCreated_by("");
		this.setLast_updated_by("");
		this.setLast_updated_on("");
		this.setNotes_type("");
		this.setType_text("");
		this.setTooltipText("");
		this.setNotes_text("");
	}

	public java.lang.String getId() {
		return id;
	}
	
	public void setId(java.lang.String id) {
		this.id = id;
	}
	
	public java.lang.String getNotes_date() {
		return notes_date;
	}
	
	public void setNotes_date(java.lang.String notes_date) {
		this.notes_date = notes_date;
	}
	
	public java.lang.String getSession_code() {
		return session_code;
	}
	
	public void setSession_code(java.lang.String session_code) {
		this.session_code = session_code;
	}
	
	public java.lang.String getCreated_by() {
		return created_by;
	}
	
	public void setCreated_by(java.lang.String created_by) {
		this.created_by = created_by;
	}
	
	public java.lang.String getNotes_type() {
		return notes_type;
	}
	
	public void setNotes_type(java.lang.String notes_type) {
		this.notes_type = notes_type;
	}
	
	public java.lang.String getType_text() {
		return type_text;
	}

	public void setType_text(java.lang.String type_text) {
		this.type_text = type_text;
	}

	public java.lang.String getTooltipText() {
		return tooltipText;
	}

	public void setTooltipText(java.lang.String tooltipText) {
		this.tooltipText = tooltipText;
	}

	public java.lang.String getNotes_text() {
		return notes_text;
	}
	
	public void setNotes_text(java.lang.String notes_text) {
		this.notes_text = notes_text;
	}

	public java.lang.String getLast_updated_by() {
		return last_updated_by;
	}

	public void setLast_updated_by(java.lang.String last_updated_by) {
		this.last_updated_by = last_updated_by;
	}

	public java.lang.String getLast_updated_on() {
		return last_updated_on;
	}

	public void setLast_updated_on(java.lang.String last_updated_on) {
		this.last_updated_on = last_updated_on;
	}

	/*
	 * This has been added as a fix for defect 178 so that table can be sorted using notes date
	 */
	public java.lang.String getSortableNotesDate()  {
		try {
			SimpleDateFormat originalUnsortableSimpleDateFormat = new SimpleDateFormat(ORIGINAL_UNSORTABLE_DATE_FORMAT); 
			SimpleDateFormat updatedSortableSimpleDateFormat = new SimpleDateFormat(UPDATED_SORTABLE_DATE_FORMAT); 
			
			Date originalUnsortableDate = originalUnsortableSimpleDateFormat.parse(getNotes_date()); // Create a Date object from the string representation read in.
			sortableNotesDate = updatedSortableSimpleDateFormat.format(originalUnsortableDate); // Convert Date into suitable sortable format.
			
		} catch (Exception getSortableNotesDateException) {
			log("ERROR thrown in class /STEPS_UI_CaseWorkerNotes/src/com/webmethods/caf/caseworkernotes/CaseNote.java method getSortableNotesDate(): " + getSortableNotesDateException.getMessage());
			sortableNotesDate = getNotes_date(); // If there was an error converting date for any reason then return the unformatted (original) date value.
		}		
		return sortableNotesDate;
	}	
	
}