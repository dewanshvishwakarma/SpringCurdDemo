package com.DV.SpringCurdDemo.Controller;

import com.DV.SpringCurdDemo.Entity.Student;
import com.DV.SpringCurdDemo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public void createStudent(@RequestBody Student student){
        System.out.println(student.getName());
        System.out.println(student.getAge());
    }


}
