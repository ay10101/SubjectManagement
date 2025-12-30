package com.subject.subjectmanagement.service;
//package com.subject.service;

import com.subject.subjectmanagement.model.Subject;
import com.subject.subjectmanagement.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public Subject addSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject updateSubject(Long id, Subject subject) {
        Subject existing = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        existing.setSubjectCode(subject.getSubjectCode());
        existing.setSubjectName(subject.getSubjectName());

        return subjectRepository.save(existing);
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}

