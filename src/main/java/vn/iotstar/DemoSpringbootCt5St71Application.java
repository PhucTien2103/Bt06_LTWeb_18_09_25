package vn.iotstar; // <- QUAN TRỌNG: phải là gốc của toàn project

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;


@SpringBootApplication(scanBasePackages = "vn.iotstar")
public class DemoSpringbootCt5St71Application {
	public static void main(String[] args) {
        SpringApplication.run(DemoSpringbootCt5St71Application.class, args);
    }

    @Bean
    CommandLineRunner showMappings(ApplicationContext ctx) {
        return args -> {
            var mapping = ctx.getBean(RequestMappingHandlerMapping.class);
            mapping.getHandlerMethods().forEach((k, v) -> System.out.println("MAPPED: " + k));
        };
    }
}
