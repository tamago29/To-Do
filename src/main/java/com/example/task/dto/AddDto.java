package com.example.task.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class AddDto {

	private int id;
	private String status;
	private String name;
    private LocalDate date;
}
