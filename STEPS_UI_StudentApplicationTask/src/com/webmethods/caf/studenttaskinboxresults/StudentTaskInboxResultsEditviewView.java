/**
 * 
 */
package com.webmethods.caf.studenttaskinboxresults;

/**
 * @author Neil
 *
 */
public class StudentTaskInboxResultsEditviewView extends com.webmethods.caf.faces.bean.search.BaseSearchResultOptionsPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studenttaskinboxresults.StudentTaskInboxResults studentTaskInboxResults = null;

	/**
	 * @return
	 */
	protected String getSearchResultControlId() {
		return "searchResultsTableControl";
	}

	public com.webmethods.caf.studenttaskinboxresults.StudentTaskInboxResults getStudentTaskInboxResults()  {
		if (studentTaskInboxResults == null) {
		    studentTaskInboxResults = (com.webmethods.caf.studenttaskinboxresults.StudentTaskInboxResults)resolveExpression("#{StudentTaskInboxResults}");
		} 
		return studentTaskInboxResults;
	}
}