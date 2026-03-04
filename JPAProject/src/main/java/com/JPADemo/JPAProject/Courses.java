package com.JPADemo.JPAProject;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Course_Details")
public class Courses {
    @Id
    @Column(name = "cid")
    private int course_id;
    @Column(name = "cname")
    private String Course_name;
    @Column(name = "cduration")
    private String Course_duration;

}
