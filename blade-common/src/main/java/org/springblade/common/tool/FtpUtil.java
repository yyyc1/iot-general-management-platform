package org.springblade.common.tool;


import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FtpUtil {
	private static String LOCAL_BASE_PATH="D:\\Program Files\\FTP\\testdownload\\";
	private static String FTP_BASE_PATH="./";
	private static String ADDRESS="106.12.166.210";
	private static int PORT=49511;
	private static String USERNAME="ftpadmi";
	private static String PASSWORD="1575091475891580930";

	private static FTPClient getFtpClient(String address,int port,String username,String password){


		FTPClient client= new FTPClient();
		try {
			client.connect(address,port);
			client.login(username,password);
			client.setFileType(FTPClient.BINARY_FILE_TYPE);
			client.setFileTransferMode(FTPClient.PASSIVE_LOCAL_DATA_CONNECTION_MODE);
		} catch (IOException e) {
			e.printStackTrace();
			System.err.println("FTP连接失败");
			return null;
		}

		return client;
	}
	private static FTPClient getFtpClient() throws IOException {
		return getFtpClient(ADDRESS,PORT,USERNAME,PASSWORD);
	}
	private static boolean closeFtpClient(FTPClient client){
		try {
			client.logout();
			client.disconnect();
		} catch (IOException e) {
			System.err.println("FTP连接关闭失败");
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public static boolean upload(String localFilePath,String localFileName,String ftpFilePath, String ftpFileName, FTPClient client){
		File file = new File(localFilePath+localFileName);
		InputStream stream= null;
		try {
			stream = new FileInputStream(file);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			client.changeWorkingDirectory(ftpFilePath);
			//client.storeFile(ftpFileName,stream);
			client.storeFile(new String(ftpFileName.getBytes("UTF-8"),"iso-8859-1"),stream);
			stream.close();
		} catch (IOException e) {
			System.err.println("上传失败");
			e.printStackTrace();
			return false;
		}
		closeFtpClient(client);
		return true;
	}
	public static boolean downLoad(String ftpFilePath, String ftpFileName,String localFilePath,String localFileName, FTPClient client) throws IOException {
		client.changeWorkingDirectory(ftpFilePath);
		File file =new File(localFilePath+localFileName);
		OutputStream stream = new FileOutputStream(file);
		boolean result = client.retrieveFile(new String(ftpFileName.getBytes(StandardCharsets.UTF_8),"iso-8859-1"),stream);
		//boolean result = client.retrieveFile(ftpFileName,stream);
 		System.out.println(result);
		closeFtpClient(client);
		return result;
	}

//	public static void main(String[] args) throws IOException {
//		System.out.println(upload(LOCAL_BASE_PATH,"123.png",FTP_BASE_PATH,"123.png",getFtpClient()));
//
//	}


}
