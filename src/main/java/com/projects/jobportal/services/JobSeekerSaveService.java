package com.projects.jobportal.services;

import com.projects.jobportal.entity.JobPostActivity;
import com.projects.jobportal.entity.JobSeekerProfile;
import com.projects.jobportal.entity.JobSeekerSave;
import com.projects.jobportal.repository.JobSeekerSaveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobSeekerSaveService {
    private final JobSeekerSaveRepository jobSeekerSaveRepository;
    public List<JobSeekerSave> getCandidatesJob(JobSeekerProfile userAccountId) {
        return jobSeekerSaveRepository.findByUserId(userAccountId);
    }

    public List<JobSeekerSave> getJobCandidates(JobPostActivity job) {
        return jobSeekerSaveRepository.findByJob(job);
    }

    public void  addNew(JobSeekerSave jobSeekerSave) {
        jobSeekerSaveRepository.save(jobSeekerSave);
    }
}
