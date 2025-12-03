package com.example.endtermm.mapper;

import com.example.endtermm.dto.StudentDto;
import com.example.endtermm.entity.Student;
import com.example.endtermm.entity.Teacher;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(source = "teacher.id", target = "teacherId")
    StudentDto toDto(Student student);

    @Mapping(source = "teacherId", target = "teacher.id")
    Student toEntity(StudentDto dto);

    List<StudentDto> toDtoList(List<Student> studentList);
}
