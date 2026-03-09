package com.example;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;  

@RestController
public class Calculator {
	
	@GetMapping("cal/add/{a}/{b}")
	int add(@PathVariable   int a,  @PathVariable int b)
	{
		return a+b;
	}
	@GetMapping("cal/sub/{a}/{b}")
	int sub( @PathVariable   int a, @PathVariable  int b)
	{
		return a-b;
	}
	
	@GetMapping("cal/mul/{a}/{b}")
	int mul(  @PathVariable int a , @PathVariable  int b)
	{
		return a*b;
	}
	
	@GetMapping("cal/div/{a}/{b}")
	int div( @PathVariable  int a,@PathVariable  int b)
	{
		return a/b;
	}

}
