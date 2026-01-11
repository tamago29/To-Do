package com.example.task.mappers;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.task.domains.Task;

@Mapper
public interface TaskMapper {
    List<Task> all();   //ドメインクラスのTask
    void updateStatus(Task task); //MyBatis はオブジェクトを自動でマッピングする
    void addTask(Task task);
    Task findId(@Param("id") int id);
    void deleteTask(@Param("id") int id);
}
