package com.example.tvmmicreoservices_orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
//@EnableFeignClicnt
@EnableFeignClients
public class TvmmicreoservicesOrderserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TvmmicreoservicesOrderserviceApplication.class, args);
	}

}
