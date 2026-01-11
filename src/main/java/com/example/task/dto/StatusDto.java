package com.example.task.dto;

import lombok.Data;

@Data
public class StatusDto {
	
	private int id;
	private String status;
	
	public void setId(int id) {
		this.id = id;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
