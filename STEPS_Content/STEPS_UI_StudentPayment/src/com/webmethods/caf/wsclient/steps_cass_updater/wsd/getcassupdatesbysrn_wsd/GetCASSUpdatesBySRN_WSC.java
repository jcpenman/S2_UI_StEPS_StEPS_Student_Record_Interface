package com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.IgetCASSUpdatesBySRN_WSD_PortType.getCASSUpdatesBySRN.
 */
@ManagedBean(name = "GetCASSUpdatesBySRN")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCASSUpdatesBySRN_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3437435865426418688L;

	/**
	 * Default constructor
	 */
	public GetCASSUpdatesBySRN_WSC() {
		super(com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.IgetCASSUpdatesBySRN_WSD_PortType.class, // port type proxy class
			"getCASSUpdatesBySRN", // method to invoke
			new String[] { "getCASSUpdatesBySRN", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRN.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCASSUpdatesBySRN_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCASSUpdatesBySRN_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRNResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4628924623728216064L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRN getCASSUpdatesBySRN  = new  com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRN() ;

		public com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRN getGetCASSUpdatesBySRN() {
			return getCASSUpdatesBySRN;
		}

		public void setGetCASSUpdatesBySRN(com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRN getCASSUpdatesBySRN) {
			this.getCASSUpdatesBySRN = getCASSUpdatesBySRN;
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
	public com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRNResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.getCASSUpdatesBySRNResponse)result;
	}
	

		
}