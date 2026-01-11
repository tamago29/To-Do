package com.example.task.domains;

import java.time.LocalDate;

public class Task {
    
    private Integer id;     //登録時のためにidはラッパークラスのもの
    private String status;
    private String name;
    private LocalDate date;

    public Task(int id, String status, String name, LocalDate date) {
        super();
        this.id = id;
        this.status = status;
        this.name = name;
        this.date = date;
    }
    public Task() {
		// TODO 自動生成されたコンストラクター・スタブ
	}
	public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
