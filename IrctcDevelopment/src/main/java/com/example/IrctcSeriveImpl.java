package com.example;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.binding.Passenger;
import com.example.binding.Ticket;

@Service
public class IrctcSeriveImpl implements IrctcServive {
	
	Map<Integer, Ticket> m=new HashMap<>();

	@Override
	public Ticket bookTicket(@RequestBody Passenger p) throws InterruptedException 
	{
		Thread.sleep(10000);
		Ticket t=new Ticket();
		Random r=new Random();
		int ticketno = r.nextInt(100)+5;
		t.setTicketno(ticketno);
		t.setStatus("confirmed");
		BeanUtils.copyProperties(p, t);
		
		m.put(ticketno, t);
		
		return t;
		
	}

	@Override
	public Collection<Ticket> getAllTickets() {
		return m.values();
	}

}
