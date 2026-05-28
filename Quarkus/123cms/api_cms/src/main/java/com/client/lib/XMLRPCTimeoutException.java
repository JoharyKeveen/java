package com.client.lib;

/**
 * Will be thrown when a call to the server times out. The timeout can be 
 * set via {@link XMLRPCClient#setTimeout(int)}.
 * 
 * @author OMA API <mail@timroes.de>
 */
public class XMLRPCTimeoutException extends XMLRPCException {

	XMLRPCTimeoutException(String ex) {
		super(ex);
	}

}