package com.app.service;

public class ExcelExportService {
	private String fileName;
	private String mode;
	
	//upper case and lower case => ctrl+shift+x and Y
	public void setup() {
		System.out.println("from Init() method");
	}
	public void clean() {
		System.out.println("fromm destroy() method");
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getMode() {
		return mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	public ExcelExportService(String fileName, String mode) {
		super();
		this.fileName = fileName;
		this.mode = mode;
	}
	public ExcelExportService() {
		super();
		System.out.println("From Constructor");
	}
	@Override
	public String toString() {
		return "ExcelExportService [fileName=" + fileName + ", mode=" + mode + "]";
	}
}
