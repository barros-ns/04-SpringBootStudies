package com.barros.springframework.springbootrestcrud.rest;

import com.barros.springframework.springbootrestcrud.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> students;

    //Define @PostConstruct to load the student data ... only once
    @PostConstruct
    public void loadData(){
        students = new ArrayList<>();
        students.add(new Student("Nicolas", "Barros"));
        students.add(new Student("Malu", "Amorim"));
        students.add(new Student("Yuri", "Storino"));
    }

    //Define endpoint for "/students"  -RETURN A ARRAY OF STUDENTS
    @GetMapping("/students/")
    public List<Student> getStudents(){
        return students;
    }

    //Define endpoint for "/students/{studentId}"  -RETURN A STUDENT
    @GetMapping("/students/{studentId}")
    public Student getStudentsById(@PathVariable int studentId){
        //Check studentId against list size

        if((studentId>=students.size()) || (studentId<0)){
            throw new StudentNotFoundException("Student id not found - "  + studentId);
        }

        return students.get(studentId);
    }
}
