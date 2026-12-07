package com.DV.SpringCurdDemo.Repository;


import com.DV.SpringCurdDemo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//connect the database

@Repository
public interface StudentRepo extends JpaRepository<Student,Long> {

    //interact with database
}
