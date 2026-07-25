package com.example.binding;

public class Ticket {


	private Integer ticketno;
	private String name;
	private String email;
	private String from;
	private String doj;
	private String to;
	private Integer trainno;
	private String status;
	
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	
	public Integer getTicketno() {
		return ticketno;
	}
	public void setTicketno(Integer ticketno) {
		this.ticketno = ticketno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public Integer getTrainno() {
		return trainno;
	}
	public void setTrainno(Integer trainno) {
		this.trainno = trainno;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
