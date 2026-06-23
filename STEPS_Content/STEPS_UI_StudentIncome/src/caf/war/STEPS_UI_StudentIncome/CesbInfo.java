package caf.war.STEPS_UI_StudentIncome;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "CesbInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CesbInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean foster_care;
	private java.lang.Boolean res_care;
	private java.lang.Boolean kinship_care_la;
	private java.lang.Boolean kinship_care_no_la;
	private java.lang.Boolean home_care;
	private java.lang.Boolean other_care;
	private java.lang.Boolean evid_received_care;
	private java.lang.String other_details;
	private java.lang.String care_start_age;
	private java.lang.String care_end_age;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.Boolean getFoster_care()  {
		
		return foster_care;
	}

	public void setFoster_care(java.lang.Boolean foster_care)  {
		this.foster_care = foster_care;
	}

	public java.lang.Boolean getRes_care()  {
		
		return res_care;
	}

	public void setRes_care(java.lang.Boolean res_care)  {
		this.res_care = res_care;
	}

	public java.lang.Boolean getKinship_care_la()  {
		
		return kinship_care_la;
	}

	public void setKinship_care_la(java.lang.Boolean kinship_care_la)  {
		this.kinship_care_la = kinship_care_la;
	}

	public java.lang.Boolean getKinship_care_no_la()  {
		
		return kinship_care_no_la;
	}

	public void setKinship_care_no_la(java.lang.Boolean kinship_care_no_la)  {
		this.kinship_care_no_la = kinship_care_no_la;
	}

	public java.lang.Boolean getHome_care()  {
		
		return home_care;
	}

	public void setHome_care(java.lang.Boolean home_care)  {
		this.home_care = home_care;
	}

	public java.lang.Boolean getOther_care()  {
		
		return other_care;
	}

	public void setOther_care(java.lang.Boolean other_care)  {
		this.other_care = other_care;
	}

	public java.lang.Boolean getEvid_received_care()  {
		
		return evid_received_care;
	}

	public void setEvid_received_care(java.lang.Boolean evid_received_care)  {
		this.evid_received_care = evid_received_care;
	}

	public java.lang.String getOther_details()  {
		
		return other_details;
	}

	public void setOther_details(java.lang.String other_details)  {
		this.other_details = other_details;
	}

	public java.lang.String getCare_start_age()  {
		
		return care_start_age;
	}

	public void setCare_start_age(java.lang.String care_start_age)  {
		this.care_start_age = care_start_age;
	}

	public java.lang.String getCare_end_age()  {
		
		return care_end_age;
	}

	public void setCare_end_age(java.lang.String care_end_age)  {
		this.care_end_age = care_end_age;
	};
}