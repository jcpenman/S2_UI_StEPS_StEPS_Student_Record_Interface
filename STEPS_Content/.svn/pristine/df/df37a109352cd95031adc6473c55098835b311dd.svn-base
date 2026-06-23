package com.webmethods.caf.edm;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang.builder.ToStringBuilder;

public class SelectedEDMImage extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String viewed_doc;
	private java.lang.String source_db;
	private java.lang.String annot;
	private java.lang.String attachment_type_code;
	private java.lang.String batch_id;
	private java.lang.String batch_type_code;
	private java.lang.String document_name;
	private java.lang.String document_type_code;
	private java.lang.String document_type_count;
	private java.lang.String envelope_id;
	private java.lang.String object_id;
	private java.lang.String raw_data_id;
	private java.lang.String req_original;
	private java.lang.String rescan;
	private java.lang.String rescan_req;
	private java.lang.String rescan_req_id;
	private java.lang.String scan_date;
	private java.lang.String session_code;
	private java.lang.String upload_date;
	private java.lang.String visitedRow;
	private java.lang.String unique_id;
	private java.lang.String css_style;
	private java.lang.String sortableScanDate; // added as part of fix for defect 85
	
	/*
	 * added as part of fix for defect 85
	 */
	private static final String ORIGINAL_UNSORTABLE_DATE_FORMAT = "dd/MM/yyyy"; // format that dates are returned to StEPS   
	private static final String UPDATED_SORTABLE_DATE_FORMAT = "yyyy/MM/dd"; // format to convert dates into which are sortable 

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setAnnot(null);
    	this.setAttachment_type_code(null);
    	this.setBatch_id(null);
    	this.setBatch_type_code(null);
    	this.setDocument_name(null);
    	this.setDocument_type_code(null);
    	this.setDocument_type_count(null);
    	this.setEnvelope_id(null);
    	this.setObject_id(null);
    	this.setRaw_data_id(null);
    	this.setReq_original(null);
    	this.setRescan(null);
    	this.setRescan_req(null);
    	this.setRescan_req_id(null);
    	this.setScan_date(null);
    	this.setSession_code(null);
    	this.setSource_db(null);
    	this.setUpload_date(null);
    	this.setViewed_doc(null);
    	this.setVisitedRow(null);
    	this.setUnique_id(null);
    	this.setCss_style(null);
    }

	public java.lang.String getViewed_doc()  {
		
		return viewed_doc;
	}

	public void setViewed_doc(java.lang.String viewed_doc)  {
		this.viewed_doc = viewed_doc;
	}

	public java.lang.String getSource_db()  {
		
		return source_db;
	}

	public void setSource_db(java.lang.String source_db)  {
		this.source_db = source_db;
	}

	public java.lang.String getAnnot()  {
		
		return annot;
	}

	public void setAnnot(java.lang.String annot)  {
		this.annot = annot;
	}

	public java.lang.String getAttachment_type_code()  {
		
		return attachment_type_code;
	}

	public void setAttachment_type_code(java.lang.String attachment_type_code)  {
		this.attachment_type_code = attachment_type_code;
	}

	public java.lang.String getBatch_id()  {
		
		return batch_id;
	}

	public void setBatch_id(java.lang.String batch_id)  {
		this.batch_id = batch_id;
	}

	public java.lang.String getBatch_type_code()  {
		
		return batch_type_code;
	}

	public void setBatch_type_code(java.lang.String batch_type_code)  {
		this.batch_type_code = batch_type_code;
	}

	public java.lang.String getDocument_name()  {
		
		return document_name;
	}

	public void setDocument_name(java.lang.String document_name)  {
		this.document_name = document_name;
	}

	public java.lang.String getDocument_type_code()  {
		
		return document_type_code;
	}

	public void setDocument_type_code(java.lang.String document_type_code)  {
		this.document_type_code = document_type_code;
	}

	public java.lang.String getDocument_type_count()  {
		
		return document_type_count;
	}

	public void setDocument_type_count(java.lang.String document_type_count)  {
		this.document_type_count = document_type_count;
	}

	public java.lang.String getEnvelope_id()  {
		
		return envelope_id;
	}

	public void setEnvelope_id(java.lang.String envelope_id)  {
		this.envelope_id = envelope_id;
	}

	public java.lang.String getObject_id()  {
		
		return object_id;
	}

	public void setObject_id(java.lang.String object_id)  {
		this.object_id = object_id;
	}

	public java.lang.String getRaw_data_id()  {
		
		return raw_data_id;
	}

	public void setRaw_data_id(java.lang.String raw_data_id)  {
		this.raw_data_id = raw_data_id;
	}

	public java.lang.String getReq_original()  {
		
		return req_original;
	}

	public void setReq_original(java.lang.String req_original)  {
		this.req_original = req_original;
	}

	public java.lang.String getRescan()  {
		
		return rescan;
	}

	public void setRescan(java.lang.String rescan)  {
		this.rescan = rescan;
	}

	public java.lang.String getRescan_req()  {
		
		return rescan_req;
	}

	public void setRescan_req(java.lang.String rescan_req)  {
		this.rescan_req = rescan_req;
	}

	public java.lang.String getRescan_req_id()  {
		
		return rescan_req_id;
	}

	public void setRescan_req_id(java.lang.String rescan_req_id)  {
		this.rescan_req_id = rescan_req_id;
	}

	public java.lang.String getScan_date()  {
		
		return scan_date;
	}

	public void setScan_date(java.lang.String scan_date)  {
		this.scan_date = scan_date;
	}

	public java.lang.String getSession_code()  {
		
		return session_code;
	}

	public void setSession_code(java.lang.String session_code)  {
		this.session_code = session_code;
	}

	public java.lang.String getUpload_date()  {
		
		return upload_date;
	}

	public void setUpload_date(java.lang.String upload_date)  {
		this.upload_date = upload_date;
	}

	public java.lang.String getVisitedRow() {
		return visitedRow;
	}

	public void setVisitedRow(java.lang.String visitedRow) {
		this.visitedRow = visitedRow;
	}

	public java.lang.String getUnique_id() {
		return unique_id;
	}

	public void setUnique_id(java.lang.String unique_id) {
		this.unique_id = unique_id;
	}

	public java.lang.String getCss_style() {
		return css_style;
	}

	public void setCss_style(java.lang.String css_style) {
		this.css_style = css_style;
	}
	
	@Override
	public String toString() {
		return new ToStringBuilder(this).
		append("viewed_doc", viewed_doc).
		append("source_db", source_db).
		append("annot", annot).
		append("attachment_type_code", attachment_type_code).
		append("batch_id", batch_id).
		append("batch_type_code", batch_type_code).
		append("document_name", document_name).
		append("document_type_code", document_type_code).
		append("document_type_count", document_type_count).
		append("envelope_id", envelope_id).
		append("object_id", object_id).
		append("raw_data_id", raw_data_id).
		append("req_original", req_original).
		append("rescan", rescan).
		append("rescan_req", rescan_req).
		append("rescan_req_id", rescan_req_id).
		append("scan_date", scan_date).
		append("session_code", session_code).
		append("upload_date", upload_date).
		append("visitedRow", visitedRow).toString();
	}
	
	/*
	 * This has been added as a fix for defect 85 of StEPSDefects project which raised the issue that users could not sort column headings in the EDM item table.
	 * 
	 * A sortable column link has been added to the specified column headers.
	 * This is fine for all columns except 'Scan Date' which is NOT sorted in the expected way.  
	 * This is because it sorts on the string representation of the datlne (format of dd/MM/yyyy).
	 * So if sorting in ascending order for example, it would incorrectly place a date of 11/06/2010 before 27/02/2001 because it would compare the date portion of the date first (11 vs 27).
	 * 
	 * To resolve this I am binding the sort of the Scan Date column on a formatted representation of the scan_date field which will be sortable (sortableScanDate).
	 * It will be sortable because the date format will be changed from dd/MM/yyyy to yyyy/MM/dd.  
	 */
	public java.lang.String getSortableScanDate()  {
		try {
			SimpleDateFormat originalUnsortableSimpleDateFormat = new SimpleDateFormat(ORIGINAL_UNSORTABLE_DATE_FORMAT); 
			SimpleDateFormat updatedSortableSimpleDateFormat = new SimpleDateFormat(UPDATED_SORTABLE_DATE_FORMAT); 
			
			Date originalUnsortableDate = originalUnsortableSimpleDateFormat.parse(getScan_date()); // Create a Date object from the string representation read in.
			sortableScanDate = updatedSortableSimpleDateFormat.format(originalUnsortableDate); // Convert Date into suitable sortable format.
			
		} catch (Exception getSortableScanDateException) {
			log("ERROR thrown in class /STEPS_UI_EDM/src/com/webmethods/caf/edm/SelectedEDMImage.java method getSortableScanDate(): " + getSortableScanDateException.getMessage());
			sortableScanDate = getScan_date(); // If there was an error converting date for any reason then return the unformatted (original) scan date value.
		}
		
		return sortableScanDate;
	}
	
}