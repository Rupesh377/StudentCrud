package com.rupesh.Service;

import com.rupesh.Entity.Student;
import com.rupesh.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllData() {
        return studentRepository.findAll();
    }

    public Student getById(long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.orElse(null); // Or throw a custom exception
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public boolean deleteStudent(long id) {
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}