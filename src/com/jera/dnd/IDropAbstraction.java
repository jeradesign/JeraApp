package com.jera.dnd;

import java.awt.Point;

/**
 *	An interface that abstracts the services that a complex component
 *	(e.g. JTree) needs to provide to whatever Drag and Drop service
 *	is currently supported.
 */
public interface IDropAbstraction
{
	public void dropAtPosition(Point dropPosition, IDraggedObject thingToDrop);
	public void hilightDropPosition(Point dropPosition, IDraggedObject thingDragged);
	public void unhiliteDropPosition();
}