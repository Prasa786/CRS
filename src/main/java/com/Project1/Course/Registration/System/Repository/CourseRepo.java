package com.Project1.Course.Registration.System.Repository;

import com.Project1.Course.Registration.System.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface CourseRepo extends JpaRepository <Course,Integer>{
}
