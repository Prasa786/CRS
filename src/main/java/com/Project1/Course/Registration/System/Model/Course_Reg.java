package com.Project1.Course.Registration.System.Model;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Course_Reg")
public class Course_Reg {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int reg_id;
    private String course_name;
    private String email_id;
    private String name;

    public Course_Reg(String course_name, String email_id, String name) {
        this.course_name = course_name;
        this.email_id = email_id;
        this.name = name;
    }
}


