package com.mkp.SpringJPA02.repo;

import com.mkp.SpringJPA02.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {
}
