package com.training.springbootjspdemo;

public class User {

	private Integer uid;
	private String name;
	private String addr;
	
	
	
	public User(Integer uid, String name, String addr) {
	
		this.uid = uid;
		this.name = name;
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
	public String getAddr() {
		return addr;
	}
	public void setAddr(String addr) {
		this.addr = addr;
	}
	
	
}
