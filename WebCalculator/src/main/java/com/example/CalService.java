package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalService {
	
	@GetMapping("calc/{operation}/{a}/{b}")
	int calculation( @PathVariable String operation, @PathVariable   int a, @PathVariable    int b)
	{
		if(operation.equals("add"))
		{
			return a+b;
		}
		if(operation.equals("sub"))
		{
			return a-b;
		}
		
		if(operation.equals("mul"))
		{
			return a*b;
		}
		
		if(operation.equals("div"))
		{
			return a/b;
		}
		return 00;
	}
	
	
	
	

}
