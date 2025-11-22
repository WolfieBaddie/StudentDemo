package org.example.studentdemo.repository;
import org.example.studentdemo.entity.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomRepository extends JpaRepository<Classroom, Long>{
}
