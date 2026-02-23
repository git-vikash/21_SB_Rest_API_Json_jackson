package com.example.demo;

public class Customer {
	private Integer cid;
	private String cname;
	private String contact;
	public Integer getCid() {
		return cid;
	}
	public void setCid(Integer cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public Customer(Integer cid, String cname, String contact) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.contact = contact;
	}
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", cname=" + cname + ", contact=" + contact + "]";
	}
	
	
}
