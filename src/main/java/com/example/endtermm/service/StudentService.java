package com.example.endtermm.service;

import com.example.endtermm.dto.StudentDto;
import com.example.endtermm.entity.Student;
import com.example.endtermm.mapper.StudentMapper;
import com.example.endtermm.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public List<StudentDto> getAll() {
        return studentMapper.toDtoList(studentRepository.findAll());
    }

    public StudentDto getById(Long id) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) return null;
        return studentMapper.toDto(student);
    }

    public StudentDto addStudent(StudentDto studentDto) {
        Student student = studentMapper.toEntity(studentDto);
        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) return null;
        Student update = studentMapper.toEntity(studentDto);
        student.setFirstName(update.getFirstName());
        student.setLastName(update.getLastName());
        student.setTeacher(update.getTeacher());
        return studentMapper.toDto(studentRepository.save(student));
    }

    public Boolean deleteStudent(Long id) {
        studentRepository.deleteById(id);
        Student student = studentRepository.findById(id).orElse(null);
        return student == null;
    }
}