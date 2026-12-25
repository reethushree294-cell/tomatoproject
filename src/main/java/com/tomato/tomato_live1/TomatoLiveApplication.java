package com.tomato.tomato_live1;


@SpringBootApplication
@EnableScheduling

public class TomatoLiveApplication {
	public static void main(String[] args) {
        SpringApplication.run(TomatoLiveApplication.class, args);
        System.out.println("started");
}
}
