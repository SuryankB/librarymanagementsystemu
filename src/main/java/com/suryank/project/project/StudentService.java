package com.suryank.project.project;

import java.util.List;

public interface StudentService {
    List<Student> getAll();
    Student save(Student student);
    Student getById(Long id);
    void deleteById(Long id);
}

