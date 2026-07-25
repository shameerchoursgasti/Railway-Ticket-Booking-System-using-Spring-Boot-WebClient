package com.example;

import java.util.Collection;

import com.example.binding.Passenger;
import com.example.binding.Ticket;

public interface IrctcServive {

	public Ticket bookTicket( Passenger p) throws InterruptedException;
	
	public Collection<Ticket> getAllTickets();
	
}
