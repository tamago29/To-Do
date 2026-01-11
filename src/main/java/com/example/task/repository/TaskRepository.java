package com.example.task.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.task.domains.Task;
import com.example.task.dto.AddDto;
import com.example.task.dto.StatusDto;
import com.example.task.mappers.TaskMapper;

@Repository
public class TaskRepository {
	
	private TaskMapper taskMapper;

	public TaskRepository(TaskMapper taskMapper) {
		this.taskMapper = taskMapper;
	}
	
	//一覧取得
	public List<Task> selectAll() {
		List<Task> result = taskMapper.all();
		return result;
	}
	
	//更新
	public void updateStatus(StatusDto statusDto) {
		
		Task task = new Task();
		task.setId(statusDto.getId());      //dtoからentityへ変換
		task.setStatus(statusDto.getStatus());
		
		taskMapper.updateStatus(task);
	}
	
	public void addTask(AddDto addDto) {
		
		Task task = new Task();
		task.setStatus(addDto.getStatus());
		task.setName(addDto.getName());      
		task.setDate(addDto.getDate());
		
		taskMapper.addTask(task);
		
	}
	
	public Task findId(int id) {
		return taskMapper.findId(id);
	}
	
	public void deleteTask(int id) {
		taskMapper.deleteTask(id);
	}
}
