/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * This file is an unpublished work and trade secret of Jera Design.
 * Reproduction or disclosure without the express written permission
 * of Jera Design is prohibited.
 */

package com.jera.swing;

import javax.swing.*;

/**
 *  utility extension to JMenu
 */

public class JeraMenu extends JMenu
{
	/**
	 *	Creates a new JeraMenu with no text.
	 */ 
	public JeraMenu()
	{
		super();
	}

	/**
	 *	Creates a new JMenu with the supplied string as its text
	 */
	public JeraMenu(String s) 
	{
		super(s);
	}

	/**
	 *	Creates a new JMenu with the supplied string as its text and specified as a tear-off menu or not. 
	 */
	public JeraMenu(String s, boolean b)
	{
		super(s, b);
	}

	/**
	 *	Add a menuItem based on an Action.
	 *	Overrides JMenu method of same signature to not show Icon by default.
	 */
	public JMenuItem add(Action a)
	{
		return add(a, '\0', null, false);
	}
	
	/**
	 *	Add a menuItem based on an Action.
	 *
	 *	@param a the Action
	 *	@param showIcon whether or not to show the Action's Icon in the menu
	 */
	public JMenuItem add(Action a, boolean showIcon)
	{
		return add(a, '\0', null, showIcon);
	}
	
	 
	/**
	 *	Add a menuItem based on an Action with mnemonic and accelerator,
	 *	but not showing icon.
	 *	Equivalent to <CODE>add(a, mnemonic, accellerator, false)</CODE>.
	 *
	 *	@param a			the Action
	 *	@param mnemonic		the keycode of a mnemonic (or '\0' for none)
	 *	@param accelerator	the accelerator KeyStroke (or null for none)
	 */
	public JMenuItem add(Action a, char mnemonic, KeyStroke accelerator)
	{
		return add(a, mnemonic, accelerator, false);
	}
	
	/**
	 *	Add a menuItem based on an Action with mnemonic, accelerator,
	 *	showing Icon if desired.
	 *
	 *	@param a			the Action
	 *	@param mnemonic		the keycode of a mnemonic (or '\0' for none)
	 *	@param accelerator	the accelerator KeyStroke (or null for none)
	 *	@param showIcon		true if Action's Icon should be displayed in menu
	 */
	public JMenuItem add(Action a, char mnemonic, KeyStroke accelerator, boolean showIcon)
	{
		JMenuItem theItem = super.add(a);
		
		if (mnemonic != 0)
			theItem.setMnemonic(mnemonic);
		if (accelerator != null)
			theItem.setAccelerator(accelerator); 
		if (showIcon == false)
			theItem.setIcon(null);	// clear out icon set by super.add()

		return theItem;
	}
}