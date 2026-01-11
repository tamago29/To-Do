package com.example.task.form;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class AddForm {
	
	@NotBlank
	private String name;
	
	@NotNull
    private LocalDate date;
	
	public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }
}
