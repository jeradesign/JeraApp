package com.jera.dnd;

import java.awt.Point;

/**
 *	An interface that abstracts the services that a complex component
 *	(e.g. JTree) needs to provide to whatever Drag and Drop service
 *	is currently supported.
 */
public interface IDropAbstraction
{
	public void DropAtPosition(Point dropPosition, Object thingToDrop);
	public void HilightDropPosition(Point dropPosition);
	public void UnhiliteDropPosition();
}