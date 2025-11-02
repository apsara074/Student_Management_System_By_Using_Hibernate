package org.exception;

public class StudentInvalidException extends RuntimeException
{
private String exceptionmsg;
	
	public StudentInvalidException()
	{
		
	}

	public StudentInvalidException(String exceptionmsg)
	{
		this.exceptionmsg = exceptionmsg;
	}

	public String getExceptionmsg() 
	{
		return exceptionmsg;
	}

	public void setExceptionmsg(String exceptionmsg)
	{
		this.exceptionmsg = exceptionmsg;
	}

	@Override
	public String toString() {
		return "StudentInvalidException [exceptionmsg=" + exceptionmsg + "]";
	}
	

}
