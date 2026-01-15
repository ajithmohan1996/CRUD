package com.sample.springbootdemo.sevice;

import com.sample.springbootdemo.model.StudentModel;
import com.sample.springbootdemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository repository;

    @Override
    public StudentModel insertNewStudent(StudentModel model) {

        return repository.save(model);
    }
    @Override
    public List<StudentModel> viewAllStudent() {

        return repository.findAll();
    }
    @Override
    public StudentModel viewOneStudent(Integer studentId) {

        Optional<StudentModel> op = repository.findById(studentId);
        if (!op.isEmpty()) {
            return op.get();
        }
        return new StudentModel();
    }

}
