package com.DV.SpringCurdDemo.Controller;

import com.DV.SpringCurdDemo.Entity.Student;
import com.DV.SpringCurdDemo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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


    @GetMapping("/get/{id}")
    public ResponseEntity<Student> readOne(@PathVariable Long id){
                Student studentResp=studentService.getOneStudent(id);


        if(studentResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);

    }


    @GetMapping("/get")
    public ResponseEntity<List<Student>> getAll(){
        List<Student> studentList=studentService.getAll_Student();


        if(studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                 @RequestBody Student studentReq) {
        Student studentResp = studentService.updateStudent(id, studentReq);

        if(studentResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable long id){
        Boolean isDeleted=studentService.deleteStudent(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record deleted");
    }
}
