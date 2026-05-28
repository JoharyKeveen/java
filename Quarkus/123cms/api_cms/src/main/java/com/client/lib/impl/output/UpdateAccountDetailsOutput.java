package com.client.lib.impl.output;

import java.util.HashMap;

public class UpdateAccountDetailsOutput extends CommonAIROutput
{
	public UpdateAccountDetailsOutput(HashMap hashmap){
		this.response = new HashMap();
		this.response = hashmap;
	}
}
