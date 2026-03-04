package com.JPADemo.JPAProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class JpaProjectApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(JpaProjectApplication.class, args);
		CourseRepostiory repo = context.getBean(CourseRepostiory.class);
		System.out.println(repo.getClass());
		/*
		when we write context.getBean() this return CourseRepository object but actually it will return proxy object.
		repo.getClass() = class jdk.proxy2.$Proxy108

		 */
		Courses c = new Courses();
	//	c.setCourse_id(3);
	//	c.setCourse_name("FullStackPython");
	//	c.setCourse_duration("3Months");
	//	repo.save(c);
		//repo.deleteById(3);
		Iterable<Courses> course = repo.findAll();
		course.forEach(System.out::println);

	}

}
