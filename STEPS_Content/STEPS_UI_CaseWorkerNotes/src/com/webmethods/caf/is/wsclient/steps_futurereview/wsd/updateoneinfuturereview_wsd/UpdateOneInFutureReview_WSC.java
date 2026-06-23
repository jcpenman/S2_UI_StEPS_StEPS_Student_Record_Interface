package com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.IupdateOneInFutureReview_WSD_PortType.FS_updateOneInFutureReview.
 */
@ManagedBean(name = "UpdateOneInFutureReview")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateOneInFutureReview_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3998600111462991872L;

	/**
	 * Default constructor
	 */
	public UpdateOneInFutureReview_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.IupdateOneInFutureReview_WSD_PortType.class, // port type proxy class
			"FS_updateOneInFutureReview", // method to invoke
			new String[] { "fs_updateoneinfuturereview", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReview.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateOneInFutureReview_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateOneInFutureReview_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReviewResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2476248302034847744L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReview fs_updateoneinfuturereview  = new  com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReview() ;

		public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReview getFs_updateoneinfuturereview() {
			return fs_updateoneinfuturereview;
		}

		public void setFs_updateoneinfuturereview(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReview fs_updateoneinfuturereview) {
			this.fs_updateoneinfuturereview = fs_updateoneinfuturereview;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReviewResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.updateoneinfuturereview_wsd.FS_updateOneInFutureReviewResponse)result;
	}
	

		
}