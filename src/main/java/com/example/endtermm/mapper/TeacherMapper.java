package com.example.endtermm.mapper;

import com.example.endtermm.dto.TeacherDto;
import com.example.endtermm.entity.Teacher;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    TeacherDto toDto(Teacher teacher);
    Teacher toEntity(TeacherDto teacherDto);
    List<TeacherDto> toDtoList(List<Teacher> teacherList);

}
