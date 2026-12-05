package com.DV.SpringCurdDemo.Controller;

import com.DV.SpringCurdDemo.Entity.Student;
import com.DV.SpringCurdDemo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // handle http request
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
      Student CreateStu=studentService.saveStudent(student);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CreateStu);
    }


}
