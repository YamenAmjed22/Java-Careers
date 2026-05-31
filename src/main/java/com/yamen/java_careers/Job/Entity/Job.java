package com.yamen.java_careers.Job.Entity;

import com.yamen.java_careers.User.Entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(length = 5000 , nullable = false)
    private String description;
    @Column(nullable = false)
    private String companyName;
    @Column(nullable = false)
    private String location;
    @Column(nullable = false)
    private String experienceLevel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id")
    private User recruiter;
}
