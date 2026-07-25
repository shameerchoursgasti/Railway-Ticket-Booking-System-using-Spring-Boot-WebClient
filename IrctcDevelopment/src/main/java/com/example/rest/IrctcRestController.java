package com.example.rest;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.IrctcServive;
import com.example.binding.Passenger;
import com.example.binding.Ticket;

@RestController
public class IrctcRestController {
	
	@Autowired
	private IrctcServive ser;
	
	@PostMapping("/ticket")
	public ResponseEntity<Ticket> bookTicket(@RequestBody Passenger p) throws InterruptedException
	{
		Ticket ticket = ser.bookTicket(p);
		
		return new ResponseEntity<>(ticket,HttpStatus.CREATED);
	}
	
	@GetMapping("/tickets")
	public ResponseEntity<Collection<Ticket>> getAllTickets()
	{
		Collection<Ticket> allTickets = ser.getAllTickets();
		
		return new ResponseEntity<Collection<Ticket>>(allTickets,HttpStatus.OK);
	}
	
	

}
