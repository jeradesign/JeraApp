/* $Id$ */

/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.app;

import java.io.*;
import java.util.*;

/**
 * A generic application base class.
 * Clients will typically create a subclass of Application containing their
 * <code>public static void main(String[] args)</code> method, which
 * will create an instance of their subclass and invoke the (overridden)
 * <code>start()</code> method.
 *
 * <P>
 * Responsibilities:
 * <UL>
 * <LI>Provide an anchor for singletons, which otherwise might be
 * garbage collected under Java 1.1.
 * <LI>Manage preferences.
 * <LI>Manage resources, especially i18n-related resources.
 * </UL>
 * 
 * @author John Brewer
 * @version $Release$, $Date$
 *
 * @see com.jera.app.Application
 * @see com.jera.app.Document
 */
public class Application
{
	/**
	 * the application preferences
	 */
	private Properties appPrefs;
	
	/**
	 * reference to the (single) application object
	 */
	private static Application theApplication = null;

	/**
	 * Vector containing references to all singleton objects
	 */
	private static Vector singletonRegistry = new Vector();

	/**
	 * Get a reference to the (single) application object.
	 */
	public static Application getApplication()
	{
		return theApplication;
	}
	
	/**
	 * Anchor a singleton to this class so that it can't be garbage collected
	 * under Java 1.1.
	 */
	public static void anchorSingleton(Object o)
	{
		singletonRegistry.addElement(o);
	}
	
	/**
	 * Unanchor a singleton. This makes the singleton eligible for garbage
	 * collection under Java 1.1.
	 */
	public static void unanchorSingleton(Object o)
	{
		singletonRegistry.removeElement(o);
	}
	
	/** 
	 * Handle a "Quit" event.
	 *
	 * @return true if the application grants permission to quit.
	 */
	public boolean onQuit()
	{
		return true;
	}
	
	/** 
	 * Start the application running.
	 *
	 * @see com.jera.app.DocApplication
	 */
	public void beginApplication()
	{
		appPrefs = doLoadPreferences();
		if (appPrefs == null)
			doReportError("appPrefs == null in beginApplication!");
	}
	
	/**
	 * This function is called to actually halt the application, as opposed to
	 * onQuit, which merely begins an orderly shutdown. If onQuit is not aborted,
	 * it will eventually call this function. This function does not return; rather
	 * it calls <code>System.exit(0)</code>.
	 */
	public void endApplication()
	{
		if (appPrefs == null)
			doReportError("appPrefs == null in endApplication!");
		doSavePreferences(appPrefs);
		System.exit(0);
	}
	
	public String getApplicationName()
	{
		return "Generic Application";
	}
	
	public String getShortApplicationName()
	{
		return "GenericApplication";
	}
	
	public String getPrefsFileName()
	{
		return getShortApplicationName() + ".prefs";
	}

	/**
	 * Load preferences from the default location.
	 * Override this method to load preferences from someplace else.
	 *
	 * @return a Properties object that will be installed as the application preferences
	 */
	protected Properties doLoadPreferences()
	{
		try {
			FileInputStream fis = new FileInputStream(getPrefsFileName());
			Properties prefs = new Properties();
			prefs.load(fis);
			fis.close();
			return prefs;
		}
		catch (FileNotFoundException fnfe) {
			doReportError("Initializing preferences.");
			return doInitPreferences();
			}
		catch (Exception e) {
			doReportError("Error loading preferences: " + e.toString() + "; will use default preferences instead");
			return doInitPreferences();
		}
	}
	
	/**
	 * initialize preferences. Called if attempt to load preferences fails.
	 *
	 * @return a Properties object containing the default application preferences.
	 */
	protected Properties doInitPreferences()
	{
		Properties prefs = new Properties();
		prefs.put("app.name", getApplicationName());
		return prefs;
	}
	
	/**
	 * Save preferences to the default location.
	 * Override this method to load preferences from someplace else.
	 *
	 * @param props the property list containing the application preferences
	 */
	protected void doSavePreferences(Properties props)
	{
		try {
			FileOutputStream fos = new FileOutputStream(getPrefsFileName());
			if (props == null) doReportError("props == null");
			if (fos == null) doReportError("fos == null");
			props.save(fos, getApplicationName() + " Preferences");
			fos.close();
		}
		catch (Exception e) {
			e.printStackTrace();
			doReportError("Error saving preferences: " + e.toString());
		}
	}
	
	public String getPreference(String key)
	{
		return appPrefs.getProperty(key);
	}
	
	public String getPreference(String key, String defaultValue)
	{
		return appPrefs.getProperty(key, defaultValue);
	}
	
	public void setPreference(String key, String value)
	{
		appPrefs.put(key, value);
	}
	
	protected void doReportError(String s)
	{
		System.out.println(s);
	}
}