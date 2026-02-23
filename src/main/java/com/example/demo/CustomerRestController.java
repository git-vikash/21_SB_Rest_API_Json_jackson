package com.example.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerRestController {

	@GetMapping(value="/customer",produces = "application/json")
	public ResponseEntity<Customer> getCustomer() {
		Customer cust=new Customer(1,"Ram","ram@gmail.com");
		return new ResponseEntity<Customer>(cust,HttpStatus.OK);
	}
	
	@GetMapping("/customers")
	public ResponseEntity<List<Customer>> getCustomers() {
		Customer c=new Customer(1,"Ram","ram@gmail.com");
		Customer c1=new Customer(2,"Rama","rama@gmail.com");
		Customer c2=new Customer(3,"Ramey","abc@gmail.com");
		Customer c3=new Customer(4,"Ramati","mno@gmail.com");
		
		List<Customer> list=Arrays.asList(c,c1,c2,c3);
		return new ResponseEntity<List<Customer>>(list,HttpStatus.FOUND);
	}
	
	@PostMapping(value="/customer",produces = "application/json",consumes = "application/json")
	public ResponseEntity<Customer> saveCustomer(@RequestBody Customer c) {
		System.out.println(c.getCname()+" -> added to DB.");
		return new ResponseEntity<Customer>(c,HttpStatus.CREATED);
	}
	
	@DeleteMapping(value="/customer",produces = "text/plain")
	public ResponseEntity<String> deleteCustomer(@RequestParam("id") Integer id) {
		
		return new ResponseEntity<String>( id+" -> Customer deleted.",HttpStatus.OK);
	}
	
	@PutMapping("/customer")
	public Customer updateCustomer(@RequestBody Customer c) {
		System.out.println(c.getCname()+" -> updated record. ");
		return c;
	}
}
