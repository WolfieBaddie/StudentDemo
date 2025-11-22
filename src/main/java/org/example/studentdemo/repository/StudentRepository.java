package org.example.studentdemo.repository;
import org.example.studentdemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
public interface StudentRepository extends JpaRepository<Student, Long>{
    Optional<Student> findByCode(String code);

    List<Student> findByNameContainingIgnoreCase(String name);

    List<Student> findByCodeContainingIgnoreCase(String code);

    List<Student> findByNameContainingIgnoreCaseAndCodeContainingIgnoreCase(String name, String code);
}
