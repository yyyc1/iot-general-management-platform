package com.example.demo;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;
@SpringBootTest(classes = DemoApplication.class)
@RunWith(SpringRunner.class)
public class DemoControllerTest {
	@Value("${swagger.title}")
	private String value;
	@Test
	public void getName() {
		System.out.println(value);
	}
}
