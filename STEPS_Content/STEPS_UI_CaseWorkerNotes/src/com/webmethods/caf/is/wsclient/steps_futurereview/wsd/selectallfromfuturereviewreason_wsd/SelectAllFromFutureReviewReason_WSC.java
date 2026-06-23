package com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.IselectAllFromFutureReviewReason_WSD_PortType.FS_selectAllFromFutureReviewReason.
 */
@ManagedBean(name = "SelectAllFromFutureReviewReason")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SelectAllFromFutureReviewReason_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 389495253484308480L;

	/**
	 * Default constructor
	 */
	public SelectAllFromFutureReviewReason_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.IselectAllFromFutureReviewReason_WSD_PortType.class, // port type proxy class
			"FS_selectAllFromFutureReviewReason", // method to invoke
			new String[] { "fs_selectallfromfuturereviewreason", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReason.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:selectAllFromFutureReviewReason_WSD.wsdl");
		setMapUrls(new String[] { "classpath:selectAllFromFutureReviewReason_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReasonResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 381433140648598528L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReason fs_selectallfromfuturereviewreason  = new  com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReason() ;

		public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReason getFs_selectallfromfuturereviewreason() {
			return fs_selectallfromfuturereviewreason;
		}

		public void setFs_selectallfromfuturereviewreason(com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReason fs_selectallfromfuturereviewreason) {
			this.fs_selectallfromfuturereviewreason = fs_selectallfromfuturereviewreason;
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
	public com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReasonResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_futurereview.wsd.selectallfromfuturereviewreason_wsd.FS_selectAllFromFutureReviewReasonResponse)result;
	}
	

		
}