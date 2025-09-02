package com.Project1.Course.Registration.System.Model;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int course_Id;
    private String course_name;
    private String Trainer;
    private int durationInWeeks;
}

