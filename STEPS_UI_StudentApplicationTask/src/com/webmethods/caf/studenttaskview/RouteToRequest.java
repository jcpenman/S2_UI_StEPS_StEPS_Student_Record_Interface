package com.webmethods.caf.studenttaskview;

/**
 * This bean holds the information for Route To requests
 * @author Paddy
 *
 */
public class RouteToRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String routeTo;
	private java.lang.String changeTaskTypeRouteTo;
	private java.util.ArrayList<java.lang.String> reassignTLQReasons = null;
	private static final String[][] REASSIGNTLQREASONS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<java.lang.String> reassignWQReasons = null;
	private static final String[][] REASSIGNWQREASONS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<java.lang.String> reassignUserReasons = null;
	private static final String[][] REASSIGNUSERREASONS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String routeToWQReason;
	private java.lang.String routeToTLQReason;
	private java.lang.String routeToUserReason;
	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.setRouteTo("");
    	this.setRouteToWQReason("");
    	this.setRouteToTLQReason("");
    	this.setRouteToUserReason("");
    }

	public java.lang.String getRouteTo()  {
		
		return routeTo;
	}

	public void setRouteTo(java.lang.String routeTo)  {
		this.routeTo = routeTo;
	}

	public java.lang.String getChangeTaskTypeRouteTo()  {
		
		return changeTaskTypeRouteTo;
	}

	public void setChangeTaskTypeRouteTo(java.lang.String changeTaskTypeRouteTo)  {
		this.changeTaskTypeRouteTo = changeTaskTypeRouteTo;
	}

	public java.lang.String getRouteToWQReason()  {
		
		return routeToWQReason;
	}

	public void setRouteToWQReason(java.lang.String routeToWQReason)  {
		this.routeToWQReason = routeToWQReason;
	}

	public java.lang.String getRouteToTLQReason()  {
		
		return routeToTLQReason;
	}

	public void setRouteToTLQReason(java.lang.String routeToTLQReason)  {
		this.routeToTLQReason = routeToTLQReason;
	}

	public java.lang.String getRouteToUserReason()  {
		
		return routeToUserReason;
	}

	public void setRouteToUserReason(java.lang.String routeToUserReason)  {
		this.routeToUserReason = routeToUserReason;
	}

	public java.util.ArrayList<java.lang.String> getReassignTLQReasons()  {
		if (reassignTLQReasons == null) {
			reassignTLQReasons = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(REASSIGNTLQREASONS_PROPERTY_BINDINGS, reassignTLQReasons, "reassignTLQReasons", false, false);
		return reassignTLQReasons;
	}

	public void setReassignTLQReasons(java.util.ArrayList<java.lang.String> reassignTLQReasons)  {
		this.reassignTLQReasons = reassignTLQReasons;
	}

	public java.util.ArrayList<java.lang.String> getReassignWQReasons()  {
		if (reassignWQReasons == null) {
			reassignWQReasons = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(REASSIGNWQREASONS_PROPERTY_BINDINGS, reassignWQReasons, "reassignWQReasons", false, false);
		return reassignWQReasons;
	}

	public void setReassignWQReasons(java.util.ArrayList<java.lang.String> reassignWQReasons)  {
		this.reassignWQReasons = reassignWQReasons;
	}

	public java.util.ArrayList<java.lang.String> getReassignUserReasons()  {
		if (reassignUserReasons == null) {
			reassignUserReasons = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(REASSIGNUSERREASONS_PROPERTY_BINDINGS, reassignUserReasons, "reassignUserReasons", false, false);
		return reassignUserReasons;
	}

	public void setReassignUserReasons(java.util.ArrayList<java.lang.String> reassignUserReasons)  {
		this.reassignUserReasons = reassignUserReasons;
	};
}