/* $Id$ */

/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.app;

import com.jera.awt.Splash;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.io.*;
import java.util.Properties;
import java.util.Vector;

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
 * <LI>Show splash screen while starting up.
 * <LI>Show "About..." box when requested.
 * </UL>
 * 
 * @author John Brewer
 * @version $Release: $, $Date$
 *
 * @see com.jera.app.Application
 * @see com.jera.app.IDocModel
 */
public abstract class Application
{
	/** Used to measure application startup time. */
	private static long bootTime = System.currentTimeMillis();

	/** The application preference object. */
	private Properties appPrefs;
	
	/** Reference to the (single) application object */
	private static Application theApplication = null;

	/** Vector containing references to all singleton objects */
	private static Vector singletonRegistry = new Vector();

	/** Instance of splash screen for later hiding. */
	private Window splashScreen;
	
	private final String m_appName;
	private final String m_appVersion;

	public Application(String appName, String version)
	{
		m_appName = appName;
		m_appVersion = version;
		
		showSplash("Starting Up...");
		theApplication = this;
	}

	public void showSplash(String message)
	{
		splashScreen = createSplash(message, null);
		splashScreen.show();
	}

	public void showAbout(Frame parent)
	{
		createSplash("Click mouse to continue.", parent).show();
	}
	
	public Window createSplash(String message, Frame parent)
	{
		return new Splash(getName(), getVersion(), message, parent);
	}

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
	public boolean onQuit() throws IOException, CancelledException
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
		errorHandler = doCreateErrorHandler();
		handleMacIntegration();
		appPrefs = doLoadPreferences();
		if (appPrefs == null)
			doReportError("appPrefs == null in beginApplication!");
	}

	private void handleMacIntegration() {
		try {
			Class appleApplication = Class.forName("com.apple.eawt.Application");
		}
		catch (ClassNotFoundException e) {
			return; // guess we're not on a Mac
		}
		new MacApplicationAdapter(this);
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
	
	public String getName()
	{
		return m_appName;
	}		

	public String getVersion()
	{
		return m_appVersion;
	}		

	public String getPrefsFileName()
	{
		// Todo: use Mac and Windows Prefs directories properly.
		return System.getProperty("user.home") + File.separator + "." + getName() + ".prefs";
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
//			doReportError("Initializing preferences.");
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
		prefs.put("app.name", getName());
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
			props.store(fos, getName() + " Preferences");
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
	
	/*
	 *	Get the application's Properties.
	 *	Here solely for the use of com.jera.auth.License,
	 *	which needs a Properties object to load and store
	 *	a license certificate.
	 */
	protected Properties getAppProperties()
	{
		return appPrefs;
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
	
	protected boolean startingUp = true;
	
	public void hideSplash()
	{
		if (startingUp && splashScreen != null) {
			splashScreen.dispose();
			splashScreen = null;
if (false) {
			System.out.println(System.getProperty("java.vendor") + " " +
				System.getProperty("java.version") + " Startup Time: " +
				(System.currentTimeMillis() - bootTime));
}
			startingUp = false;
		}
	}
	
	protected Clipboard appClipboard = new Clipboard("Application Clipboard");
	
	public Clipboard getAppClipboard() { return appClipboard; }

	private IErrorHandler errorHandler;
	
	protected IErrorHandler doCreateErrorHandler()
	{
		return new DefaultErrorHandler();
	}
	
	public static void handleError(Throwable t)
	{
		if (Application.getApplication() != null &&
			Application.getApplication().errorHandler != null) {
			Application.getApplication().errorHandler.handleError(t);
		}
		else {
			t.printStackTrace();
		}
	}
	
	/**
	 *	Static convenience method for Application.getApplication().getName();
	 */
	public static String getAppName()
	{
		return Application.getApplication().getName();
	}
	
	/**
	 *	Static convenience method for Application.getApplication().getVersion();
	 */
	public static String getAppVersion()
	{
		return Application.getApplication().getVersion();
	}

	public boolean isSplashShowing() {
		return splashScreen != null;
	}

	public abstract Frame getFrontFrame();
}