package model;

import java.io.Serializable;

public class Mutter implements Serializable{
	
	/**ID*/
	private int id;	
	/**ユーザ名*/
	private String username;
	/**つぶやき内容	*/
	private String text;
	
	public Mutter() {}

	public Mutter(String username, String text) {
		this.username = username;
		this.text = text;
	}
	
	public Mutter(int id, String username, String text) {
		this.id = id;
		this.username = username;
		this.text = text;
	}

	public int getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getText() {
		return text;
	}

}
