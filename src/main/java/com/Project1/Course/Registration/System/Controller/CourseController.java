package com.Project1.Course.Registration.System.Controller;

import com.Project1.Course.Registration.System.Model.Course;
import com.Project1.Course.Registration.System.Model.Course_Reg;
import com.Project1.Course.Registration.System.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/Course")
@RestController
@CrossOrigin("*")
public class CourseController {
    @Autowired
    private CourseService service;

    @GetMapping("/")
    public List<Course> getAllCourse(){
        return service.getAll();
    }

    @GetMapping("/reg")
    public List<Course_Reg> getAllReg(){
        return service.getAllReg();
    }

    @PostMapping("/enroll")
    public void EnrollCourse(@RequestParam("name") String name,
                               @RequestParam("email_id") String email_id,
                               @RequestParam("course_name") String course_name
                               ){
        service.Enroll(name,email_id,course_name);


    }
}
