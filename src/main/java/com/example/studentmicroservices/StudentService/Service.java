package com.example.studentmicroservices.StudentService;

import com.example.studentmicroservices.StudentEntity.Student;
import com.example.studentmicroservices.StudentRepository.studentRepository;
import com.example.studentmicroservices.Exception.ResourceNotFoundException;
import com.example.studentmicroservices.Exception.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
@org.springframework.stereotype.Service
public class Service {

    @Autowired
private studentRepository studentRepository;


    public ResponseEntity<?> getall(){

       List<Student> studentlist= studentRepository.findAll();
       return ResponseEntity.status(HttpStatus.OK).body("data feted Successfully");
    }


public ResponseEntity<?> findById(long id){
    Optional<Student> student = studentRepository.findById((int) id);

    if(student.isPresent()){
        return new ResponseEntity<>(student, HttpStatus.OK);
    }
    throw new ResourceNotFoundException("User not found with id: " + id);
}

public ResponseEntity<?> savestudent(Student student){
    
    if (student.getRollno() == null) {
        throw new ValidationException("Roll number cannot be null");
    }
    if (student.getName() == null || student.getName().trim().isEmpty()) {
        throw new ValidationException("Name cannot be null or empty");
    }
    if (student.getLname() == null || student.getLname().trim().isEmpty()) {
        throw new ValidationException("Last name cannot be null or empty");
    }
    if (student.getCity() == null || student.getCity().trim().isEmpty()) {
        throw new ValidationException("City cannot be null or empty");
    }
    
    Student saved = studentRepository.save(student);
    return new ResponseEntity<>(saved, HttpStatus.CREATED);
}

public ResponseEntity<?> update(long id, Student student) {

    if (student.getRollno() == null) {
        throw new ValidationException("Roll number cannot be null");
    }
    if (student.getName() == null || student.getName().trim().isEmpty()) {
        throw new ValidationException("Name cannot be null or empty");
    }
    if (student.getLname() == null || student.getLname().trim().isEmpty()) {
        throw new ValidationException("Last name cannot be null or empty");
    }
    if (student.getCity() == null || student.getCity().trim().isEmpty()) {
        throw new ValidationException("City cannot be null or empty");
    }
    
    Optional<Student> existed = studentRepository.findById((int) id);

    if (existed.isPresent()) {
        Student existedStudent = existed.get();
        
        existedStudent.setName(student.getName());
        existedStudent.setLname(student.getLname());
        existedStudent.setRollno(student.getRollno());
        existedStudent.setCity(student.getCity());

        studentRepository.save(existedStudent);
        return new ResponseEntity<>(existedStudent, HttpStatus.OK);
    }

    throw new ResourceNotFoundException("User not found with given id: " + id);
}

public ResponseEntity<?> delete(long id){
    Optional<Student> resource = studentRepository.findById((int) id);

    if(resource.isPresent()){
        studentRepository.delete(resource.get());
        return new ResponseEntity<>("Resource has been deleted Successfully", HttpStatus.OK);
    }
    throw new ResourceNotFoundException("Resource not found with id: " + id);
}



}
