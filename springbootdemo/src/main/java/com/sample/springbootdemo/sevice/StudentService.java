package com.sample.springbootdemo.sevice;

import com.sample.springbootdemo.model.StudentModel;

import java.util.List;

public interface StudentService {
    public StudentModel
    insertNewStudent(StudentModel model);
    public List<StudentModel> viewAllStudent();
    public StudentModel viewOneStudent(Integer studentId);
}
