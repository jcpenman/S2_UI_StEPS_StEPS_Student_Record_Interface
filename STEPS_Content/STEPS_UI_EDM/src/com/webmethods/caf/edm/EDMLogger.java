package com.webmethods.caf.edm;

/**
 * Ranj Benning - 26/05/2014 
 * 
 * Logging
 * 
 * There does not seem to be a standard mechanism used throughout the application for logging messages (log4j or similar).
 * Until a more robust application wide mechanism has been discussed/agreed, I will log debug messages via a simple flag check in the code.
 * Obviously this can/should be enhanced and improved upon (either moving to log4j or extending this code and moving to a common package/location). 
 * However, I think this is a step in the right direction and at least a slight improvement on simply adding/removing log messages when debugging an issue.
 */
public class EDMLogger extends com.webmethods.caf.faces.bean.BasePageBean {

	private static final long serialVersionUID = 1L;

	/**
	 * The value of variable 'isDebug' should only be set to true when a developer is debugging issues.
	 */
	private static final Boolean isDebug = false;

	private static final String LOG_LEVEL_DEBUG = "DEBUG";
	private static final String LOG_LEVEL_INFO = "INFO";
	private static final String LOG_LEVEL_WARNING = "WARNING";
	private static final String LOG_LEVEL_ERROR = "ERROR";
	
	
	private static final String LOG_MSG_HIGHLIGHTER_START = "********** ";
	private static final String LOG_MSG_HIGHLIGHTER_END = " **********";
	
	/**
	 * Parameter message is the message that is to be written to the log.
	 * Parameter logLevel has been added so that the method can be extended more easily (e.g. add logic to deal with warning and/or error messages in a different way).
	 */
	private void logMessage(String message, String logLevel) {
		// Check flag 'isDebug' is set and check that 'logLevel' passed in is set to 'DEBUG' before writing 'message' passed in to log.
		if (logLevel.equalsIgnoreCase(LOG_LEVEL_DEBUG)) {
			log(LOG_MSG_HIGHLIGHTER_START + "EDM LOG --- DEBUG - " + message + LOG_MSG_HIGHLIGHTER_END);
		}
		else if (logLevel.equalsIgnoreCase(LOG_LEVEL_INFO)) {
			log(LOG_MSG_HIGHLIGHTER_START + "EDM LOG --- INFO  - " + message + LOG_MSG_HIGHLIGHTER_END);
		}		
		else if (logLevel.equalsIgnoreCase(LOG_LEVEL_WARNING)) {
			log(LOG_MSG_HIGHLIGHTER_START + "EDM LOG --- WARNING - " + message + LOG_MSG_HIGHLIGHTER_END);
		}
		else if (logLevel.equalsIgnoreCase(LOG_LEVEL_ERROR)) {
			log(LOG_MSG_HIGHLIGHTER_START + "EDM LOG --- ERROR - " + message + LOG_MSG_HIGHLIGHTER_END);
		}	
	}

	public void logDebug(String message) {
		if (isDebug) {
			logMessage(message, LOG_LEVEL_DEBUG);
		}
	}
	
	public void logInfo(String message) {
		logMessage(message, LOG_LEVEL_INFO);
	}

	public void logWarning(String message) {
		logMessage(message, LOG_LEVEL_WARNING);
	}

	public void logError(String message) {
		logMessage(message, LOG_LEVEL_ERROR);
	}
	
}
