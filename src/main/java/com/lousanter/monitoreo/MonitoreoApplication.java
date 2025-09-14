package com.lousanter.monitoreo;

import com.lousanter.monitoreo.services.VectorStore.IndexingService;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MonitoreoApplication {

	public static void main(String[] args) {
		  ApplicationContext context = SpringApplication.run(MonitoreoApplication.class, args);
		  IndexingService indexingService = context.getBean(IndexingService.class);
		  //indexingService.indexig();

	}



}
