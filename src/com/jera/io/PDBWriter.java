package com.jera.io;

import java.io.*;
import java.util.Vector;

public class PDBWriter
{
	private DataOutputStream outStream;
	private Vector records = new Vector();
	private String nameString = null;
	short attributes;
	short version;
	int creationDate;
	int modDate;
	int backupDate;
	int modNum;
	byte[] type = new byte[4];
	byte[] creator = new byte[4];
	
	public PDBWriter(OutputStream os)
	{
		outStream = new DataOutputStream(os);
	}
	
	public void setType(String typeString)
	{
		stuffBytes(typeString, type);
	}
	
	public void setCreator(String creatorString)
	{
		stuffBytes(creatorString, creator);
	}
	
	/**
	 * Add a record.
	 * @param data the data for the record.
	 */
	public void addRecord(byte[] data)
	{
		addRecord(data, 0, data.length);
	}
	
	public void addRecord(byte[] data, int offset, int length)
	{
		byte[] entry = new byte[length];
		System.arraycopy(data, offset, entry, 0, length);
		records.addElement(entry);
	}
	
	public void setRecordAt(int recordNo, byte[] data)
	{
		setRecordAt(recordNo, data, 0, data.length);
	}
	
	public void setRecordAt(int recordNo, byte[] data, int offset, int length)
	{
		byte[] entry = new byte[length];
		System.arraycopy(data, offset, entry, 0, length);
		records.setElementAt(entry, recordNo);
	}
	
	public void close() throws IOException
	{
		byte[] name = new byte[32];
		if (nameString != null) {
			nameString.getBytes(0, nameString.length(), name, 0);
		}
		outStream.write(name, 0, 32);

		outStream.writeShort(attributes);
		
		outStream.writeShort(version);

		outStream.writeInt(creationDate);
		outStream.writeInt(modDate);
		outStream.writeInt(backupDate);
		outStream.writeInt(modNum);
		
		outStream.writeInt(0);	// appInfoArea
		outStream.writeInt(0);	// sortInfoArea
		outStream.write(type, 0, 4);
		outStream.write(creator, 0, 4);
		outStream.writeInt(0);	// uniqueIDSeed;
		outStream.writeInt(0);	// nextRecordListID
		outStream.writeShort(records.size());
		int offset = 80 + 8 * records.size();
		for (int i=0; i<records.size(); i++) {
			outStream.writeInt(offset);
			outStream.writeInt(0); // record attributes + uniqueID
			offset += ((byte[])(records.elementAt(i))).length;
		}
		for (int i=0; i<records.size(); i++) {
			byte[] outBuf = (byte[])(records.elementAt(i));
			outStream.write(outBuf, 0, outBuf.length);
		}
	}
	
	private static void stuffBytes(String source, byte[] dest)
	{
		for (int i = 0; i<dest.length && i < source.length(); i++) {
			dest[i] = (byte)(source.charAt(i));	// TODO better mapping
		}
	}
}