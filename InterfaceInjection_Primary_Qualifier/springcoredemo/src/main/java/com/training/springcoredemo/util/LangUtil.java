package com.training.springcoredemo.util;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class LangUtil {

	LangUtil(){
		System.out.println("Langutil intilized");
	}
	private int lid;
	private String lang;
	public int getLid() {
		return lid;
	}
	public void setLid(int lid) {
		this.lid = lid;
	}
	public String getLang() {
		return lang;
	}
	public void setLang(String lang) {
		this.lang = lang;
	}
	@Override
	public String toString() {
		return "LangUtil [lid=" + lid + ", lang=" + lang + "]";
	}
	
	
}
