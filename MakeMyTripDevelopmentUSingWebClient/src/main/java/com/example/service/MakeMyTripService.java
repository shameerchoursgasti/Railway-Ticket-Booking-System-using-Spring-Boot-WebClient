package com.example.service;

import java.util.Arrays;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.binding.Passenger;
import com.example.binding.Ticket;

import reactor.core.publisher.Mono;

@Service
public class MakeMyTripService {

	public Mono<Ticket> bookTicket(Passenger p)
	{
		String url="http://localhost:8081/ticket";//irtc
		
		WebClient wc = WebClient.create();
		
			Mono<Ticket> ticket =
			wc.post()
			.uri(url)
			.body((BodyInserters.fromValue(p)))  //.bodyValue(p)
			.retrieve()
			.bodyToMono(Ticket.class);
			
			System.out.println("hi................");
			return ticket;
	}
	
	public Mono<Ticket[]> getAllTickets()
	{
		String url="http://localhost:8081/tickets";
		
		WebClient wc=WebClient.create();
		
			Mono<Ticket[]> tickets = wc.get()
			  .uri(url)
			  .retrieve()
			  .bodyToMono(Ticket[].class);
			
			return tickets;
	}
	
}
