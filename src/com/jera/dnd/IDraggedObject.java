package com.jera.dnd;

import javax.swing.Icon;

/**
 *	An interface returned by locateDraggedObject.
 */
public interface IDraggedObject extends Icon
{
	Object getPayload();	// TODO: add mime type support.
}