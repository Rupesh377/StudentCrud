package com.rupesh.Controller;

import com.rupesh.Entity.Student;
import com.rupesh.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired; // <-- IMPORT THIS
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/all")
    public List<Student> getAll(){
        return studentService.getAllData();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable("id") long id){
        return studentService.getById(id);
    }

    @PostMapping("/create")
    public String createNew(@RequestBody Student student){
       studentService.createStudent(student);
       return "SUCCESFULLY CREATED";
    }
//@PostMapping("/create")
//public String createNew(
//        @RequestParam String name,
//        @RequestParam String course,
//        @RequestParam double price
//) {
//    Student student = new Student();
//    student.setName(name);
//    student.setCourse(course);
//    student.setPrice(price);
//
//    studentService.createStudent(student);
//    return "SUCCESSFULLY CREATED";
//}


    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable("id") long id){
        return studentService.deleteStudent(id);
    }
}