package org.example.studentdemo.controller;
import jakarta.validation.Valid;
import org.example.studentdemo.common.StudentStatus;
import org.example.studentdemo.entity.Student;
import org.example.studentdemo.service.ClassroomService;
import org.example.studentdemo.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final ClassroomService classroomService;

    public StudentController(StudentService studentService,
                             ClassroomService classroomService) {
        this.studentService = studentService;
        this.classroomService = classroomService;
    }

    // Trang danh sách + filter
    @GetMapping
    public String listStudents(@RequestParam(required = false) String name,
                               @RequestParam(required = false) String code,
                               Model model) {

        List<Student> students = studentService.search(name, code);

        model.addAttribute("students", students);
        model.addAttribute("searchName", name);
        model.addAttribute("searchCode", code);
        model.addAttribute("statuses", StudentStatus.values());

        return "student-list";
    }

    // Form tạo mới
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("classes", classroomService.findAll());
        model.addAttribute("statuses", StudentStatus.values());
        return "student-form";
    }

    // Submit tạo mới
    @PostMapping
    public String createStudent(@Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult,
                                Model model) {

        // Kiểm tra code unique
        studentService.findByCode(student.getCode())
                .ifPresent(existing -> {
                    if (student.getId() == null ||
                            !existing.getId().equals(student.getId())) {
                        bindingResult.rejectValue("code", "code.exists",
                                "Mã sinh viên đã tồn tại");
                    }
                });

        if (student.getClazz() == null || student.getClazz().getId() == null) {
            bindingResult.rejectValue("clazz", "clazz.required",
                    "Vui lòng chọn lớp học");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("classes", classroomService.findAll());
            model.addAttribute("statuses", StudentStatus.values());
            return "student-form";
        }

        studentService.save(student);
        return "redirect:/students";
    }

    // Đổi trạng thái nhiều sinh viên
    @PostMapping("/change-status")
    public String changeStatus(
            @RequestParam(name = "selectedIds", required = false) List<Long> ids,
            @RequestParam("newStatus") StudentStatus newStatus,
            RedirectAttributes redirectAttributes) {

        if (ids == null || ids.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Bạn chưa chọn sinh viên nào.");
            redirectAttributes.addFlashAttribute("messageType", "warning");
            return "redirect:/students";
        }

        studentService.changeStatus(ids, newStatus);

        String viStatus = switch (newStatus) {
            case ACTIVE -> "Đang học";
            case INACTIVE -> "Ngưng học";
        };

        redirectAttributes.addFlashAttribute(
                "message",
                "Đã chuyển trạng thái " + ids.size() + " sinh viên sang \"" + viStatus + "\"."
        );
        redirectAttributes.addFlashAttribute("messageType", "success");

        return "redirect:/students";
    }

}
