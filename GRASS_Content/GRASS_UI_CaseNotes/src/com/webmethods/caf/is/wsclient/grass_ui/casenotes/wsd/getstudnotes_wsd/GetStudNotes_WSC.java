package com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.IgetStudNotes_WSD_PortType.getStudNotes.
 */
public class GetStudNotes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2639970082822657024L;

	/**
	 * Default constructor
	 */
	public GetStudNotes_WSC() {
		super(com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.IgetStudNotes_WSD_PortType.class, // port type proxy class
			"getStudNotes", // method to invoke
			new String[] { "getStudNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4983840860905381888L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotes getStudNotes  = new  com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotes() ;

		public com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotes getGetStudNotes() {
			return getStudNotes;
		}

		public void setGetStudNotes(com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotes getStudNotes) {
			this.getStudNotes = getStudNotes;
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
	public com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.getStudNotesResponse)result;
	}
	

		
}