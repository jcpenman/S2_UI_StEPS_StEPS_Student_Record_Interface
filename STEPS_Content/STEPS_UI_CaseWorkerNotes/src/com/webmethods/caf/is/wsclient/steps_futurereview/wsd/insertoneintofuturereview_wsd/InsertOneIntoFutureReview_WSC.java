package com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.IinsertOneIntoFutureReview_WSD_PortType.FS_insertOneIntoFutureReview.
 */
@ManagedBean(name = "InsertOneIntoFutureReview")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertOneIntoFutureReview_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8056666227776949248L;

	/**
	 * Default constructor
	 */
	public InsertOneIntoFutureReview_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.IinsertOneIntoFutureReview_WSD_PortType.class, // port type proxy class
			"FS_insertOneIntoFutureReview", // method to invoke
			new String[] { "fs_insertoneintofuturereview", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReview.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertOneIntoFutureReview_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertOneIntoFutureReview_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReviewResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6954960565844062208L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReview fs_insertoneintofuturereview  = new  com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReview() ;

		public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReview getFs_insertoneintofuturereview() {
			return fs_insertoneintofuturereview;
		}

		public void setFs_insertoneintofuturereview(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReview fs_insertoneintofuturereview) {
			this.fs_insertoneintofuturereview = fs_insertoneintofuturereview;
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
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReviewResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.insertoneintofuturereview_wsd.FS_insertOneIntoFutureReviewResponse)result;
	}
	

		
}