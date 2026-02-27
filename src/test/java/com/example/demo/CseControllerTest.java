package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest
class CseControllerTest {
	@Autowired
	CseController cse;

	 @Test
	    void testAdd() {
	        int result = cse.addcse(2, 3);
	        assertEquals(5, result);
	    }

}
