package com.webmethods.caf.caseworkernotes;

import java.util.ArrayList;
import java.util.Iterator;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "AllCaseNotes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AllCaseNotes extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	/**
	 * This list contains all the notes for a given student
	 */
	ArrayList<CaseNote> notes = new ArrayList<CaseNote>(); 		

	/**
	 * This method is used to clear the list of case notes held in memory
	 */	
    protected void release() {
		this.getNotes().clear();
	}

	/**
	 * Returns the list of notes currently against the student
	 * @returnArrayList<CaseNote>
	 */
	public ArrayList<CaseNote> getNotes() {
		return notes;
	}

    /**
     * This method is used to add a case note to the list held in memory
     * @param note
     */
    public void addNote(CaseNote note){
    	this.notes.add(note);
    }
    
    /**
     * This method is used for retrieving the appropriate case note entry for a given id 
     * @param noteId
     * @return CaseNote
     */
    public CaseNote getCaseNote(String noteId){
    	
    	CaseNote retNote = null;
    	Iterator<CaseNote> noteIt = notes.iterator();
    	while(noteIt.hasNext()){
    		CaseNote note = noteIt.next();
    		if (note.getId().equalsIgnoreCase(noteId)){
    			 retNote = note;
    			 break;
    		}
    	}
    	
    	return retNote;
    }
    
	/**
	 * This method is used
	 * @param notes
	 */
	public void setNotes(ArrayList<CaseNote> notes) {
		this.notes = notes;
	};	
	
	
}