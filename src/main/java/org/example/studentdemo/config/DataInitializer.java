package org.example.studentdemo.config;

import org.example.studentdemo.common.StudentStatus;
import org.example.studentdemo.entity.Classroom;
import org.example.studentdemo.entity.Student;
import org.example.studentdemo.repository.ClassroomRepository;
import org.example.studentdemo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(ClassroomRepository classroomRepository,
                               StudentRepository studentRepository) {
        return args -> {
            if (classroomRepository.count() == 0) {
                Classroom a1 = new Classroom();
                a1.setName("Lớp A1");
                classroomRepository.save(a1);

                Classroom b2 = new Classroom();
                b2.setName("Lớp B2");
                classroomRepository.save(b2);

                Student s1 = new Student();
                s1.setName("Nguyen Van A");
                s1.setCode("SV001");
                s1.setEmail("a@example.com");
                s1.setStatus(StudentStatus.ACTIVE);
                s1.setClazz(a1);
                studentRepository.save(s1);

                Student s2 = new Student();
                s2.setName("Tran Thi B");
                s2.setCode("SV002");
                s2.setEmail("b@example.com");
                s2.setStatus(StudentStatus.INACTIVE);
                s2.setClazz(b2);
                studentRepository.save(s2);
            }
        };
    }
}
