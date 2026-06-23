package com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.IselectAllFromFutureReview_WSD_PortType.FS_selectAllFromFutureReview.
 */
@ManagedBean(name = "SelectAllFromFutureReview")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SelectAllFromFutureReview_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 42247354087542784L;

	/**
	 * Default constructor
	 */
	public SelectAllFromFutureReview_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.IselectAllFromFutureReview_WSD_PortType.class, // port type proxy class
			"FS_selectAllFromFutureReview", // method to invoke
			new String[] { "fs_selectallfromfuturereview", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReview.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:selectAllFromFutureReview_WSD.wsdl");
		setMapUrls(new String[] { "classpath:selectAllFromFutureReview_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReviewResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6072238881689749504L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReview fs_selectallfromfuturereview  = new  com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReview() ;

		public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReview getFs_selectallfromfuturereview() {
			return fs_selectallfromfuturereview;
		}

		public void setFs_selectallfromfuturereview(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReview fs_selectallfromfuturereview) {
			this.fs_selectallfromfuturereview = fs_selectallfromfuturereview;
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
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReviewResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereview_wsd.FS_selectAllFromFutureReviewResponse)result;
	}
	

		
}