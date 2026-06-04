package com.indivaragroup.jdt17.spring.dasar;

import com.indivaragroup.jdt17.spring.dasar.exam.DistributionService;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.DistributionConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.SalesConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.WarehouseConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application {

	static void startDistributionService() {
		var distributionConfigurationContext = new AnnotationConfigApplicationContext(
				DistributionConfiguration.class,
				WarehouseConfiguration.class,
				SalesConfiguration.class
		);

		DistributionService distributionService = distributionConfigurationContext.getBean(DistributionService.class);

		distributionService.distributeItem();

		distributionConfigurationContext.close();
	}

	public static void main(String[] args) {
//		var context = new AnnotationConfigApplicationContext(JDTConfiguration.class);
//		System.out.println(context.getBean("getInitialConfiguration"));
//		context.close();
//
//		var dbl = DatabaseConfiguration.getInstance();
//		var dbl2 = DatabaseConfiguration.getInstance();
//		System.out.println("database 1 = " + dbl);
//		System.out.println("database 2 = " + dbl2);
//
//		var contextBean = new AnnotationConfigApplicationContext(BeanConfiguration.class);
//		System.out.println(contextBean.getBean("helloDto"));
//		System.out.println(contextBean.getBean("worldDto"));
//		System.out.println(contextBean.getBean("testDto"));
//		contextBean.close();
//
//		var contextDuplicateBean = new AnnotationConfigApplicationContext(DuplicateBeanConfiguration.class);
//		HelloDTO foo1 = contextDuplicateBean.getBean("helloDto1", HelloDTO.class);
//		HelloDTO foo2 = contextDuplicateBean.getBean("helloDto2", HelloDTO.class);
//		System.out.println(foo1);
//		System.out.println(foo2);
//		contextDuplicateBean.close();
//
//		// bean primary
//		var contextPrimaryBean = new AnnotationConfigApplicationContext(PrimaryBeanConfiguration.class);
//		// kan mengambil
//		System.out.println(contextPrimaryBean.getBean("helloPrimary1"));
//		System.out.println(contextPrimaryBean.getBean("helloPrimary2"));
////		System.out.println(contextPrimaryBean.getBean("helloDto3"));
//		contextPrimaryBean.close();
//
//		var contextBeanName = new AnnotationConfigApplicationContext(BeanNameConfiguration.class);
//		HelloDTO helloDto1 = contextBeanName.getBean("helloSatuBean", HelloDTO.class);
//		HelloDTO helloDto2 = contextBeanName.getBean("helloDuaBean", HelloDTO.class);
//		System.out.println(helloDto1);
//		System.out.println(helloDto2);
//
//        // tanpa dependency injection
//
//        HelloInjection helloInjection = new HelloInjection();
//        WorldInjection worldInjection = new WorldInjection();
//        HelloWorldInjection helloWorldInjection = new HelloWorldInjection(helloInjection, worldInjection);
//
//        // dengan dependency injection
//        var contextDI = new AnnotationConfigApplicationContext(HelloWorldWithInjection.class);
//        HelloWorldWithInjection helloWorldWithInjection = contextDI.getBean(HelloWorldWithInjection.class);
//        System.out.println(helloWorldWithInjection.helloInjection().name());
//        System.out.println(helloWorldWithInjection.worldInjection().name());
//		contextDI.close();

		//depenceon
//		var dependOnBean = new AnnotationConfigApplicationContext(DependsOnConfiguration.class);
//		System.out.println(dependOnBean.getBean("foo"));
//		System.out.println(dependOnBean.getBean("bar"));

		startDistributionService();

		SpringApplication.run(Application.class, args);
	}

}
