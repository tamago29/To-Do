package com.example.task.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.task.domains.Task;
import com.example.task.dto.AddDto;
import com.example.task.dto.StatusDto;
import com.example.task.event.StatusUpdatedEvent;
import com.example.task.event.TaskAddEvent;
import com.example.task.event.TaskDeletedEvent;
import com.example.task.repository.TaskRepository;

@Service
public class TaskService {
	
	private TaskRepository taskRepository;
	private final ApplicationEventPublisher publisher;
	
	public TaskService(TaskRepository taskRepository, ApplicationEventPublisher publisher) {
		this.taskRepository = taskRepository;
		this.publisher = publisher;
	}
	
	//一覧取得
	public List<Task> getTaskList(){
		List<Task> result = taskRepository.selectAll();
		return result;
	}
	
	//更新
	@Transactional
	public void updateStatus(StatusDto statusDto) {
		taskRepository.updateStatus(statusDto);
		
		publisher.publishEvent(new StatusUpdatedEvent(statusDto.getId()));
	}
	//登録
	@Transactional
	public void addTask(AddDto addDto) {
		taskRepository.addTask(addDto);
		
		publisher.publishEvent(new TaskAddEvent(addDto.getId()));
	}
	
	public Task findId(int id) {
		return taskRepository.findId(id);
	}
	
	@Transactional
	public void deleteTask(int id) {
		taskRepository.deleteTask(id);
		
		publisher.publishEvent(new TaskDeletedEvent(id));
	}

	
	
	
}
