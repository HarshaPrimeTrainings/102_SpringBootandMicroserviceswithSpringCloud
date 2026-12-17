package com.training.springcoredemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class User {
	
	private Integer uid;
	private String name;
	 
	@Autowired //field level injeciton
	private Adress addr;
	
	//@Autowired // constructor injection
	User(Adress addr){
		this.addr = addr;
	}
	
	public Integer getUid() {
		return uid;
	}
	public void setUid(Integer uid) {
		this.uid = uid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Adress getAddr() {
		return addr;
	}
	
	
	//@Autowired // Setter Injection
	public void setAddr(Adress addr) {
		this.addr = addr;
	}
	
	@Override
	public String toString() {
		return "User [uid=" + uid + ", name=" + name + ", addr=" + addr + "]";
	}
	
	
	
	

}
