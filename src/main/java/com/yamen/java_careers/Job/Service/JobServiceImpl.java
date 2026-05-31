package com.yamen.java_careers.Job.Service;

import com.yamen.java_careers.Job.Entity.Job;
import com.yamen.java_careers.Job.Repository.JopRepository;
import com.yamen.java_careers.User.Entity.User;
import com.yamen.java_careers.User.Repository.UserRepository;
import com.yamen.java_careers.User.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JopRepository JopRepository;
    private UserRepository userRepository;

    @Override
    public Job createJob(Job job, Long recruiterId) {
        User recruiter = userRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with id: " + recruiterId));

        job.setRecruiter(recruiter);
        return JopRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return JopRepository.findAll();
    }
}
