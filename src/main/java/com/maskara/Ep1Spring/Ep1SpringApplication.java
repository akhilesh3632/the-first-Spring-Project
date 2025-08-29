package com.maskara.Ep1Spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ep1SpringApplication implements CommandLineRunner {
  private final CakeBaker cakeBaker;

  public Ep1SpringApplication(CakeBaker cakeBaker){
	  this.cakeBaker=cakeBaker;
  }

	public static void main(String[] args) {
		SpringApplication.run(Ep1SpringApplication.class, args);



	}


	@Override
	public void run(String... args) throws Exception {
	  cakeBaker.bakeCake();


	}
}
