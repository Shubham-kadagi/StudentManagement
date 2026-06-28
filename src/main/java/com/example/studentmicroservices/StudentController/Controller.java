package com.example.studentmicroservices.StudentController;

import com.example.studentmicroservices.StudentEntity.Student;
import com.example.studentmicroservices.StudentService.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Controller {

    @Autowired
    private Service service;



@GetMapping("/student")
    public ResponseEntity<?> getallstudent(){
        return service.getall();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable long id){

       return service.findById(id);


    }
    @PostMapping
    public ResponseEntity<?> newStudent(@RequestBody Student student) {
       return service.savestudent(student);

    }

    @PatchMapping("/v1/{id}")
    public ResponseEntity<?> updatestudent(@PathVariable long id, @RequestBody Student student) {

        return service.update(id, student);
    }

 @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletestudent(@PathVariable long id){

    return service.delete(id);
 }




}
