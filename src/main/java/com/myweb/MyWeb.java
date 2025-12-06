package com.myweb;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class MyWeb {

	@GetMapping (value="/get")  // EndPoint  //http://localhost:8081/get
	public String getword() {
		return "Hello World";
	}
	
	@GetMapping (value="/getName")
	public String getName() {
		return "Hari";
	}
	
	
	@GetMapping (value="/get1/{a}")
	
	public String get1(@PathVariable String a) {
		return a+" "+"Haran";
	}
	
	@GetMapping (value="/getEven/{a}/{b}")
	
	public  List<Integer> getEven (@PathVariable int a,@PathVariable int b){
		
		List<Integer>even=new ArrayList<>();
		
		for (int i = a; i <=b ; i++) {
			
			if (i%2==0) {
				even.add(i);
			} 
			
		}
		
		return even;
	}
	
	
	@GetMapping (value="/getmobile")
	public Mobile getM(@RequestBody Mobile m) {
		return m;
		
	}
	
	@GetMapping (value="/getmobile1")
	public List<Mobile> getM1(@RequestBody List<Mobile> m) {
		return m;
		
	}
	
	@GetMapping (value="/getbrand")
	public List<String> getM2(@RequestBody List<Mobile> m) {
		
		List<String> a=m.stream().map(x->x.getName()).toList();
		
		return a;
		
	}
	
	@GetMapping (value="/getprice/{a}")
	public List<Mobile> getM3(@RequestBody List<Mobile> m,@PathVariable int a) {
		
		List<Mobile> b=m.stream().filter(x->x.getPrice()>a).toList();
		
		return b;
		
	}
	
	@GetMapping (value="/getBrand/{a}")
	public List<Mobile> getM4(@RequestBody List<Mobile> m,@PathVariable String a) {
		
		List<Mobile> b=m.stream().filter(x->x.getName().equalsIgnoreCase(a)).toList();
		
		return b;
		
	}
	
	
	
	
	
	
	
	
	
	
	
}
