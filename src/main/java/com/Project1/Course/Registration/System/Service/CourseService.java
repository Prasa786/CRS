package com.Project1.Course.Registration.System.Service;

import com.Project1.Course.Registration.System.Model.*;
import com.Project1.Course.Registration.System.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepo repo;


    @Autowired
    private CourseRegRepo regRepo;
    public List<Course> getAll(){
        return repo.findAll();
    }

    public List<Course_Reg> getAllReg(){
        return regRepo.findAll();
    }

    public String Enroll(String name, String email_id, String course_name) {
        Course_Reg register = new Course_Reg(course_name,email_id,name);
        regRepo.save(register);
        return "Congradulations The selected Course has been  Enrolled Successfully";
    }
}
