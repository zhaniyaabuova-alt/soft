package com.example.endtermm.service;

import com.example.endtermm.dto.TeacherDto;
import com.example.endtermm.entity.Teacher;
import com.example.endtermm.mapper.TeacherMapper;
import com.example.endtermm.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherMapper teacherMapper;
    private final TeacherRepository teacherRepository;

    public List<TeacherDto> getAll() {
        return teacherMapper.toDtoList(teacherRepository.findAll());
    }

    public TeacherDto getById(Long id) {
        Teacher teacher = teacherRepository.findById(id).orElse(null);
        if (teacher == null) return null;
        return teacherMapper.toDto(teacher);
    }

    public TeacherDto addTeacher(TeacherDto teacherDto) {
        Teacher teacher = teacherMapper.toEntity(teacherDto);
        Teacher saved = teacherRepository.save(teacher);
        return teacherMapper.toDto(saved);
    }

    public TeacherDto updateTeacher(Long id, TeacherDto teacherDto) {
        Teacher teacher = teacherRepository.findById(id).orElse(null);
        if (teacher == null) return null;

        Teacher update = teacherMapper.toEntity(teacherDto);
        teacher.setFirstName(update.getFirstName());
        teacher.setLastName(update.getLastName());
        teacher.setEmail(update.getEmail());

        return teacherMapper.toDto(teacherRepository.save(teacher));
    }

    public Boolean deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
        Teacher teacher = teacherRepository.findById(id).orElse(null);
        return teacher == null;
    }
}
