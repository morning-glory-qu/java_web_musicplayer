package com.music.entity;

public class Person {
	private Integer id;
	private String names;
	private String img;
	private String 	details;
	private Integer allMusic;
	private Integer allListen;
	public Integer getAllMusic() {
		return allMusic;
	}
	public void setAllMusic(Integer allMusic) {
		this.allMusic = allMusic;
	}
	public Integer getAllListen() {
		return allListen;
	}
	public void setAllListen(Integer allListen) {
		this.allListen = allListen;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNames() {
		return names;
	}
	public void setNames(String names) {
		this.names = names;
	}
	public String getImg() {
		return img;
	}
	public void setImg(String img) {
		this.img = img;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}

}
