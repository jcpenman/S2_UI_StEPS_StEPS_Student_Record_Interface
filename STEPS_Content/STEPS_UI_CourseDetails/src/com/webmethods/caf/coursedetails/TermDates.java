/**
 * 
 */
package com.webmethods.caf.coursedetails;

import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is used to contain data relating to a Courses overall term dates.
 * @author Paddy
 *
 */
@ManagedBean(name = "TermDates")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class TermDates extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean defaultTerms;
	//private java.util.ArrayList<com.webmethods.caf.coursedetails.Term> terms = null;
	private java.util.ArrayList<com.webmethods.caf.coursedetails.Term> terms = new ArrayList<com.webmethods.caf.coursedetails.Term>();
	private static final String[][] TERMS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String totalDays;

	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setDefaultTerms(false);
    	this.getTerms().clear();
    	this.setTotalDays("");
    }

	public java.lang.Boolean getDefaultTerms()  {
		
		return defaultTerms;
	}

	public void setDefaultTerms(java.lang.Boolean defaultTerms)  {
		this.defaultTerms = defaultTerms;
	}

	public java.util.ArrayList<com.webmethods.caf.coursedetails.Term> getTerms()  {
		if (terms == null) {
			terms = new java.util.ArrayList<com.webmethods.caf.coursedetails.Term>();
		}
	
	    resolveDataBinding(TERMS_PROPERTY_BINDINGS, terms, "terms", false, false);
		return terms;
	}

	public void setTerms(java.util.ArrayList<com.webmethods.caf.coursedetails.Term> terms)  {
		this.terms = terms;
	}

	public java.lang.String getTotalDays()  {
		
		return totalDays;
	}

	public void setTotalDays(java.lang.String totalDays)  {
		this.totalDays = totalDays;
	};
}