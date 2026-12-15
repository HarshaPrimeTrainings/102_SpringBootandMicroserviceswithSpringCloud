package com.training.springcoredemo;

import org.springframework.stereotype.Component;

@Component
public class User {
	
	User(){
		System.out.println("User Created");
	}
	private Integer uid;
	private String name;
	private String addr;
	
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
	public String getAddr() {
		return addr;
	}
	public void setAddr(String addr) {
		this.addr = addr;
	}
	@Override
	public String toString() {
		return "User [uid=" + uid + ", name=" + name + ", addr=" + addr + "]";
	}
	
	

}
