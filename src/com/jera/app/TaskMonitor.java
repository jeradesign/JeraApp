/* $Id:  */

/*
 * Copyright (C) 2003 John Brewer dba Jera Design
 */

package com.jera.app;

public interface TaskMonitor {
	void setMessage(String theMessage);

	void startIndeterminateTask(String theMessage);

	void startBoundedTask(int theMax, String theMessage);

	void stopTask();

	void setStep(int i, String s);
}
