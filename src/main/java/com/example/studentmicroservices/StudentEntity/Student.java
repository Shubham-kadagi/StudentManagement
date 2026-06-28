package com.example.studentmicroservices.StudentEntity;

import jakarta.persistence.*;

@Entity
@Table (name = "my_custom_table")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @SequenceGenerator(name = "user_seq", sequenceName = "user_sequence", allocationSize = 1)
    public Long id;
    @Column
    private Long rollno;
    @Column
    private String name;
    @Column
    private String lname;
    @Column
    private String city;

    public Student() {
    }

    @Version
    private Long version;

    public Student(Long rollno, String name, Long id, String lname, String city) {
        this.rollno = rollno;
        this.name = name;
        this.id = id;
        this.lname = lname;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRollno() {
        return rollno;
    }

    public void setRollno(Long rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

