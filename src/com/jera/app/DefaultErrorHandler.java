package com.jera.app;

public class DefaultErrorHandler implements IErrorHandler
{
	public void handleError(Throwable T)
	{
		T.printStackTrace();
	}
}