package com.example.task.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.example.task.domains.Task;
import com.example.task.dto.AddDto;
import com.example.task.dto.StatusDto;
import com.example.task.form.AddForm;
import com.example.task.form.StatusForm;
import com.example.task.formatter.NameFormatter;
import com.example.task.service.TaskService;
import com.example.task.sse.SseService;

import jakarta.validation.Valid;

@Controller
public class TaskController {

    private TaskService taskService;
    private final SseService sseService;
    
    public TaskController(TaskService taskService, SseService sseService) {
        this.taskService = taskService;
        this.sseService = sseService;
    }
    
    @GetMapping("/")
    public String index(Model model) {
    	
    	List<Task> result = taskService.getTaskList();
    	Map<String, String> statusList = new HashMap<>();
    	statusList.put("0", "未完了");
    	statusList.put("1", "完了");
      	
    	model.addAttribute("tasks",result);      //一覧取得
    	model.addAttribute("statusList", statusList);   //プルダウンの選択肢
    	
    	return "task";
    }
    
    @PostMapping("/update")
    public String updateStatus(@ModelAttribute StatusForm statusForm, Model model) {
    	
    	StatusDto statusDto = new StatusDto();   
    	statusDto.setId(statusForm.getId());    //formからdtoへ変換
    	statusDto.setStatus(statusForm.getStatus());
    	
    	taskService.updateStatus(statusDto);   
    	
    	return "redirect:/";
    }
    
    @GetMapping("/sse/tasks")
    public SseEmitter sseConnect() {
        return sseService.connect();
    }
    
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.addCustomFormatter(new NameFormatter(), "name");
    }
    
    @GetMapping("/add")
    public String addIndex(Model model) {
    	
    	model.addAttribute("addForm", new AddForm());
    	return "add";
    }
    
    @PostMapping("/add")
    public String addTask(@ModelAttribute @Valid AddForm addForm, BindingResult result) {
    	
    	if (result.hasErrors()) {
            return "add";
        }
    	AddDto addDto = new AddDto();
    	addDto.setStatus("0");
    	addDto.setName(addForm.getName());
    	addDto.setDate(addForm.getDate());
    	
    	taskService.addTask(addDto);
    	
    	return "redirect:/";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteIndex(@PathVariable("id") int id, Model model) {
    	Task task = taskService.findId(id);
        model.addAttribute("task", task);
    	return "delete";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable("id") int id, Model model) {
    	taskService.deleteTask(id);
    	return "redirect:/";
    }
    
    
}
