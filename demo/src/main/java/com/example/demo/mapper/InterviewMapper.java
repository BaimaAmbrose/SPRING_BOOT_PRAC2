package com.example.demo.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.entity.Interview;

@Repository
public class InterviewMapper {

    private final List<Interview> interviews = new ArrayList<>();

    private Long nextId = 4L;

    public InterviewMapper() {
        interviews.add(new Interview(1L, 1L, "First Round", "2026-07-10 10:00", "Online", "Pending", "Review Java basics"));
        interviews.add(new Interview(2L, 2L, "Second Round", "2026-07-12 14:00", "Online", "Passed", "Review project experience"));
        interviews.add(new Interview(3L, 3L, "HR Round", "2026-07-15 16:00", "Onsite", "Pending", "Prepare Japanese self-introduction"));
    }

    public List<Interview> selectList() {
        return interviews;
    }

    public Optional<Interview> selectById(Long id) {
        return interviews.stream().filter(interview -> interview.getId().equals(id)).findFirst();
    }

    public Interview insert(Interview interview) {
        interview.setId(nextId);
        nextId++;
        interviews.add(interview);
        return interview;
    }
}
