package com.barros.springframework.springbootrestcrud.rest;

import com.barros.springframework.springbootrestcrud.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    //Define endpoint for "/students"  -RETURN A ARRAY OF STUDENTS
    @GetMapping("/students")
    public List<Student> getStudents(){
        List<Student> students = new ArrayList<>();

        students.add(new Student("Nicolas", "Barros"));
        students.add(new Student("Malu", "Amorim"));
        students.add(new Student("Yuri", "Storino"));

        return students;
    }
}
