package org.example.studentdemo.service;
import jakarta.transaction.Transactional;
import org.example.studentdemo.common.StudentStatus;
import org.example.studentdemo.entity.Student;
import org.example.studentdemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> search(String name, String code) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasCode = code != null && !code.isBlank();

        if (!hasName && !hasCode) {
            return studentRepository.findAll();
        } else if (hasName && !hasCode) {
            return studentRepository.findByNameContainingIgnoreCase(name.trim());
        } else if (!hasName && hasCode) {
            return studentRepository.findByCodeContainingIgnoreCase(code.trim());
        } else {
            return studentRepository.findByNameContainingIgnoreCaseAndCodeContainingIgnoreCase(
                    name.trim(), code.trim()
            );
        }
    }

    public Optional<Student> findByCode(String code) {
        return studentRepository.findByCode(code);
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    public void changeStatus(List<Long> ids, StudentStatus newStatus) {
        if (ids == null || ids.isEmpty()) return;

        List<Student> students = studentRepository.findAllById(ids);
        for (Student s : students) {
            s.setStatus(newStatus);
        }
        // JPA dirty checking sẽ tự flush
    }
}
