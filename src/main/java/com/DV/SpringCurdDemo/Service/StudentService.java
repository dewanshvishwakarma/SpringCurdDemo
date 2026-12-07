package com.DV.SpringCurdDemo.Service;

import com.DV.SpringCurdDemo.Entity.Student;
import com.DV.SpringCurdDemo.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


// // implement business logic


@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public Student saveStudent(Student student){
        Student studentResponce=repo.save(student);
        return studentResponce;
    }

    public Student getOneStudent(long id){
        Optional<Student> s=repo.findById(id);

        if(s.isPresent()){
            return s.get();
        }

        return null;
    }




    public List<Student> getAll_Student(){
        List<Student> all=repo.findAll();
        return all;
    }



    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStudent = repo.findById(id);

        if(existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
         studentToSave.setCourse(studentReq.getCourse());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());

        return repo.save(studentToSave);
    }


    public boolean deleteStudent(long id){
        Boolean response=repo.existsById(id);

        if(!response){
            return false;
        }

        repo.deleteById(id);

        return true;
    }

 }
