package com.subject.subjectmanagement.repository;

//package com.subject.repository;

import com.subject.subjectmanagement.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}

