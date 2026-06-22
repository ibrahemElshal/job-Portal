package com.projects.jobportal.services;


import com.projects.jobportal.entity.*;
import com.projects.jobportal.repository.JobPostActivityRepoistory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class
JobPostActivityService {
    private final JobPostActivityRepoistory jobPostActivityRepoistory;


    public JobPostActivity addNew (JobPostActivity jobPostActivity){
        return jobPostActivityRepoistory.save(jobPostActivity);
    }

    public List<RecruiterJobsDto>getRecruiterJobs(int recruiter){
        List <IRecruiterJobs> recruiterJobsDtos = jobPostActivityRepoistory.getRecruiterJobs(recruiter);
        List<RecruiterJobsDto> recruiterJobsDtoList = new ArrayList<>();

        for (IRecruiterJobs rec : recruiterJobsDtos) {
            JobLocation loc = new JobLocation(rec.getLocationId(), rec.getCity(), rec.getState(), rec.getCountry());
            JobCompany comp = new JobCompany(rec.getCompanyId(), rec.getName(), "");
            recruiterJobsDtoList.add(new RecruiterJobsDto(rec.getTotalCandidates(), rec.getJob_post_id(), rec.getJob_title(), loc, comp));
        }

        return recruiterJobsDtoList;
     }

     public JobPostActivity getOne(Integer id){
        return jobPostActivityRepoistory.findById(id).orElseThrow(()->new RuntimeException("Job  not found"));
     }
}
