/* $Id:  */

/*
 * Copyright (C) 2003 John Brewer dba Jera Design
 */

package com.jera.app;

import java.io.IOException;

import com.apple.eawt.ApplicationListener;
import com.apple.eawt.ApplicationEvent;

// TODO: figure out how to compile this on non-Mac platforms.

public class MacApplicationAdapter implements ApplicationListener {
	com.jera.app.Application jeraApp;

	public MacApplicationAdapter(com.jera.app.Application theJeraApp) {
		jeraApp = theJeraApp;
		com.apple.eawt.Application macApp = com.apple.eawt.Application.getApplication();
		macApp.addApplicationListener(this);

		macApp.addAboutMenuItem();
		macApp.setEnabledAboutMenu(true);

		macApp.addPreferencesMenuItem();
		if (jeraApp instanceof Preferable) {
			macApp.setEnabledPreferencesMenu(true);
		}
	}

	public void handleAbout(ApplicationEvent event) {
		jeraApp.showAbout(jeraApp.getFrontFrame());
		event.setHandled(true);
	}

	public void handleOpenApplication(ApplicationEvent event) {
		// treat as non-event, since app creates new window on startup already.
		// TODO: refactor class Application to recognize openApplication events.
	}

	public void handleOpenFile(ApplicationEvent event) {
		throw new RuntimeException("handleOpenFile is not supported");
	}

	public void handlePreferences(ApplicationEvent event) {
		if (jeraApp instanceof Preferable) {
			Preferable preferable = (Preferable) jeraApp;
			preferable.showPreferencesDialog();
		}
	}

	public void handlePrintFile(ApplicationEvent event) {
		throw new RuntimeException("handlePrintFile is not supported");
	}

	public void handleQuit(ApplicationEvent event) {
		try {
			if (jeraApp.onQuit()) {
				jeraApp.endApplication();
			}
		}

		catch (IOException e) {
			jeraApp.doReportError(e.toString());
		}

		catch (CancelledException e) {
			return;
		}
	}

	public void handleReOpenApplication(ApplicationEvent event) {
		if (jeraApp instanceof DocApplication) {
			DocApplication docApplication = (DocApplication) jeraApp;
			docApplication.newDocument();
		}
	}
}
