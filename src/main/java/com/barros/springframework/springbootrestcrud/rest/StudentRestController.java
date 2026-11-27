package com.barros.springframework.springbootrestcrud.rest;

import com.barros.springframework.springbootrestcrud.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @ExceptionHandler()
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException e){
        // Create a Student Error Response
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(e.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        //return response entity

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    //Add another exception handler, to catch any exception

    @ExceptionHandler()
    public ResponseEntity<StudentErrorResponse> handleException(Exception e){
        // Create a Student Error Response
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(e.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        //return response entity

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
}
