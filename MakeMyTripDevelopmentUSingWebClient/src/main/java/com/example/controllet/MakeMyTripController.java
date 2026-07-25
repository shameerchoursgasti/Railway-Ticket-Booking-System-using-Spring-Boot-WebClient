package com.example.controllet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.binding.Passenger;
import com.example.service.MakeMyTripService;

import reactor.core.publisher.Mono;

@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService ser;

	@PostMapping("/ticket")
	public Mono<String> ticketBooking(@ModelAttribute("p") Passenger p, Model model) 
	{
	    return ser.bookTicket(p)
	            .map(ticket -> {
	                model.addAttribute("ticket", ticket);
	                model.addAttribute("msg", "Your Ticket Booked...");
	                return "bookticket";
	            });
	}

    @GetMapping("/bookticket")
    public String bookTicket(Model model)//used display the page to fill passenger data
    {
    	model.addAttribute("p",new Passenger());//sending empty passenger object to map all the text to passenger object detials
    	
    	return "bookticket";
    }

    @GetMapping("/")
    public Mono<String> index(Model model) {

        return ser.getAllTickets()
                .map(tickets -> 
                {
                    model.addAttribute("tickets", tickets);
                    return "index";
                });
    }

}
