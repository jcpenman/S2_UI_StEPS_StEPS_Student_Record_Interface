/**
 * 
 */
package com.webmethods.caf.studentmanualregistration;

import java.util.Iterator;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;

import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class StudentManualRegistrationDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentmanualregistration.StudentManualRegistration studentManualRegistration = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.studentmanualregistration.ClientSideError clientSideError = null;
	private com.webmethods.caf.studentmanualregistration.AddressRequestBean addressRequestBean = null;
	private com.webmethods.caf.studentmanualregistration.RegistrationSupportingInfo registrationSupportingInfo = null;
	private com.webmethods.caf.studentmanualregistration.RegistrationProcessFlags registrationProcessFlags = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookup_WSC addressLookupWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAdd_WSC firstLineAddressWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.GetStudData_WSC getStudData = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.ValidStud_WSC validateStud = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.RegStud_WSC registerStud = null;
	private com.webmethods.caf.studentmanualregistration.CurrentRegistrationInfo currentRegistrationInfo = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider institutionDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider locationDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider maritalstatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider nationalityDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residenceDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider schemeDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residentialPremisesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationErrorsProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider duplicatesProvider = null;
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ADDRESSREQUESTBEAN_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REGISTRATIONSUPPORTINGINFO_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REGISTRATIONPROCESSFLAGS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CURRENTREGISTRATIONINFO_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ResidentialPremisesProvider.rowVariable}", "residentialPremise"},
		{"#{ResidentialPremisesProvider.valueBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.labelBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.array}", "#{StudentManualRegistrationDefaultviewView.firstLineAddressWrapper.result.residentialPremises}"},
	};
	private static final String[][] INSTITUTIONDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{institutionDDProvider.rowVariable}", "institutionDD"},
		{"#{institutionDDProvider.valueBinding}", "#{institutionDD.value}"},
		{"#{institutionDDProvider.labelBinding}", "#{institutionDD.label}"},
		{"#{institutionDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.institutionDD}"},
	};
	private static final String[][] COURSEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{courseDDProvider.rowVariable}", "courseDD"},
		{"#{courseDDProvider.valueBinding}", "#{courseDD.value}"},
		{"#{courseDDProvider.labelBinding}", "#{courseDD.label}"},
		{"#{courseDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.courseDD}"},
	};
	private static final String[][] LOCATIONDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{locationDDProvider.rowVariable}", "locationDD"},
		{"#{locationDDProvider.valueBinding}", "#{locationDD.value}"},
		{"#{locationDDProvider.labelBinding}", "#{locationDD.label}"},
		{"#{locationDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.locationDD}"},
	};
	private static final String[][] MARITALSTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{maritalstatusDDProvider.rowVariable}", "maritalstatusDD"},
		{"#{maritalstatusDDProvider.valueBinding}", "#{maritalstatusDD.value}"},
		{"#{maritalstatusDDProvider.labelBinding}", "#{maritalstatusDD.label}"},
		{"#{maritalstatusDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.maritalstatusDD}"},
	};
	private static final String[][] NATIONALITYDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{nationalityDDProvider.rowVariable}", "nationalityDD"},
		{"#{nationalityDDProvider.valueBinding}", "#{nationalityDD.value}"},
		{"#{nationalityDDProvider.labelBinding}", "#{nationalityDD.label}"},
		{"#{nationalityDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.nationalityDD}"},
	};
	private static final String[][] RESIDENCEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{residenceDDProvider.rowVariable}", "residenceDD"},
		{"#{residenceDDProvider.valueBinding}", "#{residenceDD.value}"},
		{"#{residenceDDProvider.labelBinding}", "#{residenceDD.label}"},
		{"#{residenceDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.residenceDD}"},
	};
	private static final String[][] SCHEMEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{schemeDDProvider.rowVariable}", "schemeDD"},
		{"#{schemeDDProvider.valueBinding}", "#{schemeDD.value}"},
		{"#{schemeDDProvider.labelBinding}", "#{schemeDD.label}"},
		{"#{schemeDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.schemeDD}"},
	};
	private static final String[][] VALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationErrorsProvider.rowType}", "java.lang.String"},
		{"#{ValidationErrorsProvider.rowVariable}", "validationError"},
		{"#{ValidationErrorsProvider.array}", "#{StudentManualRegistrationDefaultviewView.validateStud.result.validationErrors}"},
	};
	private static final String[][] DUPLICATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DuplicatesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.DuplicateInfo"},
		{"#{DuplicatesProvider.rowVariable}", "duplicate"},
		{"#{DuplicatesProvider.array}", "#{StudentManualRegistrationDefaultviewView.validateStud.result.duplicates}"},
	};
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider titleDDProvider = null;
	private static final String[][] TITLEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TitleDDProvider.rowVariable}", "titleDD"},
		{"#{TitleDDProvider.valueBinding}", "#{titleDD.value}"},
		{"#{TitleDDProvider.labelBinding}", "#{titleDD.value}"},
		{"#{TitleDDProvider.array}", "#{StudentManualRegistrationDefaultviewView.getSupportInfo.result.titleDD}"},
	};
	
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.GetSuppInfo_WSC getSupportInfo = null;
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{addressLookupWrapper.authCredentials.requiresAuth}", "true"},
		{"#{addressLookupWrapper.autoRefresh}", "false"},
		{"#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:addressLookupWrapper_WSD"},
		{"#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETSTUDDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudData.authCredentials.requiresAuth}", "true"},
		{"#{getStudData.autoRefresh}", "false"},
		{"#{getStudData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualRegistration.WSD:getStudData_WSD"},
		{"#{getStudData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATESTUD_PROPERTY_BINDINGS = new String[][] {
		{"#{validateStud.authCredentials.requiresAuth}", "true"},
		{"#{validateStud.autoRefresh}", "false"},
		{"#{validateStud.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualRegistration.WSD:validateStud_WSD"},
		{"#{validateStud.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateStud.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REGISTERSTUD_PROPERTY_BINDINGS = new String[][] {
		{"#{registerStud.authCredentials.requiresAuth}", "true"},
		{"#{registerStud.autoRefresh}", "false"},
		{"#{registerStud.parameters.createsessionrecord.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{registerStud.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualRegistration.WSD:registerStud_WSD"},
		{"#{registerStud.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{registerStud.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{firstLineAddressWrapper.authCredentials.requiresAuth}", "true"},
		{"#{firstLineAddressWrapper.autoRefresh}", "false"},
		{"#{firstLineAddressWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:firstLineAddressWrapper_WSD"},
		{"#{firstLineAddressWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{firstLineAddressWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETSUPPORTINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getSupportInfo.authCredentials.requiresAuth}", "true"},
		{"#{getSupportInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualRegistration.WSD:getSupportInfo_WSD"},
		{"#{getSupportInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSupportInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getSupportInfo.autoRefresh}", "false"},
	};
	
	/******************************************************************************************************************************
	private static final String[][] RESETVALIDATION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REGISTERSTUDENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] FETCHCOMPLETEADDRESSHOME_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] FETCHCOMPLETEADDRESSTERM_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RESETFORM_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] FINISHEDREGISTERING_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PREPOPULATESTUDENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] FETCHFIRSTLINEADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CHANGEINSTITUTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CHANGECOURSE_PROPERTY_BINDINGS = new String[][] {
	};

	******************************************************************************************************************************/

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    
		    this.getGetSupportInfo().refresh();
		    this.resetForm();
		    this.refreshSupportingInfo(null, null, null);
		    this.resetValidationServiceFlags();
			
		} catch (Exception e) {
			error(e);
			log(e);
		}	
		return null;
	}

	public com.webmethods.caf.studentmanualregistration.StudentManualRegistration getStudentManualRegistration()  {
		if (studentManualRegistration == null) {
		    studentManualRegistration = (com.webmethods.caf.studentmanualregistration.StudentManualRegistration)resolveExpression("#{StudentManualRegistration}");
		}
		return studentManualRegistration;
	}

	public com.webmethods.caf.studentmanualregistration.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.studentmanualregistration.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.studentmanualregistration.AddressRequestBean getAddressRequestBean()  {
		if (addressRequestBean == null) {
		    addressRequestBean = (com.webmethods.caf.studentmanualregistration.AddressRequestBean)resolveExpression("#{AddressRequestBean}");
		}
	
	    resolveDataBinding(ADDRESSREQUESTBEAN_PROPERTY_BINDINGS, addressRequestBean, "addressRequestBean", false, false);
		return addressRequestBean;
	}

	public com.webmethods.caf.studentmanualregistration.RegistrationSupportingInfo getRegistrationSupportingInfo()  {
		if (registrationSupportingInfo == null) {
		    registrationSupportingInfo = (com.webmethods.caf.studentmanualregistration.RegistrationSupportingInfo)resolveExpression("#{RegistrationSupportingInfo}");
		}
	
	    resolveDataBinding(REGISTRATIONSUPPORTINGINFO_PROPERTY_BINDINGS, registrationSupportingInfo, "registrationSupportingInfo", false, false);
		return registrationSupportingInfo;
	}

	public com.webmethods.caf.studentmanualregistration.RegistrationProcessFlags getRegistrationProcessFlags()  {
		if (registrationProcessFlags == null) {
		    registrationProcessFlags = (com.webmethods.caf.studentmanualregistration.RegistrationProcessFlags)resolveExpression("#{RegistrationProcessFlags}");
		}
	
	    resolveDataBinding(REGISTRATIONPROCESSFLAGS_PROPERTY_BINDINGS, registrationProcessFlags, "registrationProcessFlags", false, false);
		return registrationProcessFlags;
	}

	public com.webmethods.caf.studentmanualregistration.CurrentRegistrationInfo getCurrentRegistrationInfo()  {
		if (currentRegistrationInfo == null) {
		    currentRegistrationInfo = (com.webmethods.caf.studentmanualregistration.CurrentRegistrationInfo)resolveExpression("#{CurrentRegistrationInfo}");
		}
	
	    resolveDataBinding(CURRENTREGISTRATIONINFO_PROPERTY_BINDINGS, currentRegistrationInfo, "currentRegistrationInfo", false, false);
		return currentRegistrationInfo;
	}

	/**
	 * Getter method for the control with id='manualRegistrationForm:registrationBlockPanel'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlPanelGroup getRegistrationBlockPanel()  {
		return (com.webmethods.caf.faces.component.standard.HtmlPanelGroup)findComponentInRoot("manualRegistrationForm:registrationBlockPanel");
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAdd_WSC getFirstLineAddressWrapper()  {
		if (firstLineAddressWrapper == null) {
		    firstLineAddressWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAdd_WSC)resolveExpression("#{FirstLineAddressWrapper}");
		}
	
	    resolveDataBinding(FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS, firstLineAddressWrapper, "firstLineAddressWrapper", false, false);
		return firstLineAddressWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookup_WSC getAddressLookupWrapper()  {
		if (addressLookupWrapper == null) {
		    addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookup_WSC)resolveExpression("#{AddressLookupWrapper}");
		}
	
	    resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.GetStudData_WSC getGetStudData()  {
		if (getStudData == null) {
		    getStudData = (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.GetStudData_WSC)resolveExpression("#{GetStudData}");
		}
	
	    resolveDataBinding(GETSTUDDATA_PROPERTY_BINDINGS, getStudData, "getStudData", false, false);
		return getStudData;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.ValidStud_WSC getValidateStud()  {
		if (validateStud == null) {
		    validateStud = (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.ValidStud_WSC)resolveExpression("#{ValidateStud}");
		}
	
	    resolveDataBinding(VALIDATESTUD_PROPERTY_BINDINGS, validateStud, "validateStud", false, false);
		return validateStud;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.RegStud_WSC getRegisterStud()  {
		if (registerStud == null) {
		    registerStud = (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.RegStud_WSC)resolveExpression("#{RegisterStud}");
		}
	
	    resolveDataBinding(REGISTERSTUD_PROPERTY_BINDINGS, registerStud, "registerStud", false, false);
		return registerStud;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getInstitutionDDProvider()  {
		if (institutionDDProvider == null) {
		    institutionDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{InstitutionDDProvider}");
		}
	
	    resolveDataBinding(INSTITUTIONDDPROVIDER_PROPERTY_BINDINGS, institutionDDProvider, "institutionDDProvider", false, false);
		return institutionDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseDDProvider()  {
		if (courseDDProvider == null) {
		    courseDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CourseDDProvider}");
		}
	
	    resolveDataBinding(COURSEDDPROVIDER_PROPERTY_BINDINGS, courseDDProvider, "courseDDProvider", false, false);
		return courseDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getLocationDDProvider()  {
		if (locationDDProvider == null) {
		    locationDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{LocationDDProvider}");
		}
	
	    resolveDataBinding(LOCATIONDDPROVIDER_PROPERTY_BINDINGS, locationDDProvider, "locationDDProvider", false, false);
		return locationDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getMaritalstatusDDProvider()  {
		if (maritalstatusDDProvider == null) {
		    maritalstatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{MaritalstatusDDProvider}");
		}
	
	    resolveDataBinding(MARITALSTATUSDDPROVIDER_PROPERTY_BINDINGS, maritalstatusDDProvider, "maritalstatusDDProvider", false, false);
		return maritalstatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getNationalityDDProvider()  {
		if (nationalityDDProvider == null) {
		    nationalityDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{NationalityDDProvider}");
		}
	
	    resolveDataBinding(NATIONALITYDDPROVIDER_PROPERTY_BINDINGS, nationalityDDProvider, "nationalityDDProvider", false, false);
		return nationalityDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidenceDDProvider()  {
		if (residenceDDProvider == null) {
		    residenceDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ResidenceDDProvider}");
		}
	
	    resolveDataBinding(RESIDENCEDDPROVIDER_PROPERTY_BINDINGS, residenceDDProvider, "residenceDDProvider", false, false);
		return residenceDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSchemeDDProvider()  {
		if (schemeDDProvider == null) {
		    schemeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SchemeDDProvider}");
		}
	
	    resolveDataBinding(SCHEMEDDPROVIDER_PROPERTY_BINDINGS, schemeDDProvider, "schemeDDProvider", false, false);
		return schemeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidentialPremisesProvider()  {
		if (residentialPremisesProvider == null) {
		    residentialPremisesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ResidentialPremisesProvider}");
		}
	
	    resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationErrorsProvider()  {
		if (validationErrorsProvider == null) {
		    validationErrorsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ValidationErrorsProvider}");
		}
	
	    resolveDataBinding(VALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS, validationErrorsProvider, "validationErrorsProvider", false, false);
		return validationErrorsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getDuplicatesProvider()  {
		if (duplicatesProvider == null) {
		    duplicatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{DuplicatesProvider}");
		}
	
	    resolveDataBinding(DUPLICATESPROVIDER_PROPERTY_BINDINGS, duplicatesProvider, "duplicatesProvider", false, false);
		return duplicatesProvider;
	}
	

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTitleDDProvider()  {
		if (titleDDProvider == null) {
		    titleDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TitleDDProvider}");
		}
	
	    resolveDataBinding(TITLEDDPROVIDER_PROPERTY_BINDINGS, titleDDProvider, "titleDDProvider", false, false);
		return titleDDProvider;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.GetSuppInfo_WSC getGetSupportInfo()  {
		if (getSupportInfo == null) {
		    getSupportInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getsupportinfo_wsd.GetSuppInfo_WSC)resolveExpression("#{GetSupportInfo}");
		}
	
	    resolveDataBinding(GETSUPPORTINFO_PROPERTY_BINDINGS, getSupportInfo, "getSupportInfo", false, false);
		return getSupportInfo;
	}



	/**
	 * Action method
	 * This method is used to create a client-side generated message to the user
	 * @return null
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
	    
		return null;
	}
	
	/**
	 * Action method
	 * This method retrieves continuing student information, or creates blank entries for new students, for the user interface
	 * @return null
	 */
	public String prepopulateStudent() { 
		this.getGetStudData().getParameters().getGetStudData().setStudRefNo(this.getRegistrationSupportingInfo().getStud_ref_no());
		this.getGetStudData().getParameters().getGetStudData().setSessionCode(this.getSessionCode().getValue().toString());
	    this.getGetStudData().refresh();	 	
	    if(this.getGetStudData().getResult().getError_boolean().equalsIgnoreCase("false")) {	    	
	    	this.getRegistrationProcessFlags().setIsStudentPopulated(true);
	    	this.updateCurrentRegistrationInfo();
	    	this.refreshSupportingInfo(this.getCurrentRegistrationInfo().getCourse().getSchemeType(), this.getCurrentRegistrationInfo().getCourse().getSessionCode(), this.getCurrentRegistrationInfo().getCourse().getInstCode());
	    	
	    	if(!(this.getGetStudData().getResult().getError_text().equalsIgnoreCase("None")) && !(this.getGetStudData().getResult().getError_text().equalsIgnoreCase("")) ) {
	    		this.createMessage("Manual Registration", "warning", this.getGetStudData().getResult().getError_text());
	    		this.getRegistrationProcessFlags().setIsStudentPopulated(false);
	    	}
	    	
	    } else {
	    	this.getRegistrationProcessFlags().setIsStudentPopulated(false);
	    }
	    
		return null;
	}
	
	/**
	 * Action method
	 * This method will return all premises for a given postcode by
	 * invoking the Address checker software
	 * @return null
	 */
	public String fetchFirstLineAddress() {
		String whichAddress = PortalServlet.getCurrentRequest().getParameter("whichAddress");
		if(whichAddress.equalsIgnoreCase("HOME")){
			this.getAddressRequestBean().setPostCode(this.getCurrentRegistrationInfo().getHomeAddress().getPostCode());
		}else if(whichAddress.equalsIgnoreCase("TERM")) {
			this.getAddressRequestBean().setPostCode(this.getCurrentRegistrationInfo().getTermAddress().getPostCode());
		} else {
			this.createMessage("Manual Registration", "error", "There has been a serious error getting address details. Please try again.");
			return null;
		}
		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(this.getAddressRequestBean().getPostCode());
		this.getFirstLineAddressWrapper().refresh();
		
		return null;
	}

	/**
	 * Action method
	 * This method will return a complete Home address for a given postcode and premises by
	 * invoking the Address checker software. It will populate this information in the portlets Home Address bean
	 * @return null
	 */
	public String fetchCompleteAddressHome() {
		Address address = this.getCurrentRegistrationInfo().getHomeAddress();
		String premise = this.getAddressRequestBean().getHomePremise();
		this.updateAddress(address, premise);
		
		return null;
	}

	/**
	 * Action method
	 * This method will return a complete Term address for a given postcode and premises by
	 * invoking the Address checker software. It will populate this information in the portlets Term Address bean
	 * @return null
	 */
	public String fetchCompleteAddressTerm() {
		Address address = this.getCurrentRegistrationInfo().getTermAddress();
		String premise = this.getAddressRequestBean().getTermPremise();
		this.updateAddress(address, premise);
		
		return null;
	}

	/**
	 * Action method
	 * This method will update the list of institutions for the Insitution drop down after a different scheme type is selected
	 * @return null
	 */
	public String changeInstitution() {
		this.getCurrentRegistrationInfo().getCourse().setInstCode(null);
		this.refreshSupportingInfo(this.getCurrentRegistrationInfo().getCourse().getSchemeType(), this.getRegistrationSupportingInfo().getSessionCode(), this.getCurrentRegistrationInfo().getCourse().getInstCode());
	    
		return null;
	}

	/**
	 * Action method
	 * This method will update the list of courses for the Course drop down after a different institution is selected
	 * @return null
	 */
	public String changeCourse() {
		this.refreshSupportingInfo(this.getCurrentRegistrationInfo().getCourse().getSchemeType(), this.getRegistrationSupportingInfo().getSessionCode(), this.getCurrentRegistrationInfo().getCourse().getInstCode());
	    
		return null;
	}

	/**
	 * Action method
	 * This method validates the data entered by the user and if successfully validated, registers the student for the given session.
	 * If the data fails validation, the errors in vlaidation are displayed to the user.
	 * @return null
	 */
	public String registerStudent() {
		this.configureAddress();
	    this.updateValidationServiceParameters();
		this.getValidateStud().refresh();
		if (this.getValidateStud().getResult().isIsValid()) { // Only perform duplicate check if data is valid
			if (this.getConfirmedDuplicate()) {
				if (this.getValidateStud().getResult().isIsDuplicate()) {
					this.getValidateStud().getResult().setIsDuplicate(false); // User has confirm that they wish to register anyway, set Duplicate flag to false
				}
			}
		} else {
			this.getValidateStud().getResult().setIsDuplicate(false); // data isn't valid anyway so set Duplicate flag back to false
		}
		if (!this.getValidateStud().getResult().isIsDuplicate() && this.getValidateStud().getResult().isIsValid()) {
			updateRegistrationServiceParameters();
			this.getRegisterStud().refresh();
			if(this.getRegisterStud().getResult().getError_boolean().equalsIgnoreCase("false")) {
				this.resetForm();
			}
		}
		return null;
	}

	/**
	 * Action method
	 * This method iterates through the UIs controls and populates them with an empty string
	 * @return null
	 */
	public String resetForm() {
		this.recursiveReset(this.getRegistrationBlockPanel());
	    this.getRegistrationProcessFlags().setIsStudentPopulated(false);
	    this.getStudData = null;
		this.getSessionCode().setValue((String) this.getGetSupportInfo().getResult().getCurrentSession());
	    
		return null;
	}
	
	//----------------------------------------------------------------------
	//StEPSDefect479
	//----------------------------------------------------------------------
	public String superReset() {
		this.resetForm();
		this.resetValidationServiceFlags();
		return null;
	}
	//----------------------------------------------------------------------

	/**
	 * Action method
	 * This method will navigate the user to another page once they have finished registering. If the preference finishURL was
	 * populated, it will attempt to navigate there. If this was not populated, it will send them back to the users Start Page
	 * @return null
	 */
	public String finishedRegistering() {
		String finishURL = null;
		try {
			finishURL = this.getStudentManualRegistration().getFinishURL();
			if(finishURL == null || finishURL.equalsIgnoreCase("")) {
		    	finishURL = "user.current.start.page";
		    }
		    IPortletURL portletURL = createRenderUrl();
			portletURL.clearParameters();
			portletURL.clearState();
			portletURL.setBaseURL(finishURL);
			this.getFacesContext().getExternalContext().redirect(portletURL.toString());
		} catch (Exception e) {
			log(e);
		}
	
		return null;
	}

	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the support services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetSupportInfo().refresh();
		
	}

	/**
	 * This method is responsible for resetting services, service error fields and validation flags
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
		this.resetServiceErrors();
		//this.resetValidationServiceFlags();// Moved to resetValidation() method see defect 127
		this.getAddressRequestBean().setShowAddressScript("");
	}

	/**
	 * Get passed control parameter from current request
	 * @return boolean
	 */
	private boolean getConfirmedDuplicate() {
		if(PortalServlet.getCurrentRequest().getParameter("confirmedDuplicate").equalsIgnoreCase("Y")) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method will copy the output of the Get Student Data service to the managed beans of the portlet
	 */
	private void updateCurrentRegistrationInfo() {
		com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.RegistrationInfo regInfo = this.getGetStudData().getResult().getRegistrationInformation();
		
		this.getCurrentRegistrationInfo().setStudRefNo(this.getRegistrationSupportingInfo().getStud_ref_no());
		this.getCurrentRegistrationInfo().setTermLocation(regInfo.getTermLocation());
		
		Student student = this.getCurrentRegistrationInfo().getStudent();
		this.updateCurrentRegistrationInfoStudent(student, regInfo.getStudent());
				
		Address address = this.getCurrentRegistrationInfo().getHomeAddress();
		this.updateCurrentRegistrationInfoAddress(address, regInfo.getHomeAddress());
		address = this.getCurrentRegistrationInfo().getTermAddress();
		this.updateCurrentRegistrationInfoAddress(address, regInfo.getTermAddress());
		
		Course course = this.getCurrentRegistrationInfo().getCourse();
		this.updateCurrentRegistrationInfoCourse(course, regInfo.getCourse());
	}

	/**
	 * This method copies information from the output of the Get Student Data service, the Student section
	 * to the appropriate managed bean
	 * @param student
	 * @param regInfoStudent
	 */
	private void updateCurrentRegistrationInfoStudent(Student student, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.StudentInfo regInfoStudent) {
		//student.setDebt_only(regInfoStudent.);
		student.setNino(regInfoStudent.getNino());
		student.setTitle(regInfoStudent.getTitle());
		student.setForenames(regInfoStudent.getForenames());
		student.setSurname(regInfoStudent.getSurname());
		student.setSex(regInfoStudent.getSex());
		student.setDateOfBirth(regInfoStudent.getDob());
		student.setMaritalStatus(regInfoStudent.getMaritalStatus());
		student.setBirthDistrict(regInfoStudent.getBirthDistrict());
		student.setNationality(regInfoStudent.getNationality());
		student.setBirthCountry(regInfoStudent.getBirthCountry());
		student.setResidenceCountry(regInfoStudent.getResidenceCountry());
	}

	/**
	 * This method copies information from the output of the Get Student Data service, the Address section
	 * to the appropriate managed bean
	 * @param address
	 * @param addressInfo
	 */
	private void updateCurrentRegistrationInfoAddress(Address address, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.Address addressInfo) {
		address.setHouseNameNo(addressInfo.getHouseNameNo());
		address.setAddrL1(addressInfo.getAddrL1());
		address.setAddrL2(addressInfo.getAddrL2());
		address.setAddrL3(addressInfo.getAddrL3());
		address.setAddrL4(addressInfo.getAddrL4());
		address.setPostCode(addressInfo.getPostCode());
		address.setMailsort(addressInfo.getMailsort());
	}
	
	/**
	 * This method copies information from the output of the Get Student Data service, the Course section
	 * to the appropriate managed bean
	 * @param course
	 * @param courseInfo
	 */
	private void updateCurrentRegistrationInfoCourse(Course course,com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.getstuddata_wsd.CourseInfo courseInfo) {
		course.setSessionCode(this.getRegistrationSupportingInfo().getSessionCode());
		course.setSchemeType(courseInfo.getSchemeType());
		course.setInstCode(courseInfo.getInstCode());
		course.setCrseCode(courseInfo.getCrseCode());
		course.setCrseYearNo(courseInfo.getCrseYearNo());
	}

	/**
	 * This method copies information from the portlets beans to the validation services parameters
	 */
	private void updateValidationServiceParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.RegistrationInfo regInfo = this.getValidateStud().getParameters().getValidateStud().getRegistrationInformation();
		
		regInfo.setStudRefNo(this.getRegistrationSupportingInfo().getStud_ref_no());
		regInfo.setTermLocation(this.getCurrentRegistrationInfo().getTermLocation());
		
		Student currentRegistrationStudent = this.getCurrentRegistrationInfo().getStudent();
		this.updateValidationServiceStudentParameters(currentRegistrationStudent, this.getValidateStud().getParameters().getValidateStud().getRegistrationInformation().getStudent());
		
		Address currentRegistrationAddress = this.getCurrentRegistrationInfo().getHomeAddress();
		this.updateValidationServiceAddressParameters(currentRegistrationAddress, regInfo.getHomeAddress());
		currentRegistrationAddress = this.getCurrentRegistrationInfo().getTermAddress();
		this.updateValidationServiceAddressParameters(currentRegistrationAddress, regInfo.getTermAddress());
		
		Course currentRegistrationCourse = this.getCurrentRegistrationInfo().getCourse();
		this.updateValidationServiceCourseParameters(currentRegistrationCourse, regInfo.getCourse());
	}

	/**
	 * This method copies information from the portlets  Student bean to the validation services Student parameters
	 * @param currentRegistrationStudent
	 * @param studentInfo
	 */
	private void updateValidationServiceStudentParameters(Student currentRegistrationStudent, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.StudentInfo studentInfo) {
		studentInfo.setDebt_only(currentRegistrationStudent.getDebt_only());
		studentInfo.setNino(currentRegistrationStudent.getNino());
		studentInfo.setTitle(currentRegistrationStudent.getTitle());
		studentInfo.setForenames(currentRegistrationStudent.getForenames());
		studentInfo.setSurname(currentRegistrationStudent.getSurname());
		studentInfo.setSex(currentRegistrationStudent.getSex());
		studentInfo.setDob(currentRegistrationStudent.getDateOfBirth());
		studentInfo.setMaritalStatus(currentRegistrationStudent.getMaritalStatus());
		studentInfo.setBirthDistrict(currentRegistrationStudent.getBirthDistrict());
		studentInfo.setNationality(currentRegistrationStudent.getNationality());
		studentInfo.setBirthCountry(currentRegistrationStudent.getBirthCountry());
		studentInfo.setResidenceCountry(currentRegistrationStudent.getResidenceCountry());
	}

	/**
	 * This method copies information from the portlets Address bean to the validation services Address parameters
	 * @param currentRegistrationAddress
	 * @param addressInfo
	 */
	private void updateValidationServiceAddressParameters(Address currentRegistrationAddress, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.Address addressInfo) {
		addressInfo.setHouseNameNo(currentRegistrationAddress.getHouseNameNo());
		addressInfo.setAddrL1(currentRegistrationAddress.getAddrL1());
		addressInfo.setAddrL2(currentRegistrationAddress.getAddrL2());
		addressInfo.setAddrL3(currentRegistrationAddress.getAddrL3());
		addressInfo.setAddrL4(currentRegistrationAddress.getAddrL4());
		addressInfo.setPostCode(currentRegistrationAddress.getPostCode());
		addressInfo.setMailsort(currentRegistrationAddress.getMailsort());
	}

	/**
	 * This method copies information from the portlets Course bean to the validation services course parameters
	 * @param currentRegistrationCourse
	 * @param courseInfo
	 */
	private void updateValidationServiceCourseParameters(Course currentRegistrationCourse, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.CourseInfo courseInfo) {
		courseInfo.setSessionCode(currentRegistrationCourse.getSessionCode());
		courseInfo.setSchemeType(currentRegistrationCourse.getSchemeType());
		courseInfo.setInstCode(currentRegistrationCourse.getInstCode());
		courseInfo.setCrseCode(currentRegistrationCourse.getCrseCode());
		courseInfo.setCrseYearNo(currentRegistrationCourse.getCrseYearNo());
	}

	/**
	 * This service copies information from the portlets beans to the Register Student parameters
	 */
	private void updateRegistrationServiceParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.RegistrationInfo regInfo = this.getRegisterStud().getParameters().getCreatesessionrecord().getRegistrationInformation();
		
		regInfo.setStudRefNo(this.getRegistrationSupportingInfo().getStud_ref_no());
		regInfo.setTermLocation(this.getCurrentRegistrationInfo().getTermLocation());
		
		Student currentRegistrationStudent = this.getCurrentRegistrationInfo().getStudent();
		this.updateRegistrationServiceStudentParameters(currentRegistrationStudent, regInfo.getStudent());
		
		Address currentRegistrationAddress = this.getCurrentRegistrationInfo().getHomeAddress();
		this.updateRegistrationServiceAddressParameters(currentRegistrationAddress, regInfo.getHomeAddress());
		currentRegistrationAddress = this.getCurrentRegistrationInfo().getTermAddress();
		this.updateRegistrationServiceAddressParameters(currentRegistrationAddress, regInfo.getTermAddress());
		
		Course currentRegistrationCourse = this.getCurrentRegistrationInfo().getCourse();
		this.updateRegistrationServiceCourseParameters(currentRegistrationCourse, regInfo.getCourse());
	}

	/**
	 * This method copies the Student bean information to the parameters of the Register Student service
	 * @param currentRegistrationStudent
	 * @param studentInfo
	 */
	private void updateRegistrationServiceStudentParameters(Student currentRegistrationStudent, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.StudentInfo studentInfo) {
		studentInfo.setDebtOnly(currentRegistrationStudent.getDebt_only());
		studentInfo.setNino(currentRegistrationStudent.getNino());
		studentInfo.setTitle(currentRegistrationStudent.getTitle());
		studentInfo.setForenames(currentRegistrationStudent.getForenames());
		studentInfo.setSurname(currentRegistrationStudent.getSurname());
		studentInfo.setSex(currentRegistrationStudent.getSex());
		studentInfo.setDob(currentRegistrationStudent.getDateOfBirth());
		studentInfo.setMaritalStatus(currentRegistrationStudent.getMaritalStatus());
		studentInfo.setBirthDistrict(currentRegistrationStudent.getBirthDistrict());
		studentInfo.setNationality(currentRegistrationStudent.getNationality());
		studentInfo.setBirthCountry(currentRegistrationStudent.getBirthCountry());
		studentInfo.setResidenceCountry(currentRegistrationStudent.getResidenceCountry());
	}

	/**
	 * This method copies the Address bean information to the parameters of the Register Student service 
	 * @param currentRegistrationAddress
	 * @param addressInfo
	 */
	private void updateRegistrationServiceAddressParameters(Address currentRegistrationAddress, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.Address addressInfo) {
		addressInfo.setHouseNameNo(currentRegistrationAddress.getHouseNameNo());
		addressInfo.setAddrL1(currentRegistrationAddress.getAddrL1());
		addressInfo.setAddrL2(currentRegistrationAddress.getAddrL2());
		addressInfo.setAddrL3(currentRegistrationAddress.getAddrL3());
		addressInfo.setAddrL4(currentRegistrationAddress.getAddrL4());
		addressInfo.setPostCode(currentRegistrationAddress.getPostCode());
		addressInfo.setMailsort(currentRegistrationAddress.getMailsort());
	}

	/**
	 * This method copies information from the Course bean for the portlet to the parameters
	 * of the Register Student service 
	 * @param currentRegistrationCourse
	 * @param courseInfo
	 */
	private void updateRegistrationServiceCourseParameters(Course currentRegistrationCourse, com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.registerstud_wsd.CourseInfo courseInfo) {
		courseInfo.setSessionCode(currentRegistrationCourse.getSessionCode());
		courseInfo.setSchemeType(currentRegistrationCourse.getSchemeType());
		courseInfo.setInstCode(currentRegistrationCourse.getInstCode());
		courseInfo.setCrseCode(currentRegistrationCourse.getCrseCode());
		courseInfo.setCrseYearNo(currentRegistrationCourse.getCrseYearNo());
	}

	/**
	 * This method invokes the Address Lookup service with the passed post code and premises parameters
	 * and updates the Address bean with the correctly formatted address
	 * @param address
	 * @param premise
	 */
	private void updateAddress(Address address, String premise) {
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(this.getAddressRequestBean().getPostCode());
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(premise);	
		this.getAddressLookupWrapper().refresh();
		address.setHouseNameNo(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine1());
		address.setAddrL1(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine2());
		address.setAddrL2(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine3());
		address.setAddrL3(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine4());
		address.setAddrL4("");
	}

	/**
	 * ConfigureAddress() checks that address lines are populated correctly.
	 * Moves address lines up if previous ones are blank. 
	 */
	private void configureAddress() {
	    
		final int LOOPS = 4; // Number of cycles of do - while loop
		int count = 0;
		Address address = null;
		do {
			count++;
			address = this.getCurrentRegistrationInfo().getHomeAddress();
			this.compactAddressLines(address);
			address = this.getCurrentRegistrationInfo().getTermAddress();
			this.compactAddressLines(address);
		} while (count < LOOPS);
		
	}

	/**
	 * This method amends a passed address to condense it into as few lines as possible
	 * @param address
	 */
	private void compactAddressLines(Address address) {
		if (address.getAddrL1().equalsIgnoreCase("") && !address.getAddrL2().equalsIgnoreCase("")){				
			address.setAddrL1(address.getAddrL2());
			address.setAddrL2("");			
		}
		
		if (address.getAddrL2().equalsIgnoreCase("") && !address.getAddrL3().equalsIgnoreCase("")){
			address.setAddrL2(address.getAddrL3());
			address.setAddrL3("");							
		}		
		
		if (address.getAddrL3().equalsIgnoreCase("") && !address.getAddrL4().equalsIgnoreCase("")){
			address.setAddrL3(address.getAddrL4());
			address.setAddrL4("");			
		}
	}

	/**
	 * This method invokes the services that provide supporting information to the portlet with the passed parameters
	 * @param scheme
	 * @param session
	 * @param institution
	 */
	private void refreshSupportingInfo(String scheme, String session, String institution) {
		this.getGetSupportInfo().getParameters().getGetManRegMenuInfo().setScheme_type_in(scheme);
	    this.getGetSupportInfo().getParameters().getGetManRegMenuInfo().setSession_code_in(session);
	    this.getGetSupportInfo().getParameters().getGetManRegMenuInfo().setInst_code_in(institution);
	    this.getGetSupportInfo().refresh();
	    this.getRegistrationSupportingInfo().setReleaseYear(this.getGetSupportInfo().getResult().getStepsReleaseYear());
	    this.getRegistrationSupportingInfo().setSessionCode(session);
	    
	    if (this.getRegistrationSupportingInfo().getSessionCode() == null || this.getRegistrationSupportingInfo().getSessionCode().equalsIgnoreCase("")) {
			this.getRegistrationSupportingInfo().setSessionCode(this.getGetSupportInfo().getResult().getCurrentSession());
		}
	}

	/**
	 * Resets the validation flags to default values
	 */
	private void resetValidationServiceFlags() {
		this.getValidateStud().getResult().setIsDuplicate(false);
		this.getValidateStud().getResult().setDuplicates(new com.webmethods.caf.is.wsclient.steps_ui_student.manualregistration.wsd.validatestud_wsd.DuplicateInfo[] {});
		this.getValidateStud().getResult().setIsValid(true);
		this.getValidateStud().getResult().setValidationErrors(new String[] {});
	}

	/**
	 * Iterates through all the controls and resets their values to an empty string
	 * 
	 * @param parent
	 */
	private void recursiveReset(javax.faces.component.UIComponent parent) {
		Iterator<UIComponent> children = parent.getChildren().iterator();
		while (children.hasNext()) {
			UIComponent comp = children.next();
			if (comp instanceof UIInput) {
				((UIInput) comp).setValue("");
			} else {
				recursiveReset(comp);
			}
		}
	}

	/**
	 * This method resets the error reporting outputs of the portlets web services
	 */
	private void resetServiceErrors() {
		this.getAddressLookupWrapper().getResult().setError_boolean("false");
		this.getAddressLookupWrapper().getResult().setError_text("");
		this.getFirstLineAddressWrapper().getResult().setError_boolean("false");
		this.getFirstLineAddressWrapper().getResult().setError_text("");
		this.getGetSupportInfo().getResult().setError_boolean("false");
		this.getGetSupportInfo().getResult().setError_text("");
		this.getGetStudData().getResult().setError_boolean("false");
		this.getGetStudData().getResult().setError_text("");
		this.getValidateStud().getResult().setError_boolean("false");
		this.getValidateStud().getResult().setError_text("");
		this.getRegisterStud().getResult().setError_boolean("false");
		this.getRegisterStud().getResult().setError_text("");
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and sets the portlet flag to false
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}

	/**
	 * This method resets the validationServiceFlags service parameters. Defect 127 EJW
	 */
	public String resetValidation() {
		this.resetValidationServiceFlags();
	    
		return null;
	}

	/**
	 * Getter method for the control with id='manualRegistrationForm:sessionCode'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getSessionCode_1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("manualRegistrationForm:sessionCode");
	}

	/**
	 * Getter method for the control with id='manualRegistrationForm:sessionCode'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getSessionCode()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("manualRegistrationForm:sessionCode");
	}

	/**
	 * Getter method for the control with id='manualRegistrationForm:sessionCode'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getSessionCode_2()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("manualRegistrationForm:sessionCode");
	}


}