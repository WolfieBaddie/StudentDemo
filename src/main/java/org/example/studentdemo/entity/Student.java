package org.example.studentdemo.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.example.studentdemo.common.StudentStatus;

@Entity
@Table(
        name = "students",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "code")
        }
)
@Data
public class Student {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Tên sinh viên không được để trống")
        @Size(max = 100, message = "Tên tối đa 100 ký tự")
        private String name;

        @NotBlank(message = "Mã sinh viên không được để trống")
        @Size(max = 20, message = "Mã sinh viên tối đa 20 ký tự")
        private String code;

        @Enumerated(EnumType.STRING)
        @Column(length = 20, nullable = false)
        private StudentStatus status = StudentStatus.ACTIVE;

        @Email(message = "Email không hợp lệ")
        private String email;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "class_id", nullable = false)
        private Classroom clazz;
}
