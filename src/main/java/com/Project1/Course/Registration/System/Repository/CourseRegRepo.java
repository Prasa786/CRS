package com.Project1.Course.Registration.System.Repository;

import com.Project1.Course.Registration.System.Model.Course_Reg;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRegRepo extends JpaRepository<Course_Reg,Integer>{
}
