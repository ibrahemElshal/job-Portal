package com.projects.jobportal.services;


import com.projects.jobportal.entity.*;
import com.projects.jobportal.repository.JobPostActivityRepoistory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    public List<JobPostActivity> getAll() {
        return jobPostActivityRepoistory.findAll();
    }

    public List<JobPostActivity> search(String job, String location, List<String> type, List<String> remote, LocalDate searchDate) {

        return Objects.isNull(searchDate) ? jobPostActivityRepoistory.searchWithoutDate(job, location, remote, type) : jobPostActivityRepoistory.search(job, location, remote, type, searchDate);
    }
}
