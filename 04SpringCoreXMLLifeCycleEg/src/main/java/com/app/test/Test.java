package com.app.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.service.ExcelExportService;

public class Test {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("bean.xml");
		//ExcelExportService ees = (ExcelExportService)ac.getBean("eobj");
		Object ob = ac.getBean("eobj");
		System.out.println(ob);
		ac.close();//ac.cles
		
		
		
		/*
		 	From Constructor
			from Init() method
			ExcelExportService [fileName=saving to following, mode=Mode Through CSV]
			fromm destroy() method
		 */
	}
}
